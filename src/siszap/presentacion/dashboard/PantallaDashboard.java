package siszap.presentacion.dashboard;

import siszap.datos.DashboardDAO;
import siszap.modelo.DatoGrafica;
import siszap.util.Estilos;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;
import java.util.List;

public class PantallaDashboard extends JPanel {

    private final DashboardDAO dao = new DashboardDAO();

    private JLabel lblTotalVentas;
    private JLabel lblUnidadesVendidas;
    private JLabel lblStockBajo;
    private JLabel lblClientes;

    private GraficaBarras graficaProductos;
    private GraficaBarras graficaClientes;

    public PantallaDashboard() {
        super(new BorderLayout(0, 0));
        setBackground(Estilos.GRIS_CLARO);
        initComponents();
        cargarDatos();
    }

    private void initComponents() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, Estilos.GRIS_BORDE),
            BorderFactory.createEmptyBorder(14, 18, 14, 18)
        ));

        JLabel titulo = new JLabel("Dashboard de visualización de datos");
        titulo.setFont(Estilos.FONT_TITULO);
        titulo.setForeground(Estilos.AZUL_PRIMARIO);

        JLabel subtitulo = new JLabel("Análisis general de ventas, productos y clientes.");
        subtitulo.setFont(Estilos.FONT_ETIQUETA);
        subtitulo.setForeground(Color.DARK_GRAY);

        JPanel textos = new JPanel(new GridLayout(2, 1));
        textos.setBackground(Color.WHITE);
        textos.add(titulo);
        textos.add(subtitulo);

        JButton btnActualizar = Estilos.btnPrimario("Actualizar");
        btnActualizar.addActionListener(e -> cargarDatos());

        header.add(textos, BorderLayout.WEST);
        header.add(btnActualizar, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        JPanel contenido = new JPanel(new BorderLayout(0, 14));
        contenido.setBackground(Estilos.GRIS_CLARO);
        contenido.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        add(contenido, BorderLayout.CENTER);

        JPanel tarjetas = new JPanel(new GridLayout(1, 4, 12, 0));
        tarjetas.setBackground(Estilos.GRIS_CLARO);

        lblTotalVentas = new JLabel("$0.00");
        lblUnidadesVendidas = new JLabel("0");
        lblStockBajo = new JLabel("0");
        lblClientes = new JLabel("0");

        tarjetas.add(crearTarjeta("Total vendido", lblTotalVentas, "Importe acumulado"));
        tarjetas.add(crearTarjeta("Unidades vendidas", lblUnidadesVendidas, "Productos vendidos"));
        tarjetas.add(crearTarjeta("Stock bajo", lblStockBajo, "Productos por reabastecer"));
        tarjetas.add(crearTarjeta("Clientes", lblClientes, "Clientes registrados"));

        contenido.add(tarjetas, BorderLayout.NORTH);

        JPanel graficas = new JPanel(new GridLayout(1, 2, 16, 0));
        graficas.setBackground(Estilos.GRIS_CLARO);

        graficaProductos = new GraficaBarras("Productos más vendidos", "Unidades vendidas");
        graficaClientes = new GraficaBarras("Clientes con mayor compra", "Total comprado");

        graficas.add(graficaProductos);
        graficas.add(graficaClientes);

        contenido.add(graficas, BorderLayout.CENTER);
    }

    private JPanel crearTarjeta(String titulo, JLabel valor, String descripcion) {
        JPanel panel = new JPanel(new BorderLayout(4, 4));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Estilos.GRIS_BORDE),
            BorderFactory.createEmptyBorder(14, 16, 14, 16)
        ));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(Estilos.FONT_SECCION);
        lblTitulo.setForeground(Estilos.AZUL_PRIMARIO);

        valor.setFont(Estilos.FONT_TOTAL);
        valor.setForeground(Estilos.AZUL_OSCURO);

        JLabel lblDescripcion = new JLabel(descripcion);
        lblDescripcion.setFont(Estilos.FONT_ETIQUETA);
        lblDescripcion.setForeground(Color.GRAY);

        panel.add(lblTitulo, BorderLayout.NORTH);
        panel.add(valor, BorderLayout.CENTER);
        panel.add(lblDescripcion, BorderLayout.SOUTH);

        return panel;
    }

    private void cargarDatos() {
        DashboardDAO.ResumenDashboard resumen = dao.obtenerResumen();

        DecimalFormat dinero = new DecimalFormat("$#,##0.00");

        lblTotalVentas.setText(dinero.format(resumen.totalVentas));
        lblUnidadesVendidas.setText(String.valueOf(resumen.unidadesVendidas));
        lblStockBajo.setText(String.valueOf(resumen.productosStockBajo));
        lblClientes.setText(String.valueOf(resumen.clientesRegistrados));

        graficaProductos.setDatos(dao.obtenerProductosMasVendidos());
        graficaClientes.setDatos(dao.obtenerClientesConMasVentas());
    }

    private static class GraficaBarras extends JPanel {

        private String titulo;
        private String etiquetaValor;
        private List<DatoGrafica> datos;

        public GraficaBarras(String titulo, String etiquetaValor) {
            this.titulo = titulo;
            this.etiquetaValor = etiquetaValor;
            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(430, 330));
            setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Estilos.GRIS_BORDE),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
            ));
        }

        public void setDatos(List<DatoGrafica> datos) {
            this.datos = datos;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int ancho = getWidth();
            int alto = getHeight();

            g2.setColor(Estilos.AZUL_PRIMARIO);
            g2.setFont(new Font("Segoe UI", Font.BOLD, 14));
            g2.drawString(titulo, 18, 26);

            g2.setColor(Color.GRAY);
            g2.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            g2.drawString(etiquetaValor, 18, 44);

            if (datos == null || datos.isEmpty()) {
                g2.setColor(Color.GRAY);
                g2.drawString("Sin datos disponibles.", 18, 80);
                g2.dispose();
                return;
            }

            double max = obtenerMaximo();
            if (max <= 0) {
                max = 1;
            }

            int margenIzq = 130;
            int margenDer = 30;
            int margenTop = 65;
            int altoBarra = 28;
            int separacion = 18;
            int anchoDisponible = ancho - margenIzq - margenDer;

            g2.setFont(new Font("Segoe UI", Font.PLAIN, 11));

            for (int i = 0; i < datos.size(); i++) {
                DatoGrafica d = datos.get(i);

                int y = margenTop + i * (altoBarra + separacion);
                int anchoBarra = (int) ((d.getValor() / max) * anchoDisponible);

                g2.setColor(Color.DARK_GRAY);
                g2.drawString(recortar(d.getEtiqueta(), 18), 18, y + 18);

                g2.setColor(Estilos.AZUL_SELECCION);
                g2.fillRoundRect(margenIzq, y, anchoDisponible, altoBarra, 8, 8);

                g2.setColor(Estilos.AZUL_PRIMARIO);
                g2.fillRoundRect(margenIzq, y, anchoBarra, altoBarra, 8, 8);

                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 11));
                g2.drawString(formatearValor(d.getValor()), margenIzq + 8, y + 18);

                g2.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            }

            g2.dispose();
        }

        private double obtenerMaximo() {
            double max = 0;

            for (DatoGrafica d : datos) {
                if (d.getValor() > max) {
                    max = d.getValor();
                }
            }

            return max;
        }

        private String recortar(String texto, int limite) {
            if (texto == null) {
                return "";
            }

            if (texto.length() <= limite) {
                return texto;
            }

            return texto.substring(0, limite - 3) + "...";
        }

        private String formatearValor(double valor) {
            if (valor >= 1000) {
                DecimalFormat df = new DecimalFormat("$#,##0");
                return df.format(valor);
            }

            DecimalFormat df = new DecimalFormat("#,##0");
            return df.format(valor);
        }
    }
}