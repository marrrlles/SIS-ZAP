package siszap.presentacion.usuarios;

import siszap.modelo.Empleado;
import siszap.negocio.UsuarioServicio;
import siszap.util.Estilos;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Formulario modal para crear un nuevo usuario (empleado + credenciales + rol).
 */
public class FormularioUsuario extends JDialog {

    private final UsuarioServicio servicio;
    private boolean guardado = false;

    // Campos empleado
    private JTextField     txtNombre;
    private JTextField     txtApellidos;
    private JTextField     txtTelefono;
    private JTextField     txtCorreo;
    private JTextField     txtPuesto;

    // Campos usuario
    private JTextField     txtUsername;
    private JComboBox<String> cmbRol;
    private JPasswordField pfPassword;
    private JPasswordField pfConfirm;
    private JLabel         lblError;

    public FormularioUsuario(Window parent, UsuarioServicio servicio) {
        super(parent, "Nuevo Usuario", ModalityType.APPLICATION_MODAL);
        this.servicio = servicio;
        initComponents();
    }

    private void initComponents() {
        setSize(480, 620);
        setLocationRelativeTo(getParent());
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Color.WHITE);
        setContentPane(root);

        // Header
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBackground(Estilos.AZUL_PRIMARIO);
        header.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        JLabel lTitulo = new JLabel("Crear Nuevo Usuario");
        lTitulo.setFont(Estilos.FONT_SECCION);
        lTitulo.setForeground(Color.WHITE);
        header.add(lTitulo);
        root.add(header, BorderLayout.NORTH);

        // Formulario
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(16, 24, 8, 24));
        root.add(new JScrollPane(form), BorderLayout.CENTER);

        GridBagConstraints lc = new GridBagConstraints();
        lc.anchor  = GridBagConstraints.WEST;
        lc.insets  = new Insets(5, 0, 1, 8);

        GridBagConstraints fc = new GridBagConstraints();
        fc.fill    = GridBagConstraints.HORIZONTAL;
        fc.weightx = 1.0;
        fc.gridwidth = GridBagConstraints.REMAINDER;
        fc.insets  = new Insets(5, 0, 1, 0);

        // Sección Empleado
        fc.gridy = 0; lc.gridy = 0;
        JLabel secEmp = Estilos.labelSeccion("Datos del Empleado");
        secEmp.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Estilos.GRIS_BORDE));
        form.add(secEmp, fc);

        txtNombre    = campo(form, "Nombre *",     lc, fc, 1);
        txtApellidos = campo(form, "Apellidos *",  lc, fc, 2);
        txtTelefono  = campo(form, "Teléfono",     lc, fc, 3);
        txtCorreo    = campo(form, "Correo",        lc, fc, 4);
        txtPuesto    = campo(form, "Puesto",        lc, fc, 5);

        // Sección Usuario
        fc.gridy = 6;
        JLabel secUser = Estilos.labelSeccion("Credenciales de Acceso");
        secUser.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 1, 0, Estilos.GRIS_BORDE),
            BorderFactory.createEmptyBorder(6, 0, 4, 0)));
        form.add(secUser, fc);

        txtUsername = campo(form, "Username *",    lc, fc, 7);

        // Rol
        lc.gridy = 8; form.add(Estilos.label("Rol *"), lc);
        fc.gridy = 8;
        cmbRol = new JComboBox<>(new String[]{"Vendedor", "Administrador"});
        cmbRol.setFont(Estilos.FONT_ETIQUETA);
        form.add(cmbRol, fc);

        // Contraseña
        lc.gridy = 9; form.add(Estilos.label("Contraseña *"), lc);
        fc.gridy = 9;
        pfPassword = new JPasswordField();
        Estilos.estilizarCampo(pfPassword);
        form.add(pfPassword, fc);

        lc.gridy = 10; form.add(Estilos.label("Confirmar contraseña *"), lc);
        fc.gridy = 10;
        pfConfirm = new JPasswordField();
        Estilos.estilizarCampo(pfConfirm);
        form.add(pfConfirm, fc);

        // Info política
        fc.gridy = 11;
        JLabel lblInfo = new JLabel("ⓘ  Mínimo 8 caracteres, al menos 1 número.");
        lblInfo.setFont(new Font("Segoe UI", Font.ITALIC, 10));
        lblInfo.setForeground(Color.GRAY);
        form.add(lblInfo, fc);

        // Error
        fc.gridy = 12;
        lblError = new JLabel(" ");
        lblError.setFont(Estilos.FONT_ETIQUETA);
        lblError.setForeground(Estilos.ROJO_ERROR);
        form.add(lblError, fc);

        // Botones
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 10));
        botones.setBackground(Estilos.GRIS_CLARO);
        botones.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Estilos.GRIS_BORDE));
        JButton btnCancelar = Estilos.btnSecundario("Cancelar");
        JButton btnGuardar  = Estilos.btnPrimario("Crear Usuario");
        btnCancelar.addActionListener(e -> dispose());
        btnGuardar.addActionListener(e  -> guardar());
        botones.add(btnCancelar);
        botones.add(btnGuardar);
        root.add(botones, BorderLayout.SOUTH);

        getRootPane().setDefaultButton(btnGuardar);
    }

    private JTextField campo(JPanel form, String etiqueta,
                              GridBagConstraints lc, GridBagConstraints fc, int y) {
        lc.gridy = y; form.add(Estilos.label(etiqueta), lc);
        fc.gridy = y;
        JTextField tf = new JTextField();
        Estilos.estilizarCampo(tf);
        form.add(tf, fc);
        return tf;
    }

    private void guardar() {
        lblError.setText(" ");
        String p1 = new String(pfPassword.getPassword());
        String p2 = new String(pfConfirm.getPassword());
        if (!p1.equals(p2)) {
            lblError.setText("Las contraseñas no coinciden.");
            return;
        }
        try {
            Empleado emp = new Empleado();
            emp.setNombre(txtNombre.getText().trim());
            emp.setApellidos(txtApellidos.getText().trim());
            emp.setTelefono(txtTelefono.getText().trim());
            emp.setCorreo(txtCorreo.getText().trim());
            emp.setPuesto(txtPuesto.getText().trim());

            if (emp.getNombre().isEmpty() || emp.getApellidos().isEmpty())
                throw new Exception("Nombre y Apellidos son obligatorios.");

            servicio.crearUsuario(emp, txtUsername.getText().trim(),
                (String) cmbRol.getSelectedItem(), p1);

            guardado = true;
            JOptionPane.showMessageDialog(this,
                "Usuario creado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (Exception ex) {
            lblError.setText("<html>" + ex.getMessage() + "</html>");
        }
    }

    public boolean isGuardado() { return guardado; }
}
