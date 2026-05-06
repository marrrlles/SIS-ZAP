package siszap.modelo;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Venta {
    private int           idVenta;
    private int           idUsuario;
    private LocalDateTime fechaVenta;
    private BigDecimal    total;
    private String        formaPago;    // Efectivo | Tarjeta
    private List<DetalleVenta> detalles = new ArrayList<>();

    public Venta() { this.total = BigDecimal.ZERO; }

    public int           getIdVenta()               { return idVenta; }
    public void          setIdVenta(int id)          { this.idVenta = id; }
    public int           getIdUsuario()              { return idUsuario; }
    public void          setIdUsuario(int id)        { this.idUsuario = id; }
    public LocalDateTime getFechaVenta()             { return fechaVenta; }
    public void          setFechaVenta(LocalDateTime f){ this.fechaVenta = f; }
    public BigDecimal    getTotal()                  { return total; }
    public void          setTotal(BigDecimal t)      { this.total = t; }
    public String        getFormaPago()              { return formaPago; }
    public void          setFormaPago(String fp)     { this.formaPago = fp; }
    public List<DetalleVenta> getDetalles()          { return detalles; }
    public void          setDetalles(List<DetalleVenta> d){ this.detalles = d; }

    public void agregarDetalle(DetalleVenta dv) { detalles.add(dv); recalcularTotal(); }
    public void quitarDetalle(int index)        { detalles.remove(index); recalcularTotal(); }

    public void recalcularTotal() {
        total = detalles.stream()
            .map(DetalleVenta::getSubtotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
