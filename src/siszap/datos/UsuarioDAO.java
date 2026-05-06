package siszap.datos;

import siszap.config.Conexion;
import siszap.modelo.Empleado;
import siszap.modelo.Usuario;
import siszap.util.BCrypt;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Capa de acceso a datos — Usuarios.
 * Usa PreparedStatements para prevenir inyección SQL (seguridad SIS-ZAP).
 */
public class UsuarioDAO {

    private static final int MAX_INTENTOS  = 5;
    private static final int BLOQUEO_MINS  = 5;

    // ── Autenticación ────────────────────────────────────────────────────────

    /**
     * Autentica al usuario.
     * @return el Usuario si las credenciales son correctas, null en otro caso.
     * @throws Exception si la cuenta está bloqueada o inactiva.
     */
    public Usuario autenticar(String username, String password) throws Exception {
        String sql = "SELECT u.*, e.nombre, e.apellidos, e.telefono, e.correo, e.puesto " +
                     "FROM USUARIOS u JOIN EMPLEADOS e ON u.id_empleado = e.id_empleado " +
                     "WHERE u.username = ?";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    throw new Exception("Usuario o contraseña incorrectos.");
                }
                Usuario u = mapearUsuario(rs);

                if (!u.isActivo()) {
                    throw new Exception("La cuenta está inactiva. Contacte al administrador.");
                }
                if (u.esBloqueado()) {
                    throw new Exception("Cuenta bloqueada por intentos fallidos. Intente en " + BLOQUEO_MINS + " minutos.");
                }

                if (!BCrypt.checkpw(password, u.getPassword())) {
                    registrarIntentoFallido(u);
                    int restantes = MAX_INTENTOS - u.getIntentosFallidos() - 1;
                    if (restantes <= 0)
                        throw new Exception("Cuenta bloqueada por " + BLOQUEO_MINS + " minutos.");
                    throw new Exception("Contraseña incorrecta. Intentos restantes: " + restantes);
                }

                // Éxito — resetear intentos
                resetearIntentos(u.getIdUsuario());
                return u;
            }
        }
    }

    private void registrarIntentoFallido(Usuario u) throws SQLException {
        int nuevos = u.getIntentosFallidos() + 1;
        String sql;
        if (nuevos >= MAX_INTENTOS) {
            sql = "UPDATE USUARIOS SET intentos_fallidos = ?, bloqueado_hasta = ? WHERE id_usuario = ?";
            try (Connection con = Conexion.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, nuevos);
                ps.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now().plusMinutes(BLOQUEO_MINS)));
                ps.setInt(3, u.getIdUsuario());
                ps.executeUpdate();
            }
        } else {
            sql = "UPDATE USUARIOS SET intentos_fallidos = ? WHERE id_usuario = ?";
            try (Connection con = Conexion.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, nuevos);
                ps.setInt(2, u.getIdUsuario());
                ps.executeUpdate();
            }
        }
    }

    private void resetearIntentos(int idUsuario) throws SQLException {
        String sql = "UPDATE USUARIOS SET intentos_fallidos = 0, bloqueado_hasta = NULL WHERE id_usuario = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ps.executeUpdate();
        }
    }

    // ── CRUD Usuarios ────────────────────────────────────────────────────────

    public List<Usuario> listarTodos() throws SQLException {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT u.*, e.nombre, e.apellidos, e.telefono, e.correo, e.puesto " +
                     "FROM USUARIOS u JOIN EMPLEADOS e ON u.id_empleado = e.id_empleado " +
                     "ORDER BY u.id_usuario";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapearUsuario(rs));
        }
        return lista;
    }

    public void guardar(Usuario u, String passwordPlain) throws SQLException {
        String hash = BCrypt.hashpw(passwordPlain, BCrypt.gensalt(10));
        String sql  = "INSERT INTO USUARIOS (id_empleado, username, password, rol, activo) VALUES (?,?,?,?,1)";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, u.getIdEmpleado());
            ps.setString(2, u.getUsername());
            ps.setString(3, hash);
            ps.setString(4, u.getRol());
            ps.executeUpdate();
            try (ResultSet gk = ps.getGeneratedKeys()) {
                if (gk.next()) u.setIdUsuario(gk.getInt(1));
            }
        }
    }

    public void actualizar(Usuario u) throws SQLException {
        String sql = "UPDATE USUARIOS SET username=?, rol=?, activo=?, id_empleado=? WHERE id_usuario=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getRol());
            ps.setBoolean(3, u.isActivo());
            ps.setInt(4, u.getIdEmpleado());
            ps.setInt(5, u.getIdUsuario());
            ps.executeUpdate();
        }
    }

    public void cambiarPassword(int idUsuario, String nuevaPasswordPlain) throws SQLException {
        String hash = BCrypt.hashpw(nuevaPasswordPlain, BCrypt.gensalt(10));
        String sql  = "UPDATE USUARIOS SET password=?, intentos_fallidos=0, bloqueado_hasta=NULL WHERE id_usuario=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, hash);
            ps.setInt(2, idUsuario);
            ps.executeUpdate();
        }
    }

    public void eliminar(int idUsuario) throws SQLException {
        String sql = "DELETE FROM USUARIOS WHERE id_usuario=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ps.executeUpdate();
        }
    }

    public void desbloquear(int idUsuario) throws SQLException {
        String sql = "UPDATE USUARIOS SET intentos_fallidos=0, bloqueado_hasta=NULL WHERE id_usuario=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ps.executeUpdate();
        }
    }

    // ── Empleados (para combo en formulario) ─────────────────────────────────

    public List<Empleado> listarEmpleados() throws SQLException {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM EMPLEADOS ORDER BY nombre";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Empleado(
                    rs.getInt("id_empleado"), rs.getString("nombre"),
                    rs.getString("apellidos"), rs.getString("telefono"),
                    rs.getString("correo"), rs.getString("puesto")));
            }
        }
        return lista;
    }

    public void guardarEmpleado(Empleado e) throws SQLException {
        String sql = "INSERT INTO EMPLEADOS (nombre, apellidos, telefono, correo, puesto) VALUES (?,?,?,?,?)";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getApellidos());
            ps.setString(3, e.getTelefono());
            ps.setString(4, e.getCorreo());
            ps.setString(5, e.getPuesto());
            ps.executeUpdate();
            try (ResultSet gk = ps.getGeneratedKeys()) {
                if (gk.next()) e.setIdEmpleado(gk.getInt(1));
            }
        }
    }

    // ── Mapeo ────────────────────────────────────────────────────────────────

    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        Usuario u = new Usuario();
        u.setIdUsuario(rs.getInt("id_usuario"));
        u.setIdEmpleado(rs.getInt("id_empleado"));
        u.setUsername(rs.getString("username"));
        u.setPassword(rs.getString("password"));
        u.setRol(rs.getString("rol"));
        u.setActivo(rs.getBoolean("activo"));
        u.setIntentosFallidos(rs.getInt("intentos_fallidos"));
        Timestamp ts = rs.getTimestamp("bloqueado_hasta");
        if (ts != null) u.setBloqueadoHasta(ts.toLocalDateTime());

        // Empleado del JOIN
        try {
            Empleado e = new Empleado();
            e.setIdEmpleado(rs.getInt("id_empleado"));
            e.setNombre(rs.getString("nombre"));
            e.setApellidos(rs.getString("apellidos"));
            e.setTelefono(rs.getString("telefono"));
            e.setCorreo(rs.getString("correo"));
            e.setPuesto(rs.getString("puesto"));
            u.setEmpleado(e);
        } catch (SQLException ignored) {}

        return u;
    }
}
