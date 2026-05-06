package siszap.presentacion;

import siszap.modelo.Usuario;
import siszap.negocio.UsuarioServicio;
import siszap.presentacion.login.PantallaLogin;
import siszap.presentacion.productos.PantallaProductos;
import siszap.presentacion.usuarios.PantallaUsuarios;
import siszap.presentacion.ventas.PantallaVentas;
import siszap.util.Estilos;
import siszap.util.Sesion;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana principal SIS-ZAP.
 * Usa CardLayout para cambiar de panel sin cerrar la ventana.
 * Arquitectura: nav lateral fijo + área de contenido central.
 */
public class VentanaPrincipal extends JFrame {

    private final CardLayout   cardLayout = new CardLayout();
    private final JPanel       contenido  = new JPanel(cardLayout);
    private       NavLateral   navLateral;
    private final UsuarioServicio servicio = new UsuarioServicio();

    public VentanaPrincipal(Usuario usuario) {
        super("SIS-ZAP — Zapatería Revolución | " + usuario.getNombreCompletoConRol());
        Sesion.iniciar(usuario);
        initComponents();
    }

    private void initComponents() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1100, 680);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(900, 580));

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Estilos.GRIS_CLARO);
        setContentPane(root);

        // ── Barra superior ────────────────────────────────────────────────────
        JPanel barraTop = crearBarraSuperior();
        root.add(barraTop, BorderLayout.NORTH);

        // ── Nav lateral ───────────────────────────────────────────────────────
        navLateral = new NavLateral(this::navegarA);
        root.add(navLateral, BorderLayout.WEST);

        // ── Área de contenido ─────────────────────────────────────────────────
        contenido.setBackground(Estilos.GRIS_CLARO);
        root.add(contenido, BorderLayout.CENTER);

        // Registrar paneles
        contenido.add(crearDashboard(), "dashboard");
        contenido.add(new PantallaProductos(), "productos");
        contenido.add(new PantallaVentas(), "ventas");
        if (Sesion.esAdministrador()) {
            contenido.add(new PantallaUsuarios(), "usuarios");
        }

        // Iniciar en dashboard
        navegarA("dashboard");
    }

    private JPanel crearBarraSuperior() {
        JPanel barra = new JPanel(new BorderLayout());
        barra.setBackground(Estilos.AZUL_PRIMARIO);
        barra.setPreferredSize(new Dimension(0, 46));
        barra.setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 16));

        JLabel titulo = new JLabel("Sistema de Punto de Venta — SIS-ZAP");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        titulo.setForeground(Color.WHITE);
        barra.add(titulo, BorderLayout.WEST);

        JLabel lblUser = new JLabel(Sesion.getUsuario().getUsername() +
            "  [" + Sesion.getUsuario().getRol() + "]  ");
        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblUser.setForeground(new Color(200, 220, 255));
        barra.add(lblUser, BorderLayout.EAST);

        return barra;
    }

    private JPanel crearDashboard() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Estilos.GRIS_CLARO);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.insets    = new Insets(10, 20, 10, 20);

        JLabel titulo = new JLabel("Bienvenido/a, " + Sesion.getUsuario().getUsername());
        titulo.setFont(Estilos.FONT_TITULO);
        titulo.setForeground(Estilos.AZUL_PRIMARIO);
        p.add(titulo, gbc);

        JLabel sub = new JLabel("Selecciona un módulo en el menú lateral para comenzar.");
        sub.setFont(Estilos.FONT_ETIQUETA);
        sub.setForeground(Color.DARK_GRAY);
        p.add(sub, gbc);

        // Tarjetas rápidas
        gbc.fill = GridBagConstraints.NONE;
        gbc.gridwidth = 1;
        JPanel tarjetas = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        tarjetas.setBackground(Estilos.GRIS_CLARO);
        tarjetas.add(crearTarjeta("👟 Productos", "Gestionar catálogo", "productos"));
        tarjetas.add(crearTarjeta("🛒 Ventas",    "Registrar venta",    "ventas"));
        if (Sesion.esAdministrador())
            tarjetas.add(crearTarjeta("👥 Usuarios", "Gestionar accesos",  "usuarios"));

        gbc.gridwidth = GridBagConstraints.REMAINDER;
        p.add(tarjetas, gbc);
        return p;
    }

    private JPanel crearTarjeta(String titulo, String desc, String clave) {
        JPanel t = new JPanel(new GridLayout(3,1,0,4));
        t.setBackground(Color.WHITE);
        t.setPreferredSize(new Dimension(180, 110));
        t.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Estilos.GRIS_BORDE, 1, true),
            BorderFactory.createEmptyBorder(14, 16, 14, 16)));
        t.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel lTitulo = new JLabel(titulo);
        lTitulo.setFont(Estilos.FONT_SECCION);
        lTitulo.setForeground(Estilos.AZUL_PRIMARIO);

        JLabel lDesc = new JLabel(desc);
        lDesc.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        lDesc.setForeground(Color.GRAY);

        JButton btn = Estilos.btnPrimario("Abrir");
        btn.addActionListener(e -> navegarA(clave));

        t.add(lTitulo); t.add(lDesc); t.add(btn);
        return t;
    }

    public void navegarA(String clave) {
        if ("logout".equals(clave)) {
            int r = JOptionPane.showConfirmDialog(this,
                "¿Deseas cerrar sesión?", "Cerrar sesión",
                JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) {
                servicio.logout();
                new PantallaLogin().setVisible(true);
                dispose();
            }
            return;
        }
        Sesion.renovar();
        cardLayout.show(contenido, clave);
        navLateral.setActivo(clave);
    }
}
