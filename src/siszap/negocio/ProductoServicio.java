package siszap.negocio;

import siszap.datos.ProductoDAO;
import siszap.modelo.Categoria;
import siszap.modelo.Producto;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

/**
 * Capa de lógica de negocio — Productos y Catálogo.
 */
public class ProductoServicio {

    private final ProductoDAO dao = new ProductoDAO();

    public List<Producto>  listar()                     throws SQLException { return dao.listarTodos(); }
    public List<Producto>  buscar(String t)             throws SQLException { return dao.buscar(t); }
    public List<Producto>  listarConStock()             throws SQLException { return dao.listarConStock(); }
    public Producto        buscarPorId(int id)          throws SQLException { return dao.buscarPorId(id); }
    public List<Categoria> listarCategorias()           throws SQLException { return dao.listarCategorias(); }

    public void guardar(Producto p) throws Exception {
        validar(p);
        dao.guardar(p);
    }

    public void actualizar(Producto p) throws Exception {
        validar(p);
        dao.actualizar(p);
    }

    public void eliminar(int idProducto) throws SQLException {
        dao.eliminar(idProducto);
    }

    // ── Validaciones ──────────────────────────────────────────────────────────

    private void validar(Producto p) throws Exception {
        if (p.getNombreProducto() == null || p.getNombreProducto().isBlank())
            throw new Exception("El nombre del producto es obligatorio.");
        if (p.getIdCategoria() <= 0)
            throw new Exception("Selecciona una categoría.");
        if (p.getTalla() == null || p.getTalla().isBlank())
            throw new Exception("La talla es obligatoria.");
        if (p.getPrecio() == null || p.getPrecio().compareTo(BigDecimal.ZERO) <= 0)
            throw new Exception("El precio debe ser mayor a cero.");
        if (p.getStock() < 0)
            throw new Exception("El stock no puede ser negativo.");
    }
}
