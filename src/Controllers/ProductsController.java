/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controllers;

import Models.DynamicComboBox;
import static Models.EmployeesDao.role_user;
import Models.Products;
import Models.ProductsDao;
import Views.SystemView;
import java.awt.event.ActionEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseListener;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author lesly
 */
public abstract class ProductsController implements ActionListener, MouseListener, KeyListener {

    private Products product;
    private ProductsDao productsDao;
    private SystemView views;
    String rol = role_user;
    DefaultTableModel model = new DefaultTableModel();

    public ProductsController(Products product, ProductsDao productsDao, SystemView views) {
        this.product = product;
        this.productsDao = productsDao;
        this.views = views;

        //son los "escucha"
        //Registrar
        this.views.btnRegisterProduct.addActionListener(this);
        //Tabla
        this.views.tableProducts.addMouseListener(this);
        //Buscar
        this.views.txtSearchProduct.addKeyListener(this);
        //Modificar
        this.views.btnUpdateProduct.addActionListener(this);
        //Eliminar
        this.views.btnDeleteProduct.addActionListener(this);
        //Cancelar
        this.views.btnCancelProduct.addActionListener(this);
        //Label
        this.views.jLabelProducts.addMouseListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == views.btnRegisterProduct) {
            if (views.txtProductCode.getText().equals("")
                    || views.txtProductName.getText().equals("")
                    || views.txtProductDescription.getText().equals("")
                    || views.txtProductPrice.getText().equals("")
                    || views.cmbProductCategory.getSelectedItem().toString().equals("")) {
                JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");
            } else {
                product.setCode(Integer.parseInt(views.txtProductCode.getText()));
                product.setName(views.txtProductName.getText().trim());
                product.setDescription(views.txtProductDescription.getText().trim());
                product.setUnit_price(Double.parseDouble(views.txtProductPrice.getText()));
                DynamicComboBox category_id = (DynamicComboBox) views.cmbProductCategory.getSelectedItem();
                product.setCategory_id(category_id.getId());

                if (productsDao.registerProductsQuery(product)) {
                    cleanTable();
                    cleanFields();
                    listAllProducts();
                    JOptionPane.showMessageDialog(null, "Producto registrado con exito");
                } else {
                    JOptionPane.showMessageDialog(null, "Error al registrar producto ");
                }
            }
        }else if(e.getSource()==views.btnUpdateProduct){
            if (views.txtProductCode.getText().equals("")
                    || views.txtProductName.getText().equals("")
                    || views.txtProductDescription.getText().equals("")
                    || views.txtProductPrice.getText().equals("")
                    || views.cmbProductCategory.getSelectedItem().toString().equals("")) {
                JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");
                } else {
                product.setCode(Integer.parseInt(views.txtProductCode.getText()));
                product.setName(views.txtProductName.getText().trim());
                product.setDescription(views.txtProductDescription.getText().trim());
                product.setUnit_price(Double.parseDouble(views.txtProductPrice.getText()));
                DynamicComboBox category_id = (DynamicComboBox)views.cmbProductCategory.getSelectedItem();
                product.setCategory_id(category_id.getId());
                product.setId(Integer.parseInt(views.txtProductID.getText()));
                if(productsDao.updateProductQuery(product)){
                    cleanTable();
                    cleanFields();
                    listAllProducts();
                    JOptionPane.showMessageDialog(null, "Producto modificado con exito");
                }else{
                    JOptionPane.showMessageDialog(null, "Error al modificar el producto");
                }
            }
        }else if(e.getSource()==views.btnDeleteProduct){
            int row = views.tableProducts.getSelectedRow();
            if(row== -1){
                JOptionPane.showMessageDialog(null, "Debes seleccionar un producto para poder eliminarlo");
            }else{
                int id = Integer.parseInt(views.tableProducts.getValueAt(row,0).toString());
                int question = JOptionPane.showConfirmDialog(null, "¿En realidad quieres eliminar este producto?");
                if(question==0 && productsDao.deleteProductQuery(id)!=false){
                    cleanFields();
                    cleanTable();
                    listAllProducts();
                    views.btnRegisterProduct.setEnabled(true);
                    JOptionPane.showMessageDialog(null, "Producto eliminado con exito");
                }else{
                    JOptionPane.showMessageDialog(null, "Error al eliminar el producto");
                }
            }
            
        }else if(e.getSource()== views.btnCancelProduct){
            cleanFields();
            views.btnRegisterProduct.setEnabled(true);
            
        }
    }
    public void cleanFields(){
        views.txtProductID.setText("");
        views.txtProductCode.setText("");
        views.txtProductName.setText("");
        views.txtProductDescription.setText("");
        views.txtProductPrice.setText("");
    }

    public void listAllProducts() {
        if (rol.equals("Administrador") || rol.equals("Auxiliar")) {
            List<Products> list = productsDao.listProductsQuery(views.txtSearchProduct.getText());
            model = (DefaultTableModel) views.tableProducts.getModel(); //segun es products_table    
            Object[] row = new Object[7];
            for (int i = 0; i < list.size(); i++) {
                row[0] = list.get(i).getId();
                row[1] = list.get(i).getCode();
                row[2] = list.get(i).getName();
                row[3] = list.get(i).getDescription();
                row[4] = list.get(i).getUnit_price();
                row[5] = list.get(i).getProduct_quantity();
                row[6] = list.get(i).getCategory_name();
                model.addRow(row);
            }
            views.tableProducts.setModel(model);
            if (rol.equals("Auxiliar")) {
                views.btnRegisterProduct.setEnabled(false);
                views.btnUpdateProduct.setEnabled(false);
                views.btnDeleteProduct.setEnabled(false);
                views.btnCancelProduct.setEnabled(false);
                views.txtProductCode.setEditable(false);
                views.txtProductDescription.setEditable(false);
                views.txtProductID.setEditable(false);
                views.txtProductName.setEditable(false);
                views.txtProductPrice.setEditable(false);

            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == views.tableProducts) {
            int row = views.tableProducts.rowAtPoint(e.getPoint());
            views.txtProductID.setText(views.tableProducts.getValueAt(row, 0).toString());
            product = productsDao.searchProduct(Integer.parseInt(views.txtProductID.getText()));
            views.txtProductCode.setText("" + product.getCode());
            views.txtProductName.setText(product.getName());
            views.txtProductDescription.setText(product.getDescription());
            views.txtProductPrice.setText("" + product.getUnit_price());
            views.cmbProductCategory.setSelectedItem(new DynamicComboBox(product.getCategory_id(), product.getCategory_name()));
            views.btnRegisterProduct.setEnabled(false);

        }else if(e.getSource()==views.jLabelProducts){
            views.jTabbedPane1.setSelectedIndex(0);
            cleanFields();
            cleanTable();
            listAllProducts();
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
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getSource() == views.txtSearchProduct) {
            cleanTable();
            listAllProducts();
        }
    }

    private void cleanTable() {
        for (int i = 0; i < model.getRowCount(); i++) {
            model.removeRow(i);
            i = i + 1;
        }
    }

}
