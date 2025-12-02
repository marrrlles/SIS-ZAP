package Controllers;

import Models.DynamicComboBox;
import static Models.EmployeesDao.idUser;
import static Models.EmployeesDao.role_user;
import Models.Products;
import Models.ProductsDao;
import Models.Purchases;
import Models.PurchasesDao;
import Views.Print;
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
 * @author lesly
 */
public class PurchasesController implements ActionListener, MouseListener, KeyListener {

    private Purchases purchase;
    private PurchasesDao purchasesDao;
    private SystemView views;
    Products product = new Products();
    ProductsDao productsDao = new ProductsDao();
    String rol = role_user;
    private int getIdSupplier = 0;
    private int item = 0;
    DefaultTableModel model = new DefaultTableModel();
    DefaultTableModel temp;

    public PurchasesController(Purchases purchase, PurchasesDao purchasesDao, SystemView views) {
        this.purchase = purchase;
        this.purchasesDao = purchasesDao;
        this.views = views;

        this.views.txtPurchaseProductCode.addKeyListener(this);
        this.views.txtPurchasePrice.addKeyListener(this);
        //Agregar
        this.views.btnAddProductToBuy.addActionListener(this);
        //Compras 
        this.views.btnConfirmPurchase.addActionListener(this);
        //Eliminar
        this.views.btnRemovePurchase.addActionListener(this);
        //nuevo
        this.views.btnNewPurchase.addActionListener(this);
        //Label
        this.views.jLabelPurchases.addMouseListener(this);
        this.views.jLabelReports.addMouseListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == views.btnAddProductToBuy) {
            DynamicComboBox supplier_cmb = (DynamicComboBox) views.cmbPurchaseSuppliers.getSelectedItem();
            int supplier_id = supplier_cmb.getId();
            if (getIdSupplier == 0) {
                getIdSupplier = supplier_id;
            } else {
                if (getIdSupplier != supplier_id) {
                } else {
                    int amount = Integer.parseInt(views.txtPurchaseProductQuantity.getText());
                    String product_name = views.txtPurchaseProductName.getText();
                    double price = Double.parseDouble(views.txtPurchasePrice.getText());
                    int purchase_id = Integer.parseInt(views.txtPurchaseID.getText());
                    String supplier_name = views.cmbPurchaseSuppliers.getSelectedItem().toString();

                    if (amount > 0) {
                        temp = (DefaultTableModel) views.tableCompras.getModel();
                        for (int i = 0; i < views.tableCompras.getRowCount(); i++) {
                            if (views.tableCompras.getValueAt(i, 1).equals(views.txtPurchaseProductName)) {
                                JOptionPane.showMessageDialog(null, "El producto ya esta registrado en la tabla de compras");
                                return;
                            }
                        }
                        ArrayList list = new ArrayList();
                        item = 1;
                        list.add(item);
                        list.add(purchase_id);
                        list.add(product_name);
                        list.add(amount);
                        list.add(price);
                        list.add(amount * price);
                        list.add(supplier_name);

                        Object[] obj = new Object[6];
                        obj[0] = list.get(1);
                        obj[1] = list.get(2);
                        obj[2] = list.get(3);
                        obj[3] = list.get(4);
                        obj[4] = list.get(5);
                        obj[5] = list.get(6);
                        temp.addRow(obj);
                        views.tableCompras.setModel(temp);
                        cleanFieldsPurchases();
                        views.cmbPurchaseSuppliers.setEditable(false);
                        views.txtPurchaseProductCode.requestFocus();
                        calculatePurchase();
                    }
                }
            }
        } else if (e.getSource() == views.btnConfirmPurchase) {
            insertPurchase();
        } else if (e.getSource() == views.btnRemovePurchase) {
            model = (DefaultTableModel) views.tableCompras.getModel();
            model.removeRow(views.tableCompras.getSelectedRow());
            calculatePurchase();
            views.txtPurchaseProductCode.requestFocus();
        } else if (e.getSource() == views.btnNewPurchase) {
            cleanTableTemp();
            cleanFieldsPurchases();
        }
    }

    public void listAllPurchases() {
        if (rol.equals("Administrador") || rol.equals("Auxiliar")) {
            List<Purchases> list = purchasesDao.listAllPurchasesQuery();
            model = (DefaultTableModel) views.tableAllPurchases.getModel();
            Object[] row = new Object[4];
            for (int i = 0; i < list.size(); i++){
            row[0] = list.get(i).getId();
            row[1] = list.get(i).getSupplier_name_product();
            row[2] = list.get(i).getTotal();
            row[3] = list.get(i).getCreated();
            model.addRow(row);
            }
            views.tableAllPurchases.setModel(model);
        }
    }

    public void cleanFieldsPurchases() {
        views.txtPurchaseProductName.setText("");
        views.txtPurchasePrice.setText("");
        views.txtPurchaseProductQuantity.setText("");
        views.txtPurchaseProductCode.setText("");
        views.txtPurchaseSubtotal.setText("");
        views.txtPurchaseID.setText("");
        views.txtPurchasesTotalPay.setText("");
    }

    public void calculatePurchase() {
        double total = 0;
        int numRow = views.tableCompras.getRowCount();
        for (int i = 0; i < numRow; i++) {
            total = total + Double.parseDouble(String.valueOf(views.tableCompras.getValueAt(i, 4)));
        }
        views.txtPurchasesTotalPay.setText("" + total);
    }

    private void insertPurchase() {
        double total = Double.parseDouble(views.txtPurchasesTotalPay.getText());
        int employee_id = idUser;
        if (purchasesDao.registerPurchaseQuery(getIdSupplier, employee_id, total)) {
            int purchase_id = purchasesDao.purchaseId();
            for (int i = 0; i < views.tableCompras.getRowCount(); i++) {
                int product_id = Integer.parseInt(views.tableCompras.getValueAt(i, 0).toString());
                int purchase_amount = Integer.parseInt(views.tableCompras.getValueAt(i, 2).toString());
                double purchase_price = Double.parseDouble(views.tableCompras.getValueAt(i, 3).toString());
                double purchase_subtotal = purchase_price * purchase_amount;
                purchasesDao.registerPurchaseDetailQuery(purchase_id, purchase_price, purchase_amount, purchase_subtotal, product_id);
                product = productsDao.searchId(product_id);
                int amount = product.getProduct_quantity() + purchase_amount;
                productsDao.updateStockQuery(amount, product_id);
            }
            cleanTableTemp();
            JOptionPane.showMessageDialog(null, "Compra generada con exito");
            cleanFieldsPurchases();
            Print print = new Print(purchase_id);
            print.setVisible(true);
            
        }
    }

    public void cleanTableTemp() {
        for (int i = 0; i < temp.getColumnCount(); i++) {
            temp.removeRow(i);
            i = i - 1;
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if(e.getSource() == views.jLabelPurchases){
            if(rol.equals("Administrador")){
                views.jTabbedPane1.setSelectedIndex(1);
                cleanTable();
            }else{
                views.jTabbedPane1.setEnabledAt(1, false);
                views.jLabelPurchases.setEnabled(false);
                JOptionPane.showMessageDialog(null, "No tiene privilegios de administrador");
                
            }
        }else if(e.getSource() == views.jLabelReports){
            views.jTabbedPane1.setSelectedIndex(7);
            cleanTable();
            listAllPurchases();
        }
    }
    
    public void cleanTable(){
        for(int i = 0; i < model.getColumnCount(); i++){
            model.removeRow(i);
            i = i-1;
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
        if (e.getSource() == views.txtPurchaseProductCode) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                if (views.txtPurchaseProductCode.getText().equals("")) {
                    JOptionPane.showMessageDialog(null, "Ingresa el código del producto");
                } else {
                    int id = Integer.parseInt(views.txtPurchaseProductCode.getText());
                    product = productsDao.searchCode(id);
                    views.txtPurchaseProductName.setText(product.getName());
                    views.txtPurchaseID.setText("" + product.getId());
                    views.txtPurchaseProductQuantity.requestFocus();
                }
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getSource() == views.txtPurchasePrice) {
            int quatity;
            double price = 0.0;
            if (views.txtPurchaseProductQuantity.getText().equals(""));
            quatity = 1;
            views.txtPurchasePrice.setText("" + price);
        } else {
            int quatity = Integer.parseInt((views.txtPurchaseProductQuantity.getText()));
            double price = Double.parseDouble(views.txtPurchasePrice.getText());
            views.txtPurchaseSubtotal.setText(("" + quatity * price));
        }
    }

}
