package siszap.presentacion.ventas;

import siszap.modelo.DetalleVenta;
import siszap.modelo.Producto;
import siszap.modelo.Venta;
import siszap.negocio.ProductoServicio;
import siszap.negocio.VentaServicio;
import siszap.util.Estilos;
import siszap.util.Sesion;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Pantalla de Ventas (POS) — SIS-ZAP.
 * Panel izquierdo: carrito. Panel derecho: resumen y cobro.
 * Búsqueda de productos en tiempo real.
 */
public class PantallaVentas extends JPanel {

    private final ProductoServicio productoServicio = new ProductoServicio();
    private final VentaServicio    ventaServicio    = new VentaServicio();
    private final List<DetalleVenta> carrito        = new ArrayList<>();

    // Búsqueda y selección
    private JTextField           txtBuscarProducto;
    private DefaultListModel<Producto> modeloBusqueda;
    private JList<Producto>      listaBusqueda;
    private JSpinner             spnCantidad;

    // Carrito
    private JTable               tablaCarrito;
    private DefaultTableModel    modeloCarrito;

    // Resumen
    private JLabel               lblSubtotal;
    private JLabel               lblTotal;
    private JComboBox<String>    cmbFormaPago;
    private JButton              btnConfirmar;

    private static final String[] COL_CARRITO =
        {"Producto", "Talla", "Precio Unit.", "Cantidad", "Subtotal"};

    public PantallaVentas() {
        super(new BorderLayout(0, 0));
        setBackground(Estilos.GRIS_CLARO);
        initComponents();
    }

    // ── UI ────────────────────────────────────────────────────────────────────

