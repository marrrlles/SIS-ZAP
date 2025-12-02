/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import java.sql.Timestamp;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
import javax.swing.JOptionPane;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author karlo
 */
public class SalesDao {

    //Instanciar Conexion
    ConnectionMySQL cn = new ConnectionMySQL();
    Connection conn;
    PreparedStatement pst;
    ResultSet rs;

    
    // Registrar ventas
    public boolean registerSaleQuery(int employee_id, double total) {
        String query = "INSERT INTO sales (employee_id, total, sale_date) VALUES (?, ?, ?)";
        Timestamp dateTime = new Timestamp(new Date().getTime());

        try {
            conn = cn.getConnection();
            pst = conn.prepareStatement(query);
            pst.setInt(1, employee_id);
            pst.setDouble(2, total);
            pst.setTimestamp(3, dateTime);
            pst.execute();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

    //Registrar detalles de venta - Sale_details
    public boolean registerSaleDetailsQuery(int product_id, double sale_id, int sale_quantity, double sale_price, double sale_subtotal) {
        String query = "INSERT INTO sale_details (product_id, sale_id, sale_quantity, sale_price, sale_subtotal) VALUES (?,?,?,?,?)";

        Timestamp dateTime = new Timestamp(new Date().getTime());

        try {
            conn = cn.getConnection();
            pst = conn.prepareStatement(query);
            pst.setInt(1, product_id);
            pst.setDouble(2, sale_id);
            pst.setInt(3, sale_quantity);
            pst.setDouble(4, sale_price);
            pst.setDouble(5, sale_subtotal);
            pst.execute();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return false;
        }
    }

    public int saleID() {
        int id = 0;
        String query = "SELECT MAX(id) AS id FROM sales";

        try {
            conn = cn.getConnection();
            pst = conn.prepareStatement(query);
            rs = pst.executeQuery();
            if (rs.next()) {
                id = rs.getInt("id");
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return id;
    }

    public List<Sales> listAllSalesQuery() {
    List<Sales> list_sales = new ArrayList<>();

    String query = "SELECT s.id AS invoice, e.full_name AS employee, s.total, s.sale_date FROM sales s INNER JOIN employees e ON s.employee_id = e.id ORDER BY s.id ASC";

    try {
        conn = cn.getConnection();
        pst = conn.prepareStatement(query);
        rs = pst.executeQuery();

        while (rs.next()) {
            Sales sale = new Sales();
            sale.setId(rs.getInt("invoice"));
            // Ya no se establece el nombre del cliente
            sale.setEmployee_name(rs.getString("employee"));
            sale.setTotal_to_pay(rs.getDouble("total"));
            sale.setSale_date(rs.getString("sale_date"));
            list_sales.add(sale);
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.toString());
    }
    return list_sales;
}

}
