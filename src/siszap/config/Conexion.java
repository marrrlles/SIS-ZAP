package siszap.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Capa de datos — gestión de la conexión JDBC a MySQL.
 * Arquitectura en capas SIS-ZAP.
 */
public class Conexion {

    // ── Parámetros de conexión 
    private static final String HOST     = "localhost";
    private static final String PORT     = "3306";
    private static final String DATABASE = "siszap";
    private static final String USER     = "root";
    private static final String PASSWORD = "Saotome.";           // cambiar si aplica

    private static final String URL =
        "jdbc:mysql://" + HOST + ":" + PORT + "/" + DATABASE
        + "?useSSL=false&serverTimezone=America/Mexico_City&allowPublicKeyRetrieval=true";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("[CONEXION] Driver MySQL no encontrado: " + e.getMessage());
        }
    }

    /** Devuelve una conexión activa. El llamador es responsable de cerrarla. */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /** Prueba rápida de conectividad. */
    public static boolean isAvailable() {
        try (Connection c = getConnection()) {
            return c != null && !c.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}
