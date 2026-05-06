package siszap.presentacion.usuarios;

import siszap.modelo.Empleado;
import siszap.modelo.Usuario;
import siszap.negocio.UsuarioServicio;
import siszap.util.Estilos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Pantalla de gestión de Usuarios (roles/permisos) — solo Administrador.
 * Permite crear, editar, cambiar contraseña, desbloquear y eliminar usuarios.
 */
public class PantallaUsuarios extends JPanel {

    private final UsuarioServicio servicio = new UsuarioServicio();
    private JTable         tabla;
    private DefaultTableModel modelo;

    private static final String[] COLUMNAS =
        {"ID", "Username", "Nombre Completo", "Puesto", "Rol", "Activo", "Bloqueado"};

    public PantallaUsuarios() {
        super(new BorderLayout());
        setBackground(Estilos.GRIS_CLARO);
        initComponents();
        cargarDatos();
    }

    private void initComponents() {
        // ── Header ────────────────────────────────────────────────────────────
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, Estilos.GRIS_BORDE),
            BorderFactory.createEmptyBorder(12, 16, 12, 16)));

        JLabel titulo = Estilos.labelSeccion("👥  Gestión de Usuarios");
        titulo.setFont(Estilos.FONT_TITULO);
        header.add(titulo, BorderLayout.WEST);

        JButton btnNuevo = Estilos.btnPrimario("+ Nuevo Usuario");
        btnNuevo.addActionListener(e -> abrirFormularioNuevo());
        JPanel derecho = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        derecho.setBackground(Color.WHITE);
        derecho.add(btnNuevo);
        header.add(derecho, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // ── Tabla ─────────────────────────────────────────────────────────────
        modelo = new DefaultTableModel(COLUMNAS, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        Estilos.estilizarTabla(tabla);
        tabla.getColumnModel().getColumn(0).setMaxWidth(45);
        tabla.getColumnModel().getColumn(5).setMaxWidth(60);
        tabla.getColumnModel().getColumn(6).setMaxWidth(80);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // ── Botones inferiores ────────────────────────────────────────────────
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        bottom.setBackground(Color.WHITE);
        bottom.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Estilos.GRIS_BORDE));

        JButton btnCambiarPass = Estilos.btnSecundario("🔑 Cambiar contraseña");
        JButton btnDesbloquear = Estilos.btnSecundario("🔓 Desbloquear");
        JButton btnEditar      = Estilos.btnPrimario("✏ Editar rol");
        JButton btnEliminar    = Estilos.btnAccion("🗑 Eliminar");
        JButton btnRefrescar   = Estilos.btnSecundario("↻ Actualizar");

        btnCambiarPass.addActionListener(e -> cambiarPassword());
        btnDesbloquear.addActionListener(e -> desbloquear());
        btnEditar.addActionListener(e -> editarRol());
        btnEliminar.addActionListener(e -> eliminar());
        btnRefrescar.addActionListener(e -> cargarDatos());

        bottom.add(btnCambiarPass);
        bottom.add(btnDesbloquear);
        bottom.add(btnEditar);
        bottom.add(btnEliminar);
        bottom.add(btnRefrescar);
        add(bottom, BorderLayout.SOUTH);
    }

    // ── Lógica ───────────────────────────────────────────────────────────────

    private void cargarDatos() {
        try {
            List<Usuario> lista = servicio.listarUsuarios();
            modelo.setRowCount(0);
            for (Usuario u : lista) {
                String nombreCompleto = u.getEmpleado() != null
                    ? u.getEmpleado().getNombreCompleto() : "-";
                String puesto = u.getEmpleado() != null
                    ? u.getEmpleado().getPuesto() : "-";
                modelo.addRow(new Object[]{
                    u.getIdUsuario(),
                    u.getUsername(),
                    nombreCompleto,
                    puesto,
                    u.getRol(),
                    u.isActivo() ? "Sí" : "No",
                    u.esBloqueado() ? "⚠ SÍ" : "No"
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error al cargar usuarios: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void abrirFormularioNuevo() {
        FormularioUsuario dlg = new FormularioUsuario(
            SwingUtilities.getWindowAncestor(this), servicio);
        dlg.setVisible(true);
        if (dlg.isGuardado()) cargarDatos();
    }

    private void editarRol() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) { aviso("Selecciona un usuario."); return; }

        String[] roles = {"Administrador", "Vendedor"};
        String rolActual = (String) modelo.getValueAt(fila, 4);
        String nuevoRol = (String) JOptionPane.showInputDialog(this,
            "Selecciona el nuevo rol:", "Cambiar Rol",
            JOptionPane.QUESTION_MESSAGE, null, roles, rolActual);
        if (nuevoRol == null) return;

        String activoStr = (String) modelo.getValueAt(fila, 5);
        try {
            int id = (int) modelo.getValueAt(fila, 0);
            List<Usuario> lista = servicio.listarUsuarios();
            Usuario u = lista.stream().filter(x -> x.getIdUsuario() == id).findFirst().orElse(null);
            if (u == null) return;
            u.setRol(nuevoRol);
            servicio.actualizarUsuario(u);
            cargarDatos();
            JOptionPane.showMessageDialog(this, "Rol actualizado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cambiarPassword() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) { aviso("Selecciona un usuario."); return; }
        int id = (int) modelo.getValueAt(fila, 0);
        String user = (String) modelo.getValueAt(fila, 1);

        JPasswordField pf1 = new JPasswordField(20);
        JPasswordField pf2 = new JPasswordField(20);
        JPanel panel = new JPanel(new GridLayout(4, 1, 4, 4));
        panel.add(new JLabel("Nueva contraseña para: " + user));
        panel.add(pf1);
        panel.add(new JLabel("Confirmar contraseña:"));
        panel.add(pf2);

        int r = JOptionPane.showConfirmDialog(this, panel,
            "Cambiar Contraseña", JOptionPane.OK_CANCEL_OPTION);
        if (r != JOptionPane.OK_OPTION) return;

        String p1 = new String(pf1.getPassword());
        String p2 = new String(pf2.getPassword());
        if (!p1.equals(p2)) {
            JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            servicio.cambiarPassword(id, p1);
            JOptionPane.showMessageDialog(this, "Contraseña actualizada correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void desbloquear() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) { aviso("Selecciona un usuario."); return; }
        int id = (int) modelo.getValueAt(fila, 0);
        try {
            servicio.desbloquearUsuario(id);
            cargarDatos();
            JOptionPane.showMessageDialog(this, "Usuario desbloqueado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminar() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) { aviso("Selecciona un usuario."); return; }
        String user = (String) modelo.getValueAt(fila, 1);
        int r = JOptionPane.showConfirmDialog(this,
            "¿Eliminar el usuario \"" + user + "\"?\nEsta acción no se puede deshacer.",
            "Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (r != JOptionPane.YES_OPTION) return;
        try {
            int id = (int) modelo.getValueAt(fila, 0);
            servicio.eliminarUsuario(id);
            cargarDatos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "No se puede eliminar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void aviso(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Aviso", JOptionPane.INFORMATION_MESSAGE);
    }
}
