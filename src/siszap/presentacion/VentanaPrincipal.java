package siszap.presentacion;

import siszap.modelo.Usuario;
import siszap.negocio.UsuarioServicio;
import siszap.presentacion.login.PantallaLogin;
import siszap.presentacion.productos.PantallaProductos;
import siszap.presentacion.usuarios.PantallaUsuarios;
import siszap.presentacion.ventas.PantallaVentas;
import siszap.presentacion.clientes.PantallaClientes;
import siszap.presentacion.reportes.PantallaReportes;
import siszap.presentacion.dashboard.PantallaDashboard;
import siszap.util.Estilos;
import siszap.util.Sesion;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana principal SIS-ZAP. Usa CardLayout para cambiar de panel sin cerrar la
 * ventana. Arquitectura: nav lateral fijo + área de contenido central.
 */
public class VentanaPrincipal extends JFrame {

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contenido = new JPanel(cardLayout);
    private NavLateral navLateral;
    private final UsuarioServicio servicio = new UsuarioServicio();

    public VentanaPrincipal(Usuario usuario) {
        super("SIS-ZAP — Zapatería Revolución | " + usuario.getNombreCompletoConRol());
        Sesion.iniciar(usuario);
        initComponents();

    }

    private void initComponents() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1350, 680);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1200, 580));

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
        contenido.add(crearInicio(), "inicio");
        contenido.add(new PantallaDashboard(), "dashboard");
        contenido.add(new PantallaProductos(), "productos");
        contenido.add(new PantallaVentas(), "ventas");
        contenido.add(new PantallaClientes(), "clientes");
        if (Sesion.esAdministrador()) {
            contenido.add(new PantallaReportes(), "reportes");
            contenido.add(new PantallaUsuarios(), "usuarios");
        }

        // Iniciar en dashboard
        navegarA("inicio");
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

        JLabel lblUser = new JLabel(Sesion.getUsuario().getUsername()
                + "  [" + Sesion.getUsuario().getRol() + "]  ");
        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblUser.setForeground(new Color(200, 220, 255));
        barra.add(lblUser, BorderLayout.EAST);

        return barra;
    }

    /////////////////////
    private JPanel crearInicio() {
        JPanel root = new JPanel(new BorderLayout());

        root.setBackground(Estilos.GRIS_CLARO);

        JPanel contenido = new JPanel(new GridBagLayout());

        contenido.setBackground(Estilos.GRIS_CLARO);

        contenido.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 8, 8, 8);

        JLabel titulo = new JLabel("Bienvenido/a, " + Sesion.getUsuario().getUsername(), SwingConstants.CENTER);

        titulo.setFont(Estilos.FONT_TITULO);
        titulo.setForeground(Estilos.AZUL_PRIMARIO);

        contenido.add(titulo, gbc);

        gbc.gridy++;

        JLabel subtitulo = new JLabel("Selecciona un módulo en el menú lateral para comenzar.", SwingConstants.CENTER);
        subtitulo.setFont(Estilos.FONT_ETIQUETA);
        subtitulo.setForeground(Color.DARK_GRAY);
        contenido.add(subtitulo, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(25, 8, 8, 8);

        JPanel tarjetas = new JPanel(new GridBagLayout());

        tarjetas.setBackground(Estilos.GRIS_CLARO);

        GridBagConstraints tgbc = new GridBagConstraints();
        tgbc.insets = new Insets(10, 12, 10, 12);
        tgbc.fill = GridBagConstraints.BOTH;
        tgbc.weightx = 1;
        tgbc.weighty = 1;

        int col = 0;
        int row = 0;

        tgbc.gridx = col++;
        tgbc.gridy = row;

        tarjetas.add(crearTarjetaInicio("Productos", "Gestionar catálogo", "productos"), tgbc);
        tgbc.gridx = col++;

        tarjetas.add(crearTarjetaInicio("Ventas", "Registrar venta", "ventas"), tgbc);
        tgbc.gridx = col++;

        tarjetas.add(crearTarjetaInicio("Clientes", "Gestionar clientes", "clientes"), tgbc);
        tgbc.gridx = col++;

        tarjetas.add(crearTarjetaInicio("Dashboard", "Ver gráficas", "dashboard"), tgbc);

        if (Sesion.esAdministrador()) {
            col = 1;
            row++;

            tgbc.gridx = col++;
            tgbc.gridy = row;
            tarjetas.add(crearTarjetaInicio("Reportes", "Gestionar reportes", "reportes"), tgbc);

            tgbc.gridx = col;
            tarjetas.add(crearTarjetaInicio("Usuarios", "Gestionar accesos", "usuarios"), tgbc);
        }

        contenido.add(tarjetas, gbc);

        JScrollPane scroll = new JScrollPane(contenido);

        scroll.setBorder(
                null);
        scroll.getVerticalScrollBar()
                .setUnitIncrement(16);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        root.add(scroll, BorderLayout.CENTER);

        return root;
    }

    private JPanel crearTarjetaInicio(String titulo, String descripcion, String destino) {
        JPanel card = new JPanel(new BorderLayout(8, 8));
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(225, 140));
        card.setMinimumSize(new Dimension(225, 140));
        card.setMaximumSize(new Dimension(225, 140));

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Estilos.GRIS_BORDE),
                BorderFactory.createEmptyBorder(18, 20, 18, 20)
        ));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(Estilos.FONT_SECCION);
        lblTitulo.setForeground(Estilos.AZUL_PRIMARIO);

        JLabel lblDescripcion = new JLabel(descripcion);
        lblDescripcion.setFont(Estilos.FONT_ETIQUETA);
        lblDescripcion.setForeground(Color.DARK_GRAY);

        JButton btnAbrir = new JButton("Abrir");
        btnAbrir.setFont(Estilos.FONT_BOTON);
        btnAbrir.setFocusPainted(false);
        btnAbrir.setPreferredSize(new Dimension(120, 32));
        btnAbrir.addActionListener(e -> navegarA(destino));

        JPanel textos = new JPanel(new GridLayout(2, 1, 0, 4));
        textos.setBackground(Color.WHITE);
        textos.add(lblTitulo);
        textos.add(lblDescripcion);

        card.add(textos, BorderLayout.CENTER);
        card.add(btnAbrir, BorderLayout.SOUTH);

        return card;
    }

    /////////////////////
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    /*
    
    
    private JPanel crearInicio() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Estilos.GRIS_CLARO);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.insets = new Insets(10, 20, 10, 20);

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
        tarjetas.add(crearTarjeta("🛒 Ventas", "Registrar venta", "ventas"));
        tarjetas.add(crearTarjeta("👤 Clientes", "Gestionar clientes", "clientes"));
        tarjetas.add(crearTarjeta("📊 Dashboard", "Ver Gráficas", "dashboard"));
        if (Sesion.esAdministrador()) {
            tarjetas.add(crearTarjeta("📊 Reportes", "Gestionar reportes", "reportes"));
            tarjetas.add(crearTarjeta("👥 Usuarios", "Gestionar accesos", "usuarios"));
        }
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        p.add(tarjetas, gbc);
        return p;
    }

    */
    
    
    
    private JPanel crearTarjeta(String titulo, String desc, String clave) {
        JPanel t = new JPanel(new GridLayout(3, 1, 0, 4));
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

        t.add(lTitulo);
        t.add(lDesc);
        t.add(btn);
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
