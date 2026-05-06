package siszap.util;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;

/**
 * Sistema de diseño SIS-ZAP — paleta de colores, tipografía y estilos.
 * Basado en el documento Diseño UI/UX: paleta derivada del logotipo.
 */
public final class Estilos {

    // ── Paleta de colores ────────────────────────────────────────────────────
    public static final Color AZUL_PRIMARIO   = new Color(0x1A, 0x4F, 0xA0);   // #1A4FA0
    public static final Color AZUL_OSCURO     = new Color(0x0F, 0x30, 0x70);   // #0F3070
    public static final Color NARANJA_ROJO    = new Color(0xE8, 0x48, 0x10);   // #E84810
    public static final Color NARANJA_CLARO   = new Color(0xF5, 0xA6, 0x23);   // #F5A623
    public static final Color BLANCO          = Color.WHITE;
    public static final Color GRIS_CLARO      = new Color(0xF5, 0xF5, 0xF5);   // #F5F5F5
    public static final Color GRIS_BORDE      = new Color(0xCC, 0xCC, 0xCC);   // #CCCCCC
    public static final Color AZUL_SELECCION  = new Color(0xD0, 0xE4, 0xF7);   // #D0E4F7
    public static final Color ROJO_ERROR      = new Color(0xCC, 0x00, 0x00);
    public static final Color VERDE_STOCK     = new Color(0x2E, 0x7D, 0x32);
    public static final Color AMARILLO_STOCK  = new Color(0xF9, 0xA8, 0x25);

    // ── Tipografía ───────────────────────────────────────────────────────────
    public static final Font FONT_TITULO    = new Font("Segoe UI", Font.BOLD,  16);
    public static final Font FONT_SECCION   = new Font("Segoe UI", Font.BOLD,  13);
    public static final Font FONT_TABLA     = new Font("Segoe UI", Font.PLAIN, 11);
    public static final Font FONT_ETIQUETA  = new Font("Segoe UI", Font.PLAIN, 11);
    public static final Font FONT_BOTON     = new Font("Segoe UI", Font.BOLD,  11);
    public static final Font FONT_TOTAL     = new Font("Segoe UI", Font.BOLD,  18);

    // ── Bordes ───────────────────────────────────────────────────────────────
    public static final Border BORDE_CAMPO  = new LineBorder(GRIS_BORDE, 1);
    public static final Border BORDE_FOCUS  = new LineBorder(AZUL_PRIMARIO, 1);

    private Estilos() {}

    // ── Fábrica de botones ───────────────────────────────────────────────────

    /** Botón primario: fondo azul, texto blanco. */
    public static JButton btnPrimario(String texto) {
        JButton b = new JButton(texto);
        b.setBackground(AZUL_PRIMARIO);
        b.setForeground(BLANCO);
        b.setFont(FONT_BOTON);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    /** Botón de acción: fondo naranja/rojo (Vender, Eliminar). */
    public static JButton btnAccion(String texto) {
        JButton b = btnPrimario(texto);
        b.setBackground(NARANJA_ROJO);
        return b;
    }

    /** Botón secundario: borde azul, texto azul, fondo blanco. */
    public static JButton btnSecundario(String texto) {
        JButton b = new JButton(texto);
        b.setBackground(BLANCO);
        b.setForeground(AZUL_PRIMARIO);
        b.setFont(FONT_BOTON);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(AZUL_PRIMARIO, 1, true),
            BorderFactory.createEmptyBorder(7, 17, 7, 17)));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    /** Configura un JTextField con el estilo del sistema. */
    public static void estilizarCampo(JTextField campo) {
        campo.setFont(FONT_ETIQUETA);
        campo.setBorder(BorderFactory.createCompoundBorder(
            BORDE_CAMPO, BorderFactory.createEmptyBorder(5, 6, 5, 6)));
    }

    /** Configura encabezado de JTable con el estilo del sistema. */
    public static void estilizarTabla(javax.swing.JTable tabla) {
        tabla.setFont(FONT_TABLA);
        tabla.setRowHeight(26);
        tabla.setGridColor(GRIS_BORDE);
        tabla.setSelectionBackground(AZUL_SELECCION);
        tabla.setSelectionForeground(Color.BLACK);
        tabla.getTableHeader().setBackground(AZUL_PRIMARIO);
        tabla.getTableHeader().setForeground(BLANCO);
        tabla.getTableHeader().setFont(FONT_BOTON);
        tabla.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        // Filas alternas
        tabla.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    javax.swing.JTable t, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(t, value, isSelected, hasFocus, row, column);
                if (!isSelected) c.setBackground(row % 2 == 0 ? BLANCO : GRIS_CLARO);
                return c;
            }
        });
    }

    /** Crea un JLabel de etiqueta estándar. */
    public static JLabel label(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(FONT_ETIQUETA);
        return l;
    }

    /** Crea un JLabel de título de sección. */
    public static JLabel labelSeccion(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(FONT_SECCION);
        l.setForeground(AZUL_PRIMARIO);
        return l;
    }
}
