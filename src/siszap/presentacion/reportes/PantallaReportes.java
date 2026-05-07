package siszap.presentacion.reportes;

import siszap.util.Estilos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Pantalla de Reportes — SIS-ZAP.
 * Módulo 31: Reportes de ventas e inventario.
 * Diseño integrado al JFrame principal mediante JPanel.
 */
public class PantallaReportes extends JPanel {

    private JComboBox<String> cmbReporte;
    private JTable tabla;
    private DefaultTableModel modelo;

    private JLabel lblTotalVentas;
    private JLabel lblProductosVendidos;
    private JLabel lblStockBajo;

    public PantallaReportes() {
        super(new BorderLayout(0, 0));
        setBackground(Estilos.GRIS_CLARO);
        initComponents();
        generarReporte();
    }

    private void initComponents() {
        JPanel top = new JPanel(new BorderLayout(10, 0));
        top.setBackground(Color.WHITE);
        top.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, Estilos.GRIS_BORDE),
            BorderFactory.createEmptyBorder(12, 16, 12, 16)
        ));
        add(top, BorderLayout.NORTH);

        JLabel titulo = Estilos.labelSeccion("📊  Reportes");
        titulo.setFont(Estilos.FONT_TITULO);
        top.add(titulo, BorderLayout.WEST);

        JPanel filtros = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        filtros.setBackground(Color.WHITE);

        filtros.add(Estilos.label("Tipo de reporte:"));

        cmbReporte = new JComboBox<>(new String[]{
            "Ventas del día",
            "Productos más vendidos",
            "Inventario actual",
            "Productos con stock bajo",
            "Ventas por forma de pago"
        });
        cmbReporte.setFont(Estilos.FONT_ETIQUETA);
        cmbReporte.setPreferredSize(new Dimension(210, 32));
        filtros.add(cmbReporte);

        JButton btnGenerar = Estilos.btnPrimario("Generar");
        btnGenerar.addActionListener(e -> generarReporte());
        filtros.add(btnGenerar);

        top.add(filtros, BorderLayout.EAST);

        JPanel contenido = new JPanel(new BorderLayout(0, 10));
        contenido.setBackground(Estilos.GRIS_CLARO);
        contenido.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        add(contenido, BorderLayout.CENTER);

        JPanel tarjetas = new JPanel(new GridLayout(1, 3, 12, 0));
        tarjetas.setBackground(Estilos.GRIS_CLARO);

        lblTotalVentas = new JLabel("$0.00");
        lblProductosVendidos = new JLabel("0");
        lblStockBajo = new JLabel("0");

        tarjetas.add(crearTarjeta("Total vendido", lblTotalVentas, "Ventas registradas"));
        tarjetas.add(crearTarjeta("Productos vendidos", lblProductosVendidos, "Unidades vendidas"));
        tarjetas.add(crearTarjeta("Stock bajo", lblStockBajo, "Productos por reabastecer"));

        contenido.add(tarjetas, BorderLayout.NORTH);

        modelo = new DefaultTableModel();
        tabla = new JTable(modelo);
        Estilos.estilizarTabla(tabla);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Estilos.GRIS_BORDE),
            "  Resultado del reporte  "
        ));

        contenido.add(scroll, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        bottom.setBackground(Color.WHITE);
        bottom.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Estilos.GRIS_BORDE));

        JButton btnLimpiar = Estilos.btnSecundario("Limpiar");
        JButton btnExportar = Estilos.btnPrimario("Exportar");

        btnLimpiar.addActionListener(e -> limpiar());
        btnExportar.addActionListener(e -> exportar());

        bottom.add(btnLimpiar);
        bottom.add(btnExportar);

        add(bottom, BorderLayout.SOUTH);
    }

    private JPanel crearTarjeta(String titulo, JLabel valor, String descripcion) {
        JPanel panel = new JPanel(new BorderLayout(4, 4));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Estilos.GRIS_BORDE, 1, true),
            BorderFactory.createEmptyBorder(14, 16, 14, 16)
        ));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(Estilos.FONT_SECCION);
        lblTitulo.setForeground(Estilos.AZUL_PRIMARIO);

        valor.setFont(Estilos.FONT_TOTAL);
        valor.setForeground(Estilos.AZUL_PRIMARIO);

        JLabel lblDesc = new JLabel(descripcion);
        lblDesc.setFont(Estilos.FONT_ETIQUETA);
        lblDesc.setForeground(Color.GRAY);

        panel.add(lblTitulo, BorderLayout.NORTH);
        panel.add(valor, BorderLayout.CENTER);
        panel.add(lblDesc, BorderLayout.SOUTH);

        return panel;
    }

    private void generarReporte() {
        String opcion = cmbReporte.getSelectedItem().toString();

        switch (opcion) {
            case "Ventas del día" -> reporteVentasDia();
            case "Productos más vendidos" -> reporteProductosMasVendidos();
            case "Inventario actual" -> reporteInventarioActual();
            case "Productos con stock bajo" -> reporteStockBajo();
            case "Ventas por forma de pago" -> reporteFormaPago();
        }
    }

    private void reporteVentasDia() {
        modelo.setColumnIdentifiers(new String[]{
            "ID Venta", "Fecha", "Vendedor", "Forma de pago", "Total"
        });
        modelo.setRowCount(0);

        modelo.addRow(new Object[]{1, "2026-05-07", "admin", "Efectivo", "$850.00"});
        modelo.addRow(new Object[]{2, "2026-05-07", "vendedor", "Tarjeta", "$620.00"});
        modelo.addRow(new Object[]{3, "2026-05-07", "admin", "Efectivo", "$350.00"});

        lblTotalVentas.setText("$1,820.00");
        lblProductosVendidos.setText("7");
        lblStockBajo.setText("2");
    }

    private void reporteProductosMasVendidos() {
        modelo.setColumnIdentifiers(new String[]{
            "ID", "Producto", "Categoría", "Talla", "Cantidad vendida", "Total"
        });
        modelo.setRowCount(0);

        modelo.addRow(new Object[]{1, "Tenis Escolar", "Niño", "22", 5, "$1,400.00"});
        modelo.addRow(new Object[]{2, "Bota Vaquera", "Caballero", "27", 3, "$2,550.00"});
        modelo.addRow(new Object[]{3, "Sandalia Elegante", "Dama", "24", 2, "$700.00"});

        lblTotalVentas.setText("$4,650.00");
        lblProductosVendidos.setText("10");
        lblStockBajo.setText("2");
    }

    private void reporteInventarioActual() {
        modelo.setColumnIdentifiers(new String[]{
            "ID", "Producto", "Categoría", "Talla", "Precio", "Stock", "Stock mínimo"
        });
        modelo.setRowCount(0);

        modelo.addRow(new Object[]{1, "Sandalia Elegante", "Dama", "24", "$350.00", 10, 3});
        modelo.addRow(new Object[]{2, "Mocasín Clásico", "Caballero", "28", "$620.00", 2, 3});
        modelo.addRow(new Object[]{3, "Tenis Running", "Deportivo", "26", "$750.00", 0, 3});

        lblTotalVentas.setText("$0.00");
        lblProductosVendidos.setText("0");
        lblStockBajo.setText("2");
    }

    private void reporteStockBajo() {
        modelo.setColumnIdentifiers(new String[]{
            "ID", "Producto", "Categoría", "Talla", "Stock", "Stock mínimo", "Estado"
        });
        modelo.setRowCount(0);

        modelo.addRow(new Object[]{2, "Mocasín Clásico", "Caballero", "28", 2, 3, "BAJO"});
        modelo.addRow(new Object[]{3, "Tenis Running", "Deportivo", "26", 0, 3, "AGOTADO"});

        lblTotalVentas.setText("$0.00");
        lblProductosVendidos.setText("0");
        lblStockBajo.setText("2");
    }

    private void reporteFormaPago() {
        modelo.setColumnIdentifiers(new String[]{
            "Forma de pago", "Cantidad de ventas", "Total vendido"
        });
        modelo.setRowCount(0);

        modelo.addRow(new Object[]{"Efectivo", 8, "$5,320.00"});
        modelo.addRow(new Object[]{"Tarjeta", 4, "$3,180.00"});

        lblTotalVentas.setText("$8,500.00");
        lblProductosVendidos.setText("12");
        lblStockBajo.setText("2");
    }

    private void limpiar() {
        modelo.setRowCount(0);
        lblTotalVentas.setText("$0.00");
        lblProductosVendidos.setText("0");
        lblStockBajo.setText("0");
    }

    private void exportar() {
        JOptionPane.showMessageDialog(
            this,
            "La exportación del reporte se puede agregar como mejora posterior.",
            "Exportar reporte",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}