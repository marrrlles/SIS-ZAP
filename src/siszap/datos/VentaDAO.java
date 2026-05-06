package siszap.datos;

import siszap.config.Conexion;
import siszap.modelo.DetalleVenta;
import siszap.modelo.Venta;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Capa de acceso a datos — Ventas.
 * Registra venta + detalles + descuento de stock en una sola transacción.
 */
public class VentaDAO {

    private final ProductoDAO productoDAO = new ProductoDAO();

    /**
     * Registra la venta completa:
     * 1. Inserta cabecera VENTAS.
     * 2. Inserta DETALLE_VENTAS.
     * 3. Descuenta stock en PRODUCTOS.
     * Todo dentro de una transacción atómica.
     */
    public void registrar(Venta venta) throws Exception {
        Connection con = null;
        try {
            con = Conexion.getConnection();
            con.setAutoCommit(false);

            // 1. Cabecera
            int idVenta = insertarCabecera(con, venta);
            venta.setIdVenta(idVenta);

            // 2. Detalles + stock
            for (DetalleVenta dv : venta.getDetalles()) {
                dv.setIdVenta(idVenta);
                insertarDetalle(con, dv);
                productoDAO.descontarStock(con, dv.getIdProducto(), dv.getCantidad());
            }

            con.commit();
        } catch (Exception e) {
            if (con != null) { try { con.rollback(); } catch (SQLException ignored) {} }
            throw e;
        } finally {
            if (con != null) { try { con.setAutoCommit(true); con.close(); } catch (SQLException ignored) {} }
        }
    }

    private int insertarCabecera(Connection con, Venta v) throws SQLException {
        String sql = "INSERT INTO VENTAS (id_usuario, fecha_venta, total, forma_pago) VALUES (?,NOW(),?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, v.getIdUsuario());
            ps.setBigDecimal(2, v.getTotal());
            ps.setString(3, v.getFormaPago());
            ps.executeUpdate();
            try (ResultSet gk = ps.getGeneratedKeys()) {
                if (gk.next()) return gk.getInt(1);
            }
        }
        throw new SQLException("No se pudo obtener ID de la venta registrada.");
    }

    private void insertarDetalle(Connection con, DetalleVenta dv) throws SQLException {
        String sql = "INSERT INTO DETALLE_VENTAS (id_venta, id_producto, cantidad, precio_unitario, subtotal) " +
                     "VALUES (?,?,?,?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, dv.getIdVenta());
            ps.setInt(2, dv.getIdProducto());
            ps.setInt(3, dv.getCantidad());
            ps.setBigDecimal(4, dv.getPrecioUnitario());
            ps.setBigDecimal(5, dv.getSubtotal());
            ps.executeUpdate();
            try (ResultSet gk = ps.getGeneratedKeys()) {
                if (gk.next()) dv.setIdDetalleVenta(gk.getInt(1));
            }
        }
    }

    public List<Venta> listarRecientes(int limite) throws SQLException {
        List<Venta> lista = new ArrayList<>();
        String sql = "SELECT v.*, u.username FROM VENTAS v " +
                     "JOIN USUARIOS u ON v.id_usuario = u.id_usuario " +
                     "ORDER BY v.fecha_venta DESC LIMIT ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, limite);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Venta v = new Venta();
                    v.setIdVenta(rs.getInt("id_venta"));
                    v.setIdUsuario(rs.getInt("id_usuario"));
                    v.setFechaVenta(rs.getTimestamp("fecha_venta").toLocalDateTime());
                    v.setTotal(rs.getBigDecimal("total"));
                    v.setFormaPago(rs.getString("forma_pago"));
                    lista.add(v);
                }
            }
        }
        return lista;
    }
}
