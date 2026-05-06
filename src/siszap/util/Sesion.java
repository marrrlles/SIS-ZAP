package siszap.util;

import siszap.modelo.Usuario;
import java.time.LocalDateTime;

/**
 * Gestión de sesión en memoria (diseño de seguridad SIS-ZAP).
 * - Una sola sesión activa por ejecución.
 * - Expiración por inactividad (30 min).
 */
public class Sesion {

    private static final int TIMEOUT_MINUTOS = 30;

    private static Usuario usuarioActivo  = null;
    private static LocalDateTime ultimaActividad = null;

    /** Inicia sesión con el usuario autenticado. */
    public static void iniciar(Usuario u) {
        usuarioActivo    = u;
        ultimaActividad  = LocalDateTime.now();
    }

    /** Cierra la sesión activa. */
    public static void cerrar() {
        usuarioActivo   = null;
        ultimaActividad = null;
    }

    /** Devuelve el usuario activo o null si no hay sesión / expiró. */
    public static Usuario getUsuario() {
        if (usuarioActivo == null) return null;
        if (LocalDateTime.now().isAfter(ultimaActividad.plusMinutes(TIMEOUT_MINUTOS))) {
            cerrar();
            return null;
        }
        renovar();
        return usuarioActivo;
    }

    /** Renueva el temporizador de inactividad. */
    public static void renovar() {
        if (usuarioActivo != null) ultimaActividad = LocalDateTime.now();
    }

    public static boolean isActiva()          { return getUsuario() != null; }
    public static boolean esAdministrador()   { return isActiva() && "Administrador".equals(usuarioActivo.getRol()); }
    public static boolean esVendedor()        { return isActiva() && "Vendedor".equals(usuarioActivo.getRol()); }
}
