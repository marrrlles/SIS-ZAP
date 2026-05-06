package siszap;

import siszap.config.Conexion;
import siszap.presentacion.login.PantallaLogin;

import javax.swing.*;

/**
 * Punto de entrada — SIS-ZAP.
 * Zapatería Revolución — Sistema de Punto de Venta.
 *
 * Requisitos previos:
 *   1. MySQL corriendo en localhost:3306
 *   2. Base de datos creada con: database/siszap_schema.sql
 *   3. mysql-connector-j en el classpath (ver README.md)
 *
 * Credenciales por defecto:
 *   Administrador → usuario: admin     / contraseña: Admin123
 *   Vendedor      → usuario: vendedor  / contraseña: Vende123
 */
public class Main {

    public static void main(String[] args) {
        // ── Look & Feel nativo ────────────────────────────────────────────────
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Fallback a metal si no está disponible
        }

        // ── Verificar conexión a BD ────────────────────────────────────────────
        if (!Conexion.isAvailable()) {
            JOptionPane.showMessageDialog(null,
                "<html><b>No se pudo conectar a la base de datos MySQL.</b><br><br>" +
                "Verifica que:<br>" +
                "  • MySQL esté corriendo en localhost:3306<br>" +
                "  • La base de datos 'siszap' exista<br>" +
                "  • Las credenciales en Conexion.java sean correctas<br>" +
                "  • El conector JDBC esté en el classpath</html>",
                "Error de conexión — SIS-ZAP",
                JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        // ── Iniciar en hilo de la UI (Event Dispatch Thread) ─────────────────
        SwingUtilities.invokeLater(() -> {
            PantallaLogin login = new PantallaLogin();
            login.setVisible(true);
        });
    }
}
