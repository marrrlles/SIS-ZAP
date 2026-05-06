package siszap.modelo;

import java.math.BigDecimal;

public class DetalleVenta {
    private int        idDetalleVenta;
    private int        idVenta;
    private int        idProducto;
    private int        cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;

    // Para mostrar en tabla
    private String nombreProducto;
    private String talla;

    public DetalleVenta() {}

    public DetalleVenta(int idProducto, String nombre, String talla,
                        BigDecimal precio, int cantidad) {
        this.idProducto     = idProducto;
        this.nombreProducto = nombre;
        this.talla          = talla;
        this.precioUnitario = precio;
        this.cantidad       = cantidad;
        calcularSubtotal();
    }

    public void calcularSubtotal() {
        this.subtotal = precioUnitario.multiply(BigDecimal.valueOf(cantidad));
    }

    // Getters / Setters
    public int        getIdDetalleVenta()             { return idDetalleVenta; }
    public void       setIdDetalleVenta(int id)       { this.idDetalleVenta = id; }
    public int        getIdVenta()                    { return idVenta; }
    public void       setIdVenta(int id)              { this.idVenta = id; }
    public int        getIdProducto()                 { return idProducto; }
    public void       setIdProducto(int id)           { this.idProducto = id; }
    public int        getCantidad()                   { return cantidad; }
    public void       setCantidad(int c)              { this.cantidad = c; calcularSubtotal(); }
    public BigDecimal getPrecioUnitario()             { return precioUnitario; }
    public void       setPrecioUnitario(BigDecimal p) { this.precioUnitario = p; calcularSubtotal(); }
    public BigDecimal getSubtotal()                   { return subtotal; }
    public void       setSubtotal(BigDecimal s)       { this.subtotal = s; }
    public String     getNombreProducto()             { return nombreProducto; }
    public void       setNombreProducto(String n)     { this.nombreProducto = n; }
    public String     getTalla()                      { return talla; }
    public void       setTalla(String t)              { this.talla = t; }
}