    private void initComponents() {
        // ── Encabezado ────────────────────────────────────────────────────────
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, Estilos.GRIS_BORDE),
            BorderFactory.createEmptyBorder(12, 16, 12, 16)));

        JLabel titulo = Estilos.labelSeccion("🛒  Punto de Venta");
        titulo.setFont(Estilos.FONT_TITULO);
        header.add(titulo, BorderLayout.WEST);

        String usuario = Sesion.getUsuario() != null ? Sesion.getUsuario().getUsername() : "-";
        JLabel lblUsuario = new JLabel("Vendedor: " + usuario + "   ");
        lblUsuario.setFont(Estilos.FONT_ETIQUETA);
        lblUsuario.setForeground(Color.GRAY);
        header.add(lblUsuario, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // ── Cuerpo principal ──────────────────────────────────────────────────
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
            crearPanelIzquierdo(), crearPanelDerecho());
        split.setDividerLocation(620);
        split.setDividerSize(4);
        split.setResizeWeight(0.65);
        split.setBorder(null);
        add(split, BorderLayout.CENTER);
    }

    // ── Panel izquierdo: buscador + carrito ───────────────────────────────────

    private JPanel crearPanelIzquierdo() {
        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setBackground(Estilos.GRIS_CLARO);
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 6));

        // ── Buscador ──────────────────────────────────────────────────────────
        JPanel buscadorPanel = new JPanel(new BorderLayout(6, 6));
        buscadorPanel.setBackground(Color.WHITE);
        buscadorPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Estilos.GRIS_BORDE, 1),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)));

        JLabel lbBuscar = Estilos.label("Buscar producto:");
        buscadorPanel.add(lbBuscar, BorderLayout.NORTH);

        txtBuscarProducto = new JTextField();
        Estilos.estilizarCampo(txtBuscarProducto);
        buscadorPanel.add(txtBuscarProducto, BorderLayout.CENTER);

        modeloBusqueda = new DefaultListModel<>();
        listaBusqueda  = new JList<>(modeloBusqueda);
        listaBusqueda.setFont(Estilos.FONT_TABLA);
        listaBusqueda.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaBusqueda.setFixedCellHeight(28);
        listaBusqueda.setCellRenderer(new ProductoListRenderer());

        JScrollPane scrollLista = new JScrollPane(listaBusqueda);
        scrollLista.setPreferredSize(new Dimension(0, 130));
        scrollLista.setBorder(BorderFactory.createLineBorder(Estilos.GRIS_BORDE));
        buscadorPanel.add(scrollLista, BorderLayout.SOUTH);

        // Búsqueda en tiempo real
        txtBuscarProducto.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e)  { buscarProducto(); }
            public void removeUpdate(DocumentEvent e)  { buscarProducto(); }
            public void changedUpdate(DocumentEvent e) { buscarProducto(); }
        });

        // ── Cantidad + agregar ────────────────────────────────────────────────
        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        addPanel.setBackground(Color.WHITE);

        addPanel.add(Estilos.label("Cantidad:"));
        spnCantidad = new JSpinner(new SpinnerNumberModel(1, 1, 9999, 1));
        spnCantidad.setPreferredSize(new Dimension(70, 30));
        addPanel.add(spnCantidad);

        JButton btnAgregar = Estilos.btnPrimario("+ Agregar al carrito");
        btnAgregar.addActionListener(e -> agregarAlCarrito());
        addPanel.add(btnAgregar);
        buscadorPanel.add(addPanel, BorderLayout.EAST);

        // Reordenar buscador con BoxLayout
        JPanel buscadorFull = new JPanel();
        buscadorFull.setLayout(new BoxLayout(buscadorFull, BoxLayout.Y_AXIS));
        buscadorFull.setBackground(Color.WHITE);
        buscadorFull.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Estilos.GRIS_BORDE, 1),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)));

        buscadorFull.add(Estilos.label("Buscar producto (nombre, talla, categoría):"));
        buscadorFull.add(Box.createVerticalStrut(4));
        buscadorFull.add(txtBuscarProducto);
        buscadorFull.add(Box.createVerticalStrut(6));
        buscadorFull.add(scrollLista);
        buscadorFull.add(Box.createVerticalStrut(8));

        JPanel cantRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        cantRow.setBackground(Color.WHITE);
        cantRow.add(Estilos.label("Cantidad:"));
        cantRow.add(spnCantidad);
        cantRow.add(btnAgregar);
        buscadorFull.add(cantRow);

        panel.add(buscadorFull, BorderLayout.NORTH);

        // ── Tabla carrito ─────────────────────────────────────────────────────
        modeloCarrito = new DefaultTableModel(COL_CARRITO, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tablaCarrito = new JTable(modeloCarrito);
        Estilos.estilizarTabla(tablaCarrito);
        tablaCarrito.getColumnModel().getColumn(1).setMaxWidth(60);
        tablaCarrito.getColumnModel().getColumn(3).setMaxWidth(70);

        JScrollPane scrollCarrito = new JScrollPane(tablaCarrito);
        scrollCarrito.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Estilos.GRIS_BORDE),
            "  Carrito de venta  "));

        // Botón eliminar fila del carrito
        JPanel abajo = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        abajo.setBackground(Estilos.GRIS_CLARO);
        JButton btnQuitarFila = Estilos.btnAccion("✕ Quitar seleccionado");
        btnQuitarFila.addActionListener(e -> quitarDeCarrito());
        JButton btnLimpiar = Estilos.btnSecundario("Limpiar carrito");
        btnLimpiar.addActionListener(e -> confirmarLimpiar());
        abajo.add(btnQuitarFila);
        abajo.add(btnLimpiar);

        JPanel carritoWrapper = new JPanel(new BorderLayout());
        carritoWrapper.add(scrollCarrito, BorderLayout.CENTER);
        carritoWrapper.add(abajo, BorderLayout.SOUTH);
        panel.add(carritoWrapper, BorderLayout.CENTER);

        return panel;
    }

    // ── Panel derecho: resumen de venta ───────────────────────────────────────

    private JPanel crearPanelDerecho() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 1, 0, 0, Estilos.GRIS_BORDE),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)));

        JLabel lResumen = Estilos.labelSeccion("Resumen de Venta");
        lResumen.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(lResumen);
        panel.add(Box.createVerticalStrut(16));

        // Subtotal
        JPanel rowSub = filaCosto("Subtotal:", "---");
        lblSubtotal = (JLabel) rowSub.getComponent(1);
        rowSub.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(rowSub);
        panel.add(Box.createVerticalStrut(8));

        // Separador
        JSeparator sep = new JSeparator();
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep.setForeground(Estilos.GRIS_BORDE);
        panel.add(sep);
        panel.add(Box.createVerticalStrut(8));

        // Total grande
        JLabel lTotalLabel = new JLabel("TOTAL:");
        lTotalLabel.setFont(Estilos.FONT_SECCION);
        lTotalLabel.setForeground(Estilos.AZUL_PRIMARIO);
        lTotalLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(lTotalLabel);

        lblTotal = new JLabel("$0.00");
        lblTotal.setFont(Estilos.FONT_TOTAL);
        lblTotal.setForeground(Estilos.AZUL_PRIMARIO);
        lblTotal.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(lblTotal);
        panel.add(Box.createVerticalStrut(20));

        // Forma de pago
        panel.add(Estilos.label("Forma de pago:"));
        panel.add(Box.createVerticalStrut(4));
        cmbFormaPago = new JComboBox<>(new String[]{"Efectivo", "Tarjeta"});
        cmbFormaPago.setFont(Estilos.FONT_ETIQUETA);
        cmbFormaPago.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        cmbFormaPago.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(cmbFormaPago);
        panel.add(Box.createVerticalGlue());
        panel.add(Box.createVerticalStrut(20));

        // Botón confirmar
        btnConfirmar = Estilos.btnAccion("✔  Confirmar Venta");
        btnConfirmar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        btnConfirmar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnConfirmar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnConfirmar.addActionListener(e -> confirmarVenta());
        panel.add(btnConfirmar);
        panel.add(Box.createVerticalStrut(8));

        JButton btnCancelar = Estilos.btnSecundario("✕  Cancelar Venta");
        btnCancelar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        btnCancelar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnCancelar.addActionListener(e -> confirmarLimpiar());
        panel.add(btnCancelar);

        return panel;
    }

    private JPanel filaCosto(String etiqueta, String valor) {
        JPanel fila = new JPanel(new BorderLayout());
        fila.setBackground(Color.WHITE);
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 24));
        JLabel le = Estilos.label(etiqueta); le.setForeground(Color.GRAY);
        JLabel lv = Estilos.label(valor);    lv.setHorizontalAlignment(SwingConstants.RIGHT);
        fila.add(le, BorderLayout.WEST);
        fila.add(lv, BorderLayout.EAST);
        return fila;
    }

    // ── Lógica POS ────────────────────────────────────────────────────────────

    private void buscarProducto() {
        String t = txtBuscarProducto.getText().trim();
        modeloBusqueda.clear();
        if (t.length() < 2) return;
        try {
            List<Producto> resultados = productoServicio.buscar(t);
            resultados.stream()
                .filter(p -> p.getStock() > 0)
                .forEach(modeloBusqueda::addElement);
        } catch (Exception ex) {
            // Sin resultado: ignorar
        }
    }

    private void agregarAlCarrito() {
        Producto seleccionado = listaBusqueda.getSelectedValue();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(this,
                "Selecciona un producto de la lista.", "Aviso",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int cantidad = (int) spnCantidad.getValue();
        try {
            ventaServicio.validarAgregarAlCarrito(seleccionado, cantidad, carrito);

            // Buscar si ya existe en carrito
            boolean encontrado = false;
            for (DetalleVenta dv : carrito) {
                if (dv.getIdProducto() == seleccionado.getIdProducto()) {
                    dv.setCantidad(dv.getCantidad() + cantidad);
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) {
                carrito.add(new DetalleVenta(
                    seleccionado.getIdProducto(),
                    seleccionado.getNombreProducto(),
                    seleccionado.getTalla(),
                    seleccionado.getPrecio(),
                    cantidad));
            }
            actualizarTablaCarrito();
            actualizarResumen();
            spnCantidad.setValue(1);
            txtBuscarProducto.setText("");
            modeloBusqueda.clear();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Stock insuficiente",
                JOptionPane.WARNING_MESSAGE);
        }
    }

    private void quitarDeCarrito() {
        int fila = tablaCarrito.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this,
                "Selecciona una fila del carrito para quitar.", "Aviso",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        carrito.remove(fila);
        actualizarTablaCarrito();
        actualizarResumen();
    }

    private void confirmarLimpiar() {
        if (carrito.isEmpty()) return;
        int r = JOptionPane.showConfirmDialog(this,
            "¿Cancelar la venta y limpiar el carrito?", "Cancelar venta",
            JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) limpiarCarrito();
    }

    private void limpiarCarrito() {
        carrito.clear();
        actualizarTablaCarrito();
        actualizarResumen();
    }

    private void confirmarVenta() {
        if (carrito.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El carrito está vacío.", "Aviso",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Total visible
        BigDecimal total = carrito.stream()
            .map(DetalleVenta::getSubtotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        int confirm = JOptionPane.showConfirmDialog(this,
            String.format("<html><b>¿Confirmar la venta?</b><br><br>" +
                "Total: <b>$%.2f</b><br>Forma de pago: %s<br><br>" +
                "Esta acción descontará el inventario.</html>",
                total, cmbFormaPago.getSelectedItem()),
            "Confirmar Venta", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (confirm != JOptionPane.YES_OPTION) return;

        btnConfirmar.setEnabled(false);
        btnConfirmar.setText("Procesando...");

        SwingWorker<Void, Void> worker = new SwingWorker<>() {
            @Override protected Void doInBackground() throws Exception {
                Venta v = new Venta();
                v.setFormaPago((String) cmbFormaPago.getSelectedItem());
                v.setDetalles(new ArrayList<>(carrito));
                ventaServicio.registrar(v);
                return null;
            }
            @Override protected void done() {
                btnConfirmar.setEnabled(true);
                btnConfirmar.setText("✔  Confirmar Venta");
                try {
                    get();
                    JOptionPane.showMessageDialog(PantallaVentas.this,
                        "✅  Venta registrada exitosamente.\nInventario actualizado.",
                        "Venta Completada", JOptionPane.INFORMATION_MESSAGE);
                    limpiarCarrito();
                } catch (Exception ex) {
                    Throwable c = ex.getCause() != null ? ex.getCause() : ex;
                    JOptionPane.showMessageDialog(PantallaVentas.this,
                        "Error al registrar la venta:\n" + c.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        worker.execute();
    }

    private void actualizarTablaCarrito() {
        modeloCarrito.setRowCount(0);
        for (DetalleVenta dv : carrito) {
            modeloCarrito.addRow(new Object[]{
                dv.getNombreProducto(),
                dv.getTalla(),
                String.format("$%.2f", dv.getPrecioUnitario()),
                dv.getCantidad(),
                String.format("$%.2f", dv.getSubtotal())
            });
        }
    }

    private void actualizarResumen() {
        BigDecimal total = carrito.stream()
            .map(DetalleVenta::getSubtotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        lblSubtotal.setText(String.format("$%.2f", total));
        lblTotal.setText(String.format("$%.2f", total));
    }

    // ── Renderer de la lista de búsqueda ──────────────────────────────────────

    private static class ProductoListRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object val,
                int idx, boolean sel, boolean focus) {
            super.getListCellRendererComponent(list, val, idx, sel, focus);
            if (val instanceof Producto p) {
                setText(String.format("%-30s  Talla %-4s  $%-8.2f  Stock: %d",
                    p.getNombreProducto(), p.getTalla(), p.getPrecio(), p.getStock()));
                setFont(new Font("Monospaced", Font.PLAIN, 11));
            }
            if (sel) {
                setBackground(Estilos.AZUL_SELECCION);
                setForeground(Color.BLACK);
            }
            return this;
        }
    }
}
