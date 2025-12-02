package Controllers;

import Models.EmployeesDao;
import static Models.EmployeesDao.role_user;
import Models.Products;
import Models.ProductsDao;
import Models.Sales;
import Models.SalesDao;
import Views.SystemView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author jaimi
 */
public class SalesController implements ActionListener, MouseListener, KeyListener {

    private Sales sale;
    private SalesDao saleDao;
    private SystemView views;
    Products product = new Products();
    ProductsDao productDao = new ProductsDao();

    private int item = 0;
    String rol = role_user;

    DefaultTableModel model = new DefaultTableModel();
    DefaultTableModel temp;

    public SalesController(Sales sale, SalesDao saleDao, SystemView views) {
        this.sale = sale;
        this.saleDao = saleDao;
        this.views = views;

        this.views.btnSalesAdd.addActionListener(this);
        this.views.btnSalesBuy.addActionListener(this);
        this.views.btnSalesDelete.addActionListener(this);
        this.views.btnSalesNew.addActionListener(this);
        this.views.txtSalesProductCode.addKeyListener(this);
        this.views.txtSalesPrice.addKeyListener(this);
        this.views.txtSalesQuantity.addKeyListener(this);
        this.views.jLabelSales.addMouseListener(this);
        this.views.jLabelReports.addMouseListener(this);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == views.btnSalesBuy) {
            insertSale();
        } else if (e.getSource() == views.btnSalesNew) {
            cleanAllFieldsSales();
            cleanTableTemp();
        } else if (e.getSource() == views.btnSalesDelete) {
            model = (DefaultTableModel) views.sales_table.getModel();
            model.removeRow(views.sales_table.getSelectedRow());
            calculateSales();
            views.txtSalesProductCode.requestFocus();
        } else if (!"".equals(e.getSource() == views.btnAddProductToBuy)) {
            int amount = Integer.parseInt(views.txtSalesQuantity.getText());
            String product_name = views.txtSalesProductName.getText();
            double price = Double.parseDouble(views.txtSalesPrice.getText());
            int sale_id = Integer.parseInt(views.txtSalesID.getText());
            double subtotal = amount * price;
            int stock = Integer.parseInt(views.txtSalesStock.getText());
            if (stock >= amount) {
                item = item + 1;
                temp = (DefaultTableModel) views.sales_table.getModel();
                for (int i = 0; i < views.sales_table.getRowCount(); i++) {
                    if (views.sales_table.getValueAt(i, 1).equals(views.txtSalesProductName.getText())) {
                        JOptionPane.showMessageDialog(null, "El producto ya esta registrado en la tabla de venta");
                        return;
                    }
                }
                ArrayList list = new ArrayList();
                list.add(item);
                list.add(sale_id);
                list.add(product_name);
                list.add(amount);
                list.add(price);
                list.add(subtotal);

                Object[] obj = new Object[5];
                obj[0] = list.get(1);
                obj[1] = list.get(2);
                obj[2] = list.get(3);
                obj[3] = list.get(4);
                obj[4] = list.get(5);
                temp.addRow(obj);
                calculateSales();
                cleanFieldsSales();
                views.txtSalesProductCode.requestFocus();
            }else{
                JOptionPane.showMessageDialog(null, "Stock no disponible");
            }
        }else{
            JOptionPane.showMessageDialog(null, "Ingrese una cantidad");
        }
    }
    public void listAllSales(){
        if(rol.equals("Administrador")){
            List<Sales> list=saleDao.listAllSalesQuery();
            model=(DefaultTableModel)views.tableAllSales.getModel();
            Object[] row = new Object[4];
            for(int i =0; i<list.size();i++){
                row[0]= list.get(i).getId();
                row[1]=list.get(i).getEmployee_name();
                row[2]=list.get(i).getTotal_to_pay();
                row[3]=list.get(i).getSale_date();
                model.addRow(row);
            }
            views.tableAllSales.setModel(model);
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if(e.getSource()==views.jLabelSales){
            views.jTabbedPane1.setSelectedIndex(2);
        }else if(e.getSource()==views.jLabelReports){
            if(rol.equals("Administrador")){
                views.jTabbedPane1.setSelectedIndex(6);
                listAllSales();
            }else{
                views.jTabbedPane1.setEnabledAt(6, false);
                views.jLabelReports.setEnabled(false);
                JOptionPane.showMessageDialog(null, "No tienes privilegios de administrador");
            }
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getSource() == views.txtSalesProductCode.getText()) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                if (!"".equals(views.txtSalesProductCode.getText())) {
                    int code = Integer.parseInt(views.txtSalesProductCode.getText());
                    product = productDao.searchCode(code);
                    if (product.getName() != null) {
                        views.txtSalesProductName.setText(product.getName());
                        views.txtSalesID.setText("" + product.getId());
                        views.txtSalesStock.setText("" + product.getProduct_quantity());
                        views.txtSalesPrice.setText("" + product.getUnit_price());
                        views.txtSalesQuantity.requestFocus();
                    } else {
                        JOptionPane.showMessageDialog(null, "No existe ningun producto con ese código");
                        cleanFieldsSales();
                        views.txtSalesProductCode.requestFocus();
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Ingrese el codigo del producto a vender");
                }
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getSource() == views.txtSalesQuantity) {
            int quantity;
            double price = Double.parseDouble(views.txtSalesPrice.getText());
            if (views.txtSalesQuantity.getText().equals("")) {
                quantity = 1;
                views.txtSalesPrice.setText("" + price);
            } else {
                quantity = Integer.parseInt(views.txtSalesQuantity.getText());
                price = Double.parseDouble(views.txtSalesPrice.getText());
                views.txtSalesSubtotal.setText("" + (quantity * price));
            }
        }
    }

    private void insertSale() {
        int employee_id = EmployeesDao.idUser;
        double total = Double.parseDouble(views.txtSalesAmount.getText());

        if (saleDao.registerSaleQuery(employee_id, total)) {
            int sale_id = saleDao.saleID();

            for (int i = 0; i < views.sales_table.getRowCount(); i++) {
                int product_id = Integer.parseInt(views.sales_table.getValueAt(i, 0).toString());
                int sale_quantity = Integer.parseInt(views.sales_table.getValueAt(i, 2).toString());
                double sale_price = Double.parseDouble(views.sales_table.getValueAt(i, 3).toString());
                double sale_subtotal = sale_quantity * sale_price;

                saleDao.registerSaleDetailsQuery(product_id, sale_id, sale_quantity, sale_price, sale_subtotal);

                product = productDao.searchId(product_id);
                int amount = product.getProduct_quantity() - sale_quantity;
                productDao.updateStockQuery(amount, product_id);
            }

            JOptionPane.showMessageDialog(null, "Venta Generada");
            cleanTableTemp();
            cleanAllFieldsSales();
        }
    }
    private void calculateSales(){
        double total=0.0;
        int numRow=views.sales_table.getRowCount();
        for(int i=0;i<numRow; i++){
            total=total+Double.parseDouble(String.valueOf(views.sales_table.getValueAt(i, 3)));    
        }
        views.txtSalesAmount.setText(""+ total);
    }
    public void cleanTableTemp(){
        for(int i=0;i<temp.getRowCount();i++){
            temp.removeRow(i);
            i=i-1;
        }
    }
    
    public void cleanFieldsSales(){
        views.txtSalesProductCode.setText("");
        views.txtSalesProductName.setText("");
        views.txtSalesQuantity.setText("");
        views.txtSalesID.setText("");
        views.txtSalesPrice.setText("");
        views.txtSalesSubtotal.setText("");
        views.txtSalesStock.setText("");
        
    }
    public void cleanAllFieldsSales(){
        views.txtSalesProductCode.setText("");
        views.txtSalesProductName.setText("");
        views.txtSalesQuantity.setText("");
        views.txtSalesID.setText("");
        views.txtSalesPrice.setText("");
        views.txtSalesSubtotal.setText("");
        views.txtSalesStock.setText("");
        views.txtSalesAmount.setText("");
        
    }

}
