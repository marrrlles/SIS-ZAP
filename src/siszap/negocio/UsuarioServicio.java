package siszap.negocio;

import siszap.datos.UsuarioDAO;
import siszap.modelo.Empleado;
import siszap.modelo.Usuario;
import siszap.util.Sesion;

import java.sql.SQLException;
import java.util.List;

/**
 * Capa de lógica de negocio — Usuarios y autenticación.
 */
public class UsuarioServicio {

    private final UsuarioDAO dao = new UsuarioDAO();

    // ── Autenticación ─────────────────────────────────────────────────────────

    /**
     * Valida credenciales y abre sesión.
     * @throws Exception con mensaje descriptivo si falla.
     */
    public Usuario login(String username, String password) throws Exception {
        if (username == null || username.isBlank()) throw new Exception("Ingresa tu nombre de usuario.");
        if (password == null || password.isEmpty())  throw new Exception("Ingresa tu contraseña.");

        Usuario u = dao.autenticar(username, password);
        Sesion.iniciar(u);
        return u;
    }

    public void logout() { Sesion.cerrar(); }

    // ── Gestión de usuarios ───────────────────────────────────────────────────

    public List<Usuario> listarUsuarios() throws SQLException {
        return dao.listarTodos();
    }

    /**
     * Crea un nuevo empleado+usuario en un solo flujo.
     * Valida política de contraseñas (mín 8 chars, al menos 1 número).
     */
    public void crearUsuario(Empleado emp, String username, String rol, String password) throws Exception {
        validarPassword(password);
        if (username == null || username.length() < 3) throw new Exception("El username debe tener mínimo 3 caracteres.");
        if (rol == null || (!rol.equals("Administrador") && !rol.equals("Vendedor")))
            throw new Exception("Rol inválido.");

        dao.guardarEmpleado(emp);
        Usuario u = new Usuario();
        u.setIdEmpleado(emp.getIdEmpleado());
        u.setUsername(username);
        u.setRol(rol);
        u.setActivo(true);
        dao.guardar(u, password);
    }

    public void actualizarUsuario(Usuario u) throws SQLException {
        dao.actualizar(u);
    }

    public void cambiarPassword(int idUsuario, String nuevaPassword) throws Exception {
        validarPassword(nuevaPassword);
        dao.cambiarPassword(idUsuario, nuevaPassword);
    }

    public void eliminarUsuario(int idUsuario) throws SQLException {
        dao.eliminar(idUsuario);
    }

    public void desbloquearUsuario(int idUsuario) throws SQLException {
        dao.desbloquear(idUsuario);
    }

    public List<Empleado> listarEmpleados() throws SQLException {
        return dao.listarEmpleados();
    }

    // ── Validaciones ──────────────────────────────────────────────────────────

    private void validarPassword(String p) throws Exception {
        if (p == null || p.length() < 8)
            throw new Exception("La contraseña debe tener mínimo 8 caracteres.");
        if (!p.matches(".*\\d.*"))
            throw new Exception("La contraseña debe contener al menos un número.");
    }
}
