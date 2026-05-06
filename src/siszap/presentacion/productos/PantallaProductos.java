package siszap.presentacion.productos;

import siszap.modelo.Categoria;
import siszap.modelo.Producto;
import siszap.negocio.ProductoServicio;
import siszap.util.Estilos;
import siszap.util.Sesion;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

/**
 * Pantalla de Productos / Catálogo — SIS-ZAP.
 * CRUD completo con búsqueda en tiempo real y badges de stock.
 */
public class PantallaProductos extends JPanel {

    private final ProductoServicio servicio = new ProductoServicio();

    private JTextField     txtBuscar;
    private JTable         tabla;
    private DefaultTableModel modelo;

    // Columnas
    private static final String[] COLUMNAS =
        {"ID", "Nombre", "Categoría", "Talla", "Precio", "Stock", "Estado"};

    public PantallaProductos() {
        super(new BorderLayout(0, 0));
        setBackground(Estilos.GRIS_CLARO);
        initComponents();
        cargarDatos(null);
    }

    // ── UI ────────────────────────────────────────────────────────────────────

    private void initComponents() {
        // ── Barra superior ───────────────────────────────────────────────────
        JPanel top = new JPanel(new BorderLayout(10, 0));
        top.setBackground(Color.WHITE);
        top.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, Estilos.GRIS_BORDE),
            BorderFactory.createEmptyBorder(12, 16, 12, 16)));
        add(top, BorderLayout.NORTH);

        JLabel titulo = Estilos.labelSeccion("👟  Catálogo de Productos");
        titulo.setFont(Estilos.FONT_TITULO);
        top.add(titulo, BorderLayout.WEST);

        JPanel topDerecho = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        topDerecho.setBackground(Color.WHITE);

        txtBuscar = new JTextField(18);
        txtBuscar.setPreferredSize(new Dimension(200, 32));
        Estilos.estilizarCampo(txtBuscar);
        txtBuscar.setToolTipText("Buscar por nombre, categoría o talla...");
        topDerecho.add(new JLabel("🔍"));
        topDerecho.add(txtBuscar);

        if (Sesion.esAdministrador()) {
            JButton btnNuevo = Estilos.btnPrimario("+ Nuevo Producto");
            btnNuevo.addActionListener(e -> abrirFormulario(null));
            topDerecho.add(btnNuevo);
        }
        top.add(topDerecho, BorderLayout.EAST);

        // Búsqueda en tiempo real
        txtBuscar.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e)  { filtrar(); }
            public void removeUpdate(DocumentEvent e)  { filtrar(); }
            public void changedUpdate(DocumentEvent e) { filtrar(); }
        });

        // ── Tabla ─────────────────────────────────────────────────────────────
        modelo = new DefaultTableModel(COLUMNAS, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        Estilos.estilizarTabla(tabla);
        tabla.getColumnModel().getColumn(0).setMaxWidth(50);
        tabla.getColumnModel().getColumn(3).setMaxWidth(60);
        tabla.getColumnModel().getColumn(5).setMaxWidth(60);
        tabla.getColumnModel().getColumn(6).setMaxWidth(90);

        // Renderer personalizado para columna Estado (badge de color)
        tabla.getColumnModel().getColumn(6).setCellRenderer(new BadgeStockRenderer());

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        add(scroll, BorderLayout.CENTER);

        // ── Barra de acciones inferior ────────────────────────────────────────
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        bottom.setBackground(Color.WHITE);
        bottom.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Estilos.GRIS_BORDE));

        if (Sesion.esAdministrador()) {
            JButton btnEditar   = Estilos.btnPrimario("✏ Editar");
            JButton btnEliminar = Estilos.btnAccion("🗑 Eliminar");

            btnEditar.addActionListener(e -> editarSeleccionado());
            btnEliminar.addActionListener(e -> eliminarSeleccionado());

            bottom.add(btnEditar);
            bottom.add(btnEliminar);
        }

        JButton btnRefrescar = Estilos.btnSecundario("↻ Actualizar");
        btnRefrescar.addActionListener(e -> cargarDatos(null));
        bottom.add(btnRefrescar);
        add(bottom, BorderLayout.SOUTH);
    }

    // ── Lógica de pantalla ────────────────────────────────────────────────────

    private void filtrar() {
        String termino = txtBuscar.getText().trim();
        cargarDatos(termino.isEmpty() ? null : termino);
    }

    private void cargarDatos(String termino) {
        try {
            List<Producto> lista = (termino == null)
                ? servicio.listar() : servicio.buscar(termino);
            poblarTabla(lista);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error al cargar productos: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void poblarTabla(List<Producto> lista) {
        modelo.setRowCount(0);
        for (Producto p : lista) {
            String estado;
            switch (p.estadoStock()) {
                case 0  -> estado = "AGOTADO";
                case 1  -> estado = "BAJO";
                default -> estado = "OK";
            }
            modelo.addRow(new Object[]{
                p.getIdProducto(),
                p.getNombreProducto(),
                p.getNombreCategoria(),
                p.getTalla(),
                String.format("$%.2f", p.getPrecio()),
                p.getStock(),
                estado
            });
        }
    }

    private void abrirFormulario(Producto productoExistente) {
        FormularioProducto dlg = new FormularioProducto(
            SwingUtilities.getWindowAncestor(this),
            productoExistente, servicio);
        dlg.setVisible(true);
        if (dlg.isGuardado()) cargarDatos(null);
    }

    private void editarSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) { mostrarAviso("Selecciona un producto para editar."); return; }
        int id = (int) modelo.getValueAt(fila, 0);
        try {
            Producto p = servicio.buscarPorId(id);
            abrirFormulario(p);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) { mostrarAviso("Selecciona un producto para eliminar."); return; }
        String nombre = (String) modelo.getValueAt(fila, 1);
        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Eliminar el producto \"" + nombre + "\"?\nEsta acción no se puede deshacer.",
            "Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) return;
        try {
            int id = (int) modelo.getValueAt(fila, 0);
            servicio.eliminar(id);
            cargarDatos(null);
            JOptionPane.showMessageDialog(this, "Producto eliminado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "No se puede eliminar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarAviso(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Aviso", JOptionPane.INFORMATION_MESSAGE);
    }

    // ── Renderer de badge de stock ────────────────────────────────────────────

    private static class BadgeStockRenderer extends javax.swing.table.DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable t, Object val,
                boolean sel, boolean foc, int row, int col) {
            JLabel l = (JLabel) super.getTableCellRendererComponent(t, val, sel, foc, row, col);
            l.setHorizontalAlignment(SwingConstants.CENTER);
            l.setFont(new Font("Segoe UI", Font.BOLD, 10));
            l.setOpaque(true);
            String v = val == null ? "" : val.toString();
            switch (v) {
                case "AGOTADO" -> { l.setBackground(Estilos.NARANJA_ROJO);  l.setForeground(Color.WHITE); }
                case "BAJO"    -> { l.setBackground(Estilos.AMARILLO_STOCK); l.setForeground(Color.BLACK); }
                default        -> { l.setBackground(new Color(0xC8E6C9));    l.setForeground(new Color(0x1B5E20)); }
            }
            if (sel) l.setBorder(BorderFactory.createLineBorder(Estilos.AZUL_PRIMARIO, 1));
            else     l.setBorder(BorderFactory.createEmptyBorder(2, 6, 2, 6));
            return l;
        }
    }
}
