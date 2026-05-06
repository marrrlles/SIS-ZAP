package siszap.modelo;

import java.math.BigDecimal;

public class Producto {
    private int        idProducto;
    private int        idCategoria;
    private String     nombreProducto;
    private String     modelo;
    private String     talla;
    private BigDecimal precio;
    private int        stock;
    private int        stockMinimo;

    // Para joins
    private String nombreCategoria;

    public Producto() {}

    // Getters / Setters
    public int        getIdProducto()               { return idProducto; }
    public void       setIdProducto(int id)          { this.idProducto = id; }
    public int        getIdCategoria()               { return idCategoria; }
    public void       setIdCategoria(int id)         { this.idCategoria = id; }
    public String     getNombreProducto()            { return nombreProducto; }
    public void       setNombreProducto(String n)    { this.nombreProducto = n; }
    public String     getModelo()                    { return modelo; }
    public void       setModelo(String m)            { this.modelo = m; }
    public String     getTalla()                     { return talla; }
    public void       setTalla(String t)             { this.talla = t; }
    public BigDecimal getPrecio()                    { return precio; }
    public void       setPrecio(BigDecimal p)        { this.precio = p; }
    public int        getStock()                     { return stock; }
    public void       setStock(int s)                { this.stock = s; }
    public int        getStockMinimo()               { return stockMinimo; }
    public void       setStockMinimo(int sm)         { this.stockMinimo = sm; }
    public String     getNombreCategoria()           { return nombreCategoria; }
    public void       setNombreCategoria(String nc)  { this.nombreCategoria = nc; }

    /** Badge de stock: 0=agotado(rojo), 1-4=bajo(amarillo), 5+=ok(verde). */
    public int estadoStock() {
        if (stock == 0)          return 0;
        if (stock < stockMinimo) return 1;
        return 2;
    }

    @Override public String toString() {
        return nombreProducto + " | Talla " + talla + " | $" + precio;
    }
}
