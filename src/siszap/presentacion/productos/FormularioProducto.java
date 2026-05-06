package siszap.presentacion.productos;

import siszap.modelo.Categoria;
import siszap.modelo.Producto;
import siszap.negocio.ProductoServicio;
import siszap.util.Estilos;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

/**
 * Formulario modal para alta/edición de productos.
 * Diseño UI/UX: JDialog con modal=true, campos validados.
 */
public class FormularioProducto extends JDialog {

    private final ProductoServicio servicio;
    private final Producto         productoEditar;  // null = nuevo
    private boolean                guardado = false;

    // Campos del formulario
    private JTextField   txtNombre;
    private JComboBox<Categoria> cmbCategoria;
    private JComboBox<String>    cmbTalla;
    private JTextField   txtPrecio;
    private JTextField   txtStock;
    private JTextField   txtStockMinimo;
    private JTextField   txtModelo;
    private JTextArea    txtDescripcion;
    private JLabel       lblError;

    private static final String[] TALLAS = {
        "20","21","22","23","24","25","26","27","28","29","30",
        "31","32","33","34","35","36","37","38","39","40","Única"
    };

    public FormularioProducto(Window parent, Producto productoEditar, ProductoServicio servicio) {
        super(parent, productoEditar == null ? "Nuevo Producto" : "Editar Producto",
              ModalityType.APPLICATION_MODAL);
        this.servicio       = servicio;
        this.productoEditar = productoEditar;
        initComponents();
        if (productoEditar != null) precargarDatos();
    }

    private void initComponents() {
        setSize(460, 540);
        setLocationRelativeTo(getParent());
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Color.WHITE);
        setContentPane(root);

        // ── Título ─────────────────────────────────────────────────────────
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBackground(Estilos.AZUL_PRIMARIO);
        header.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        JLabel lTitulo = new JLabel(productoEditar == null ? "Nuevo Producto" : "Editar Producto");
        lTitulo.setFont(Estilos.FONT_SECCION);
        lTitulo.setForeground(Color.WHITE);
        header.add(lTitulo);
        root.add(header, BorderLayout.NORTH);

