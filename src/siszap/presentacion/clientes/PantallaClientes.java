package siszap.presentacion.clientes;

import siszap.util.Estilos;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Pantalla de Clientes — SIS-ZAP.
 * Módulo 30: Clientes.
 * Diseño integrado al JFrame principal mediante JPanel.
 */
public class PantallaClientes extends JPanel {

    private JTextField txtBuscar;
    private JTable tabla;
    private DefaultTableModel modelo;

    private static final String[] COLUMNAS = {
        "ID", "Nombre", "Apellidos", "Teléfono", "Correo", "Dirección", "Fecha registro"
    };

    public PantallaClientes() {
        super(new BorderLayout(0, 0));
        setBackground(Estilos.GRIS_CLARO);
        initComponents();
        cargarDatosPrueba();
    }

    private void initComponents() {
        JPanel top = new JPanel(new BorderLayout(10, 0));
        top.setBackground(Color.WHITE);
        top.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, Estilos.GRIS_BORDE),
            BorderFactory.createEmptyBorder(12, 16, 12, 16)
        ));
        add(top, BorderLayout.NORTH);

        JLabel titulo = Estilos.labelSeccion("👤  Clientes");
        titulo.setFont(Estilos.FONT_TITULO);
        top.add(titulo, BorderLayout.WEST);

        JPanel topDerecho = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        topDerecho.setBackground(Color.WHITE);

        topDerecho.add(new JLabel("🔍"));

        txtBuscar = new JTextField(20);
        txtBuscar.setPreferredSize(new Dimension(220, 32));
        Estilos.estilizarCampo(txtBuscar);
        txtBuscar.setToolTipText("Buscar por nombre, teléfono o correo...");
        topDerecho.add(txtBuscar);

        JButton btnNuevo = Estilos.btnPrimario("+ Nuevo Cliente");
        btnNuevo.addActionListener(e -> abrirFormulario());
        topDerecho.add(btnNuevo);

        top.add(topDerecho, BorderLayout.EAST);

        txtBuscar.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { filtrar(); }
            public void removeUpdate(DocumentEvent e) { filtrar(); }
            public void changedUpdate(DocumentEvent e) { filtrar(); }
        });

        modelo = new DefaultTableModel(COLUMNAS, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        Estilos.estilizarTabla(tabla);

        tabla.getColumnModel().getColumn(0).setMaxWidth(50);
        tabla.getColumnModel().getColumn(3).setMaxWidth(110);
        tabla.getColumnModel().getColumn(6).setMaxWidth(130);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        add(scroll, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        bottom.setBackground(Color.WHITE);
        bottom.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Estilos.GRIS_BORDE));

        JButton btnEditar = Estilos.btnPrimario("✏ Editar");
        JButton btnEliminar = Estilos.btnAccion("🗑 Eliminar");
        JButton btnHistorial = Estilos.btnSecundario("🧾 Historial de compras");
        JButton btnActualizar = Estilos.btnSecundario("↻ Actualizar");

        btnEditar.addActionListener(e -> editarSeleccionado());
        btnEliminar.addActionListener(e -> eliminarSeleccionado());
        btnHistorial.addActionListener(e -> verHistorial());
        btnActualizar.addActionListener(e -> cargarDatosPrueba());

        bottom.add(btnEditar);
        bottom.add(btnEliminar);
        bottom.add(btnHistorial);
        bottom.add(btnActualizar);

        add(bottom, BorderLayout.SOUTH);
    }

    private void cargarDatosPrueba() {
        modelo.setRowCount(0);

        modelo.addRow(new Object[]{
            1, "María", "López Hernández", "7151234567",
            "maria@email.com", "Col. Centro", "2026-05-01"
        });

        modelo.addRow(new Object[]{
            2, "Carlos", "Ramírez Soto", "7159876543",
            "carlos@email.com", "Col. Revolución", "2026-05-03"
        });

        modelo.addRow(new Object[]{
            3, "Ana", "García Pérez", "7151112233",
            "ana@email.com", "Col. Morelos", "2026-05-06"
        });
    }

    private void filtrar() {
        String texto = txtBuscar.getText().trim().toLowerCase();

        if (texto.isEmpty()) {
            cargarDatosPrueba();
            return;
        }

        modelo.setRowCount(0);

        Object[][] datos = {
            {1, "María", "López Hernández", "7151234567", "maria@email.com", "Col. Centro", "2026-05-01"},
            {2, "Carlos", "Ramírez Soto", "7159876543", "carlos@email.com", "Col. Revolución", "2026-05-03"},
            {3, "Ana", "García Pérez", "7151112233", "ana@email.com", "Col. Morelos", "2026-05-06"}
        };

        for (Object[] fila : datos) {
            String nombre = fila[1].toString().toLowerCase();
            String apellidos = fila[2].toString().toLowerCase();
            String telefono = fila[3].toString().toLowerCase();
            String correo = fila[4].toString().toLowerCase();

            if (nombre.contains(texto)
                    || apellidos.contains(texto)
                    || telefono.contains(texto)
                    || correo.contains(texto)) {
                modelo.addRow(fila);
            }
        }
    }

    private void abrirFormulario() {
        FormularioCliente dialog = new FormularioCliente(
            SwingUtilities.getWindowAncestor(this)
        );
        dialog.setVisible(true);

        if (dialog.isGuardado()) {
            JOptionPane.showMessageDialog(
                this,
                "Cliente guardado correctamente.",
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE
            );
            cargarDatosPrueba();
        }
    }

    private void editarSeleccionado() {
        int fila = tabla.getSelectedRow();

        if (fila < 0) {
            mostrarAviso("Selecciona un cliente para editar.");
            return;
        }

        FormularioCliente dialog = new FormularioCliente(
            SwingUtilities.getWindowAncestor(this)
        );

        dialog.cargarDatos(
            modelo.getValueAt(fila, 1).toString(),
            modelo.getValueAt(fila, 2).toString(),
            modelo.getValueAt(fila, 3).toString(),
            modelo.getValueAt(fila, 4).toString(),
            modelo.getValueAt(fila, 5).toString()
        );

        dialog.setVisible(true);

        if (dialog.isGuardado()) {
            JOptionPane.showMessageDialog(
                this,
                "Cliente actualizado correctamente.",
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE
            );
            cargarDatosPrueba();
        }
    }

    private void eliminarSeleccionado() {
        int fila = tabla.getSelectedRow();

        if (fila < 0) {
            mostrarAviso("Selecciona un cliente para eliminar.");
            return;
        }

        String nombre = modelo.getValueAt(fila, 1).toString();

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "¿Eliminar el cliente \"" + nombre + "\"?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            modelo.removeRow(fila);
            JOptionPane.showMessageDialog(
                this,
                "Cliente eliminado correctamente.",
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void verHistorial() {
        int fila = tabla.getSelectedRow();

        if (fila < 0) {
            mostrarAviso("Selecciona un cliente para ver su historial.");
            return;
        }

        String nombre = modelo.getValueAt(fila, 1).toString()
                + " "
                + modelo.getValueAt(fila, 2).toString();

        JOptionPane.showMessageDialog(
            this,
            "Historial de compras de: " + nombre + "\n\n"
            + "Esta sección se conectará con las ventas registradas.",
            "Historial de compras",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void mostrarAviso(String mensaje) {
        JOptionPane.showMessageDialog(
            this,
            mensaje,
            "Aviso",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}