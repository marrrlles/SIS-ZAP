package siszap.presentacion.clientes;

import siszap.util.Estilos;

import javax.swing.*;
import java.awt.*;

/**
 * Formulario modal para alta/edición de clientes.
 * No es JFrame. Es JDialog, igual que el formulario de productos.
 */
public class FormularioCliente extends JDialog {

    private JTextField txtNombre;
    private JTextField txtApellidos;
    private JTextField txtTelefono;
    private JTextField txtCorreo;
    private JTextArea txtDireccion;
    private JLabel lblError;

    private boolean guardado = false;

    public FormularioCliente(Window owner) {
        super(owner, "Cliente", ModalityType.APPLICATION_MODAL);
        initComponents();
        setSize(460, 430);
        setLocationRelativeTo(owner);
        setResizable(false);
    }

    private void initComponents() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Estilos.GRIS_CLARO);
        setContentPane(root);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Estilos.AZUL_PRIMARIO);
        header.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        JLabel titulo = new JLabel("Datos del Cliente");
        titulo.setFont(Estilos.FONT_TITULO);
        titulo.setForeground(Color.WHITE);
        header.add(titulo, BorderLayout.WEST);

        root.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(18, 22, 12, 22));
        root.add(form, BorderLayout.CENTER);

        GridBagConstraints lc = new GridBagConstraints();
        lc.gridx = 0;
        lc.gridy = 0;
        lc.anchor = GridBagConstraints.WEST;
        lc.insets = new Insets(6, 0, 6, 10);

        GridBagConstraints fc = new GridBagConstraints();
        fc.gridx = 1;
        fc.gridy = 0;
        fc.weightx = 1;
        fc.fill = GridBagConstraints.HORIZONTAL;
        fc.insets = new Insets(6, 0, 6, 0);

        form.add(Estilos.label("Nombre:"), lc);
        txtNombre = new JTextField();
        Estilos.estilizarCampo(txtNombre);
        form.add(txtNombre, fc);

        lc.gridy++;
        fc.gridy++;
        form.add(Estilos.label("Apellidos:"), lc);
        txtApellidos = new JTextField();
        Estilos.estilizarCampo(txtApellidos);
        form.add(txtApellidos, fc);

        lc.gridy++;
        fc.gridy++;
        form.add(Estilos.label("Teléfono:"), lc);
        txtTelefono = new JTextField();
        Estilos.estilizarCampo(txtTelefono);
        form.add(txtTelefono, fc);

        lc.gridy++;
        fc.gridy++;
        form.add(Estilos.label("Correo:"), lc);
        txtCorreo = new JTextField();
        Estilos.estilizarCampo(txtCorreo);
        form.add(txtCorreo, fc);

        lc.gridy++;
        fc.gridy++;
        lc.anchor = GridBagConstraints.NORTHWEST;
        form.add(Estilos.label("Dirección:"), lc);

        txtDireccion = new JTextArea(4, 20);
        txtDireccion.setFont(Estilos.FONT_ETIQUETA);
        txtDireccion.setLineWrap(true);
        txtDireccion.setWrapStyleWord(true);
        txtDireccion.setBorder(BorderFactory.createCompoundBorder(
            Estilos.BORDE_CAMPO,
            BorderFactory.createEmptyBorder(5, 6, 5, 6)
        ));

        JScrollPane scrollDireccion = new JScrollPane(txtDireccion);
        scrollDireccion.setBorder(BorderFactory.createLineBorder(Estilos.GRIS_BORDE));
        form.add(scrollDireccion, fc);

        lc.gridy++;
        fc.gridy++;
        lc.anchor = GridBagConstraints.WEST;

        lblError = new JLabel(" ");
        lblError.setFont(Estilos.FONT_ETIQUETA);
        lblError.setForeground(Estilos.ROJO_ERROR);
        form.add(lblError, fc);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 10));
        botones.setBackground(Estilos.GRIS_CLARO);
        botones.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Estilos.GRIS_BORDE));

        JButton btnCancelar = Estilos.btnSecundario("Cancelar");
        JButton btnGuardar = Estilos.btnPrimario("Guardar");

        btnCancelar.addActionListener(e -> dispose());
        btnGuardar.addActionListener(e -> guardar());

        botones.add(btnCancelar);
        botones.add(btnGuardar);

        root.add(botones, BorderLayout.SOUTH);

        getRootPane().setDefaultButton(btnGuardar);
    }

    public void cargarDatos(String nombre, String apellidos, String telefono, String correo, String direccion) {
        txtNombre.setText(nombre);
        txtApellidos.setText(apellidos);
        txtTelefono.setText(telefono);
        txtCorreo.setText(correo);
        txtDireccion.setText(direccion);
    }

    private void guardar() {
        lblError.setText(" ");

        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();

        if (nombre.isEmpty()) {
            lblError.setText("El nombre del cliente es obligatorio.");
            return;
        }

        if (apellidos.isEmpty()) {
            lblError.setText("Los apellidos del cliente son obligatorios.");
            return;
        }

        if (!correo.isEmpty() && !correo.contains("@")) {
            lblError.setText("El correo no tiene un formato válido.");
            return;
        }

        if (!telefono.isEmpty() && telefono.length() < 8) {
            lblError.setText("El teléfono debe tener al menos 8 dígitos.");
            return;
        }

        guardado = true;
        dispose();
    }

    public boolean isGuardado() {
        return guardado;
    }
}