        // ── Formulario ─────────────────────────────────────────────────────
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(16, 24, 8, 24));
        root.add(form, BorderLayout.CENTER);

        GridBagConstraints lc = new GridBagConstraints();
        lc.anchor = GridBagConstraints.WEST;
        lc.insets = new Insets(6, 0, 2, 8);

        GridBagConstraints fc = new GridBagConstraints();
        fc.fill    = GridBagConstraints.HORIZONTAL;
        fc.weightx = 1.0;
        fc.gridwidth = GridBagConstraints.REMAINDER;
        fc.insets  = new Insets(6, 0, 2, 0);

        // Nombre *
        lc.gridy = 0; form.add(Estilos.label("Nombre *"), lc);
        fc.gridy = 0;
        txtNombre = new JTextField();
        Estilos.estilizarCampo(txtNombre);
        form.add(txtNombre, fc);

        // Categoría *
        lc.gridy = 1; form.add(Estilos.label("Categoría *"), lc);
        fc.gridy = 1;
        cmbCategoria = new JComboBox<>();
        cmbCategoria.setFont(Estilos.FONT_ETIQUETA);
        cargarCategorias();
        form.add(cmbCategoria, fc);

        // Talla *
        lc.gridy = 2; form.add(Estilos.label("Talla *"), lc);
        fc.gridy = 2;
        cmbTalla = new JComboBox<>(TALLAS);
        cmbTalla.setFont(Estilos.FONT_ETIQUETA);
        form.add(cmbTalla, fc);

        // Modelo
        lc.gridy = 3; form.add(Estilos.label("Modelo"), lc);
        fc.gridy = 3;
        txtModelo = new JTextField();
        Estilos.estilizarCampo(txtModelo);
        form.add(txtModelo, fc);

        // Precio *
        lc.gridy = 4; form.add(Estilos.label("Precio unitario *"), lc);
        fc.gridy = 4;
        txtPrecio = new JTextField();
        Estilos.estilizarCampo(txtPrecio);
        form.add(txtPrecio, fc);

        // Stock
        lc.gridy = 5; form.add(Estilos.label("Stock inicial"), lc);
        fc.gridy = 5;
        txtStock = new JTextField("0");
        Estilos.estilizarCampo(txtStock);
        form.add(txtStock, fc);

        // Stock mínimo
        lc.gridy = 6; form.add(Estilos.label("Stock mínimo"), lc);
        fc.gridy = 6;
        txtStockMinimo = new JTextField("3");
        Estilos.estilizarCampo(txtStockMinimo);
        form.add(txtStockMinimo, fc);

        // Error
        lc.gridy = 7; fc.gridy = 7;
        lblError = new JLabel(" ");
        lblError.setFont(Estilos.FONT_ETIQUETA);
        lblError.setForeground(Estilos.ROJO_ERROR);
        fc.insets = new Insets(4, 0, 0, 0);
        form.add(lblError, fc);

        // ── Botones ────────────────────────────────────────────────────────
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 10));
        botones.setBackground(Estilos.GRIS_CLARO);
        botones.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Estilos.GRIS_BORDE));

        JButton btnCancelar = Estilos.btnSecundario("Cancelar");
        JButton btnGuardar  = Estilos.btnPrimario(productoEditar == null ? "Guardar" : "Actualizar");

        btnCancelar.addActionListener(e -> dispose());
        btnGuardar.addActionListener(e  -> guardar());

        botones.add(btnCancelar);
        botones.add(btnGuardar);
        root.add(botones, BorderLayout.SOUTH);

        // Enter = guardar
        getRootPane().setDefaultButton(btnGuardar);
    }

    private void cargarCategorias() {
        try {
            List<Categoria> cats = servicio.listarCategorias();
            cmbCategoria.removeAllItems();
            for (Categoria c : cats) cmbCategoria.addItem(c);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "No se pudieron cargar las categorías: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void precargarDatos() {
        txtNombre.setText(productoEditar.getNombreProducto());
        txtModelo.setText(productoEditar.getModelo() != null ? productoEditar.getModelo() : "");
        txtPrecio.setText(productoEditar.getPrecio().toPlainString());
        txtStock.setText(String.valueOf(productoEditar.getStock()));
        txtStockMinimo.setText(String.valueOf(productoEditar.getStockMinimo()));

        // Seleccionar talla
        for (int i = 0; i < cmbTalla.getItemCount(); i++) {
            if (cmbTalla.getItemAt(i).equals(productoEditar.getTalla())) {
                cmbTalla.setSelectedIndex(i); break;
            }
        }
        // Seleccionar categoría
        for (int i = 0; i < cmbCategoria.getItemCount(); i++) {
            Categoria c = cmbCategoria.getItemAt(i);
            if (c.getIdCategoria() == productoEditar.getIdCategoria()) {
                cmbCategoria.setSelectedIndex(i); break;
            }
        }
    }

    private void guardar() {
        lblError.setText(" ");
        try {
            Producto p = productoEditar != null ? productoEditar : new Producto();
            p.setNombreProducto(txtNombre.getText().trim());

            Categoria cat = (Categoria) cmbCategoria.getSelectedItem();
            if (cat == null) throw new Exception("Selecciona una categoría.");
            p.setIdCategoria(cat.getIdCategoria());
            p.setNombreCategoria(cat.getNombreCategoria());

            p.setTalla((String) cmbTalla.getSelectedItem());
            p.setModelo(txtModelo.getText().trim());

            String precioStr = txtPrecio.getText().trim().replace(",", ".");
            if (precioStr.isEmpty()) throw new Exception("El precio es obligatorio.");
            p.setPrecio(new BigDecimal(precioStr));

            String stockStr = txtStock.getText().trim();
            p.setStock(stockStr.isEmpty() ? 0 : Integer.parseInt(stockStr));

            String smStr = txtStockMinimo.getText().trim();
            p.setStockMinimo(smStr.isEmpty() ? 3 : Integer.parseInt(smStr));

            if (productoEditar == null) servicio.guardar(p);
            else                        servicio.actualizar(p);

            guardado = true;
            JOptionPane.showMessageDialog(this,
                "Producto guardado correctamente.", "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
            dispose();

        } catch (NumberFormatException nfe) {
            lblError.setText("Precio y stock deben ser valores numéricos.");
        } catch (Exception ex) {
            lblError.setText(ex.getMessage());
        }
    }

    public boolean isGuardado() { return guardado; }
}
