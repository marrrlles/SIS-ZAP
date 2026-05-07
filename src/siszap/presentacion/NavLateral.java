package siszap.presentacion;

import siszap.util.Estilos;
import siszap.util.Sesion;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Panel de navegación lateral — SIS-ZAP.
 * Fondo #1A4FA0, íconos+texto blancos, ítem activo con borde naranja.
 * Ancho fijo: 200px.
 */
public class NavLateral extends JPanel {

    private final List<ItemNav> items    = new ArrayList<>();
    private       ItemNav        activo  = null;
    private final Consumer<String> onSelect;

    public NavLateral(Consumer<String> onSelect) {
        this.onSelect = onSelect;
        setPreferredSize(new Dimension(200, 0));
        setBackground(Estilos.AZUL_PRIMARIO);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        construirMenu();
    }

    private void construirMenu() {
        // Logo / nombre sistema
        JLabel logo = new JLabel("  SIS-ZAP", SwingConstants.LEFT);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        logo.setForeground(Color.WHITE);
        logo.setPreferredSize(new Dimension(200, 60));
        logo.setMaximumSize(new Dimension(200, 60));
        logo.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Estilos.AZUL_OSCURO));
        add(logo);

        // ── Ítems de menú ─────────────────────────────────────────────────────
        agregarItem("🏠  Inicio",   "inicio",   true);
        agregarItem("  Dashboard", "dashboard",     true);
        agregarItem("👟  Productos",   "productos",   true);
        agregarItem("🛒  Ventas",      "ventas",      true);
        agregarItem("👤  Clientes",    "clientes",    true);

        // Solo Administrador
        if (Sesion.esAdministrador()) {
            agregarItem("📊  Reportes", "reportes", true);
            agregarItem("👥  Usuarios",  "usuarios",  true);
        }

        // Espaciador
        add(Box.createVerticalGlue());

        // Cerrar sesión
        agregarItem("🚪  Cerrar sesión", "logout", true);

        // Usuario actual
        JLabel lblUser = new JLabel("  " + Sesion.getUsuario().getUsername(), SwingConstants.LEFT);
        lblUser.setFont(new Font("Segoe UI", Font.ITALIC, 10));
        lblUser.setForeground(new Color(180, 200, 240));
        lblUser.setPreferredSize(new Dimension(200, 30));
        lblUser.setMaximumSize(new Dimension(200, 30));
        lblUser.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Estilos.AZUL_OSCURO));
        add(lblUser);
    }

    private void agregarItem(String texto, String clave, boolean visible) {
        if (!visible) return;
        ItemNav item = new ItemNav(texto, clave);
        items.add(item);
        add(item);
    }

    public void setActivo(String clave) {
        if (activo != null) activo.setActivo(false);
        items.stream().filter(i -> i.clave.equals(clave)).findFirst().ifPresent(i -> {
            i.setActivo(true);
            activo = i;
        });
    }

    // ── Ítem de menú ─────────────────────────────────────────────────────────

    private class ItemNav extends JPanel {
        private final String clave;
        private boolean      estaActivo = false;

        ItemNav(String texto, String clave) {
            this.clave = clave;
            setLayout(new BorderLayout());
            setBackground(Estilos.AZUL_PRIMARIO);
            setPreferredSize(new Dimension(200, 48));
            setMaximumSize(new Dimension(200, 48));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

            JLabel lbl = new JLabel(texto);
            lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            lbl.setForeground(Color.WHITE);
            lbl.setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 0));
            add(lbl, BorderLayout.CENTER);

            addMouseListener(new MouseAdapter() {
                @Override public void mouseClicked(MouseEvent e) { onSelect.accept(clave); }
                @Override public void mouseEntered(MouseEvent e) { if (!estaActivo) setBackground(Estilos.AZUL_OSCURO); repaint(); }
                @Override public void mouseExited(MouseEvent e)  { if (!estaActivo) setBackground(Estilos.AZUL_PRIMARIO); repaint(); }
            });
        }

        void setActivo(boolean activo) {
            this.estaActivo = activo;
            setBackground(activo ? Estilos.AZUL_OSCURO : Estilos.AZUL_PRIMARIO);
            if (activo) {
                setBorder(BorderFactory.createMatteBorder(0, 4, 0, 0, Estilos.NARANJA_ROJO));
            } else {
                setBorder(null);
            }
            repaint();
        }
    }
}
