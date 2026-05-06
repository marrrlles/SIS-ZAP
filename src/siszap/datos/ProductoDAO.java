package siszap.datos;

import siszap.config.Conexion;
import siszap.modelo.Categoria;
import siszap.modelo.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Capa de acceso a datos — Productos y Categorías.
 * PreparedStatements en todas las consultas (seguridad SIS-ZAP).
 */
public class ProductoDAO {

    // ── Categorías ────────────────────────────────────────────────────────────

    public List<Categoria> listarCategorias() throws SQLException {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT * FROM CATEGORIAS ORDER BY nombre_categoria";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next())
                lista.add(new Categoria(rs.getInt("id_categoria"),
                    rs.getString("nombre_categoria"), rs.getString("descripcion")));
        }
        return lista;
    }

    // ── Productos — Consultas ─────────────────────────────────────────────────

    public List<Producto> listarTodos() throws SQLException {
        String sql = "SELECT p.*, c.nombre_categoria " +
                     "FROM PRODUCTOS p JOIN CATEGORIAS c ON p.id_categoria = c.id_categoria " +
                     "ORDER BY p.nombre_producto";
        return ejecutarQuery(sql);
    }

    public List<Producto> buscar(String termino) throws SQLException {
        String sql = "SELECT p.*, c.nombre_categoria " +
                     "FROM PRODUCTOS p JOIN CATEGORIAS c ON p.id_categoria = c.id_categoria " +
                     "WHERE p.nombre_producto LIKE ? OR c.nombre_categoria LIKE ? OR p.talla LIKE ? " +
                     "ORDER BY p.nombre_producto";
        String like = "%" + termino + "%";
        List<Producto> lista = new ArrayList<>();
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, like); ps.setString(2, like); ps.setString(3, like);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapearProducto(rs));
            }
        }
        return lista;
    }

    public Producto buscarPorId(int id) throws SQLException {
        String sql = "SELECT p.*, c.nombre_categoria " +
                     "FROM PRODUCTOS p JOIN CATEGORIAS c ON p.id_categoria = c.id_categoria " +
                     "WHERE p.id_producto = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapearProducto(rs);
            }
        }
        return null;
    }

    public List<Producto> listarConStock() throws SQLException {
        String sql = "SELECT p.*, c.nombre_categoria " +
                     "FROM PRODUCTOS p JOIN CATEGORIAS c ON p.id_categoria = c.id_categoria " +
                     "WHERE p.stock > 0 ORDER BY p.nombre_producto";
        return ejecutarQuery(sql);
    }

    // ── Productos — CRUD ──────────────────────────────────────────────────────

    public void guardar(Producto p) throws SQLException {
        String sql = "INSERT INTO PRODUCTOS (id_categoria, nombre_producto, modelo, talla, precio, stock, stock_minimo) " +
                     "VALUES (?,?,?,?,?,?,?)";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, p.getIdCategoria());
            ps.setString(2, p.getNombreProducto());
            ps.setString(3, p.getModelo());
            ps.setString(4, p.getTalla());
            ps.setBigDecimal(5, p.getPrecio());
            ps.setInt(6, p.getStock());
            ps.setInt(7, p.getStockMinimo());
            ps.executeUpdate();
            try (ResultSet gk = ps.getGeneratedKeys()) {
                if (gk.next()) p.setIdProducto(gk.getInt(1));
            }
        }
    }

    public void actualizar(Producto p) throws SQLException {
        String sql = "UPDATE PRODUCTOS SET id_categoria=?, nombre_producto=?, modelo=?, talla=?, " +
                     "precio=?, stock=?, stock_minimo=? WHERE id_producto=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getIdCategoria());
            ps.setString(2, p.getNombreProducto());
            ps.setString(3, p.getModelo());
            ps.setString(4, p.getTalla());
            ps.setBigDecimal(5, p.getPrecio());
            ps.setInt(6, p.getStock());
            ps.setInt(7, p.getStockMinimo());
            ps.setInt(8, p.getIdProducto());
            ps.executeUpdate();
        }
    }

    public void eliminar(int idProducto) throws SQLException {
        String sql = "DELETE FROM PRODUCTOS WHERE id_producto=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            ps.executeUpdate();
        }
    }

    /** Descuenta stock al vender (llamado desde VentaDAO dentro de transacción). */
    public void descontarStock(Connection con, int idProducto, int cantidad) throws SQLException {
        String sql = "UPDATE PRODUCTOS SET stock = stock - ? WHERE id_producto = ? AND stock >= ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, cantidad);
            ps.setInt(2, idProducto);
            ps.setInt(3, cantidad);
            int filas = ps.executeUpdate();
            if (filas == 0) throw new SQLException("Stock insuficiente para el producto ID " + idProducto);
        }
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    private List<Producto> ejecutarQuery(String sql) throws SQLException {
        List<Producto> lista = new ArrayList<>();
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapearProducto(rs));
        }
        return lista;
    }

    private Producto mapearProducto(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setIdProducto(rs.getInt("id_producto"));
        p.setIdCategoria(rs.getInt("id_categoria"));
        p.setNombreProducto(rs.getString("nombre_producto"));
        p.setModelo(rs.getString("modelo"));
        p.setTalla(rs.getString("talla"));
        p.setPrecio(rs.getBigDecimal("precio"));
        p.setStock(rs.getInt("stock"));
        p.setStockMinimo(rs.getInt("stock_minimo"));
        try { p.setNombreCategoria(rs.getString("nombre_categoria")); }
        catch (SQLException ignored) {}
        return p;
    }
}
