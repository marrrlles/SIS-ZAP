/*
la parte de clientes aun no es real porque Ventas no tiene id_cliente, entonces por ahora solo son datos random
para que la gráfica no este vacía

y para eso ventas tiene que tener relacion con clientes

para eso pegar en mysql:




USE siszap;

CREATE TABLE IF NOT EXISTS CLIENTES (
    id_cliente INT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    telefono VARCHAR(20),
    correo VARCHAR(100),
    direccion VARCHAR(255),
    fecha_registro DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id_cliente)
) ENGINE=InnoDB;

ALTER TABLE VENTAS
ADD COLUMN id_cliente INT NULL AFTER id_usuario;

ALTER TABLE VENTAS
ADD CONSTRAINT fk_venta_cliente
FOREIGN KEY (id_cliente)
REFERENCES CLIENTES(id_cliente)
ON UPDATE CASCADE;



*/




package siszap.datos;



import siszap.config.Conexion;
import siszap.modelo.DatoGrafica;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DashboardDAO {

    public static class ResumenDashboard {
        public double totalVentas;
        public int unidadesVendidas;
        public int productosStockBajo;
        public int clientesRegistrados;
    }

    public ResumenDashboard obtenerResumen() {
        ResumenDashboard r = new ResumenDashboard();

        r.totalVentas = consultarDouble("SELECT COALESCE(SUM(total), 0) FROM VENTAS");
        r.unidadesVendidas = consultarInt("SELECT COALESCE(SUM(cantidad), 0) FROM DETALLE_VENTAS");
        r.productosStockBajo = consultarInt("SELECT COUNT(*) FROM PRODUCTOS WHERE stock <= stock_minimo");
        r.clientesRegistrados = consultarIntSeguro("SELECT COUNT(*) FROM CLIENTES");

        return r;
    }

    public List<DatoGrafica> obtenerProductosMasVendidos() {
        List<DatoGrafica> datos = new ArrayList<>();

        String sql =
            "SELECT p.nombre_producto, COALESCE(SUM(dv.cantidad), 0) AS total_vendido " +
            "FROM PRODUCTOS p " +
            "LEFT JOIN DETALLE_VENTAS dv ON p.id_producto = dv.id_producto " +
            "GROUP BY p.id_producto, p.nombre_producto " +
            "ORDER BY total_vendido DESC " +
            "LIMIT 5";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                datos.add(new DatoGrafica(
                    rs.getString("nombre_producto"),
                    rs.getDouble("total_vendido")
                ));
            }

        } catch (SQLException e) {
            return datosProductosEjemplo();
        }

        if (datos.isEmpty() || sumaValores(datos) == 0) {
            return datosProductosEjemplo();
        }

        return datos;
    }

    public List<DatoGrafica> obtenerClientesConMasVentas() {
        List<DatoGrafica> datos = new ArrayList<>();

        String sql =
            "SELECT CONCAT(c.nombre, ' ', c.apellidos) AS cliente, COALESCE(SUM(v.total), 0) AS total_compras " +
            "FROM CLIENTES c " +
            "LEFT JOIN VENTAS v ON c.id_cliente = v.id_cliente " +
            "GROUP BY c.id_cliente, c.nombre, c.apellidos " +
            "ORDER BY total_compras DESC " +
            "LIMIT 5";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                datos.add(new DatoGrafica(
                    rs.getString("cliente"),
                    rs.getDouble("total_compras")
                ));
            }

        } catch (SQLException e) {
            return datosClientesEjemplo();
        }

        if (datos.isEmpty() || sumaValores(datos) == 0) {
            return datosClientesEjemplo();
        }

        return datos;
    }

    private double consultarDouble(String sql) {
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble(1);
            }

        } catch (SQLException e) {
            return 0;
        }

        return 0;
    }

    private int consultarInt(String sql) {
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            return 0;
        }

        return 0;
    }

    private int consultarIntSeguro(String sql) {
        try {
            return consultarInt(sql);
        } catch (Exception e) {
            return 0;
        }
    }

    private double sumaValores(List<DatoGrafica> datos) {
        double suma = 0;

        for (DatoGrafica d : datos) {
            suma += d.getValor();
        }

        return suma;
    }

    private List<DatoGrafica> datosProductosEjemplo() {
        List<DatoGrafica> datos = new ArrayList<>();
        datos.add(new DatoGrafica("Tenis Escolar", 18));
        datos.add(new DatoGrafica("Bota Vaquera", 12));
        datos.add(new DatoGrafica("Sandalia", 9));
        datos.add(new DatoGrafica("Mocasín", 7));
        datos.add(new DatoGrafica("Tenis Running", 5));
        return datos;
    }

    private List<DatoGrafica> datosClientesEjemplo() {
        List<DatoGrafica> datos = new ArrayList<>();
        datos.add(new DatoGrafica("María López", 4200));
        datos.add(new DatoGrafica("Carlos Ramírez", 3150));
        datos.add(new DatoGrafica("Ana García", 2600));
        datos.add(new DatoGrafica("Luis Torres", 1800));
        datos.add(new DatoGrafica("Sofía Hernández", 1200));
        return datos;
    }
}