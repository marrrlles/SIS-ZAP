package siszap.negocio;

import siszap.datos.VentaDAO;
import siszap.modelo.DetalleVenta;
import siszap.modelo.Producto;
import siszap.modelo.Venta;
import siszap.util.Sesion;

import java.util.List;

/**
 * Capa de lógica de negocio — Ventas (POS).
 */
public class VentaServicio {

    private final VentaDAO dao = new VentaDAO();

    /**
     * Registra la venta completa.
     * Verifica que el carrito no esté vacío y que haya sesión activa.
     */
    public void registrar(Venta venta) throws Exception {
        if (venta.getDetalles() == null || venta.getDetalles().isEmpty())
            throw new Exception("El carrito está vacío.");
        if (!Sesion.isActiva())
            throw new Exception("Sesión expirada. Por favor inicia sesión nuevamente.");

        venta.setIdUsuario(Sesion.getUsuario().getIdUsuario());
        venta.recalcularTotal();
        dao.registrar(venta);
    }

    /**
     * Valida antes de agregar al carrito:
     * - Que haya stock disponible.
     * - Que la cantidad sea positiva.
     */
    public void validarAgregarAlCarrito(Producto p, int cantidad, List<DetalleVenta> carritoActual) throws Exception {
        if (cantidad <= 0) throw new Exception("La cantidad debe ser mayor a cero.");

        // Calcular cuánto ya está en carrito
        int yaEnCarrito = carritoActual.stream()
            .filter(dv -> dv.getIdProducto() == p.getIdProducto())
            .mapToInt(DetalleVenta::getCantidad).sum();

        if (p.getStock() < (yaEnCarrito + cantidad))
            throw new Exception("Stock insuficiente. Disponible: " + (p.getStock() - yaEnCarrito));
    }

    public List<Venta> listarRecientes(int limite) throws Exception {
        return dao.listarRecientes(limite);
    }
}
