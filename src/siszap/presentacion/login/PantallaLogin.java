package siszap.presentacion.login;

import siszap.negocio.UsuarioServicio;
import siszap.modelo.Usuario;
import siszap.util.Estilos;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Pantalla de Login — SIS-ZAP.
 * Diseño según especificación UI/UX: centro, logo, campos, máx 5 intentos.
 */
public class PantallaLogin extends JFrame {

    private final UsuarioServicio servicio = new UsuarioServicio();

    private JTextField     txtUsuario;
    private JPasswordField txtPassword;
    private JButton        btnIngresar;
    private JLabel         lblError;
    private int            intentosUI = 0;     // contador local UI (ya controlado en BD)

    public PantallaLogin() {
        super("SIS-ZAP — Zapatería Revolución");
        initComponents();
    }

    private void initComponents() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(440, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal
        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(Estilos.GRIS_CLARO);
        setContentPane(root);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill      = GridBagConstraints.HORIZONTAL;
        gbc.insets    = new Insets(6, 40, 6, 40);

        // ── Logo / título ────────────────────────────────────────────────────
        JLabel lblLogo = new JLabel("SIS-ZAP", SwingConstants.CENTER);
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 36));
        lblLogo.setForeground(Estilos.AZUL_PRIMARIO);
        root.add(lblLogo, gbc);

        JLabel lblSub = new JLabel("Zapatería Revolución", SwingConstants.CENTER);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSub.setForeground(Color.GRAY);
        gbc.insets = new Insets(0, 40, 20, 40);
        root.add(lblSub, gbc);

        // Separador
        gbc.insets = new Insets(0, 40, 12, 40);
        JSeparator sep = new JSeparator();
        sep.setForeground(Estilos.GRIS_BORDE);
        root.add(sep, gbc);

        // ── Campo Usuario ─────────────────────────────────────────────────────
        gbc.insets = new Insets(4, 40, 2, 40);
        root.add(Estilos.label("Usuario"), gbc);

        txtUsuario = new JTextField(20);
        txtUsuario.setPreferredSize(new Dimension(300, 36));
        Estilos.estilizarCampo(txtUsuario);
        gbc.insets = new Insets(0, 40, 10, 40);
        root.add(txtUsuario, gbc);

        // ── Campo Contraseña ──────────────────────────────────────────────────
        gbc.insets = new Insets(4, 40, 2, 40);
        root.add(Estilos.label("Contraseña"), gbc);

        txtPassword = new JPasswordField(20);
        txtPassword.setPreferredSize(new Dimension(300, 36));
        Estilos.estilizarCampo(txtPassword);
        gbc.insets = new Insets(0, 40, 16, 40);
        root.add(txtPassword, gbc);

        // ── Botón Ingresar ────────────────────────────────────────────────────
        btnIngresar = Estilos.btnPrimario("Ingresar");
        btnIngresar.setPreferredSize(new Dimension(300, 40));
        gbc.insets = new Insets(0, 40, 10, 40);
        root.add(btnIngresar, gbc);

        // ── Label error ───────────────────────────────────────────────────────
        lblError = new JLabel(" ", SwingConstants.CENTER);
        lblError.setFont(Estilos.FONT_ETIQUETA);
        lblError.setForeground(Estilos.ROJO_ERROR);
        gbc.insets = new Insets(0, 40, 6, 40);
        root.add(lblError, gbc);

        // ── Eventos ──────────────────────────────────────────────────────────
        btnIngresar.addActionListener(e -> intentarLogin());
        txtPassword.addActionListener(e -> intentarLogin());
        txtUsuario.addActionListener(e -> txtPassword.requestFocus());
    }

    private void intentarLogin() {
        lblError.setText(" ");
        String user = txtUsuario.getText().trim();
        String pass = new String(txtPassword.getPassword());

        btnIngresar.setEnabled(false);
        btnIngresar.setText("Verificando...");

        SwingWorker<Usuario, Void> worker = new SwingWorker<>() {
            @Override protected Usuario doInBackground() throws Exception {
                return servicio.login(user, pass);
            }
            @Override protected void done() {
                btnIngresar.setEnabled(true);
                btnIngresar.setText("Ingresar");
                try {
                    Usuario u = get();
                    abrirSistema(u);
                } catch (Exception ex) {
                    Throwable causa = ex.getCause() != null ? ex.getCause() : ex;
                    lblError.setText("<html><center>" + causa.getMessage() + "</center></html>");
                    txtPassword.setText("");
                    txtPassword.requestFocus();
                    intentosUI++;
                }
            }
        };
        worker.execute();
    }

    private void abrirSistema(Usuario u) {
        siszap.presentacion.VentanaPrincipal vp = new siszap.presentacion.VentanaPrincipal(u);
        vp.setVisible(true);
        dispose();
    }
}
