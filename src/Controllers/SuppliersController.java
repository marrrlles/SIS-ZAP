package Controllers;

import Models.Categories;
import Models.DynamicComboBox;
import static Models.EmployeesDao.role_user;
import Models.Suppliers;
import Models.SuppliersDao;
import Views.SystemView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class SuppliersController implements ActionListener, MouseListener, KeyListener{
    
    //Variables
    private Suppliers supplier;
    private SuppliersDao supplierDao;
    private SystemView views;
    String rol= role_user;
    DefaultTableModel model= new DefaultTableModel();
    
    public SuppliersController(Suppliers supplier, SuppliersDao supplierDao, SystemView views){
        this.supplier = supplier;
        this.supplierDao = supplierDao;
        this.views =views;
        //Registrar
        this.views.btnSupplierRegister.addActionListener(this);
        //Tabla
        this.views.tableSuppliers.addMouseListener(this);
        this.views.txtSuppliersSearch.addKeyListener(this);
        //Modificar
        this.views.btnSupplierUpdate.addActionListener(this);
        //Elimar
        this.views.btnSupplierDelete.addActionListener(this);
        //Cancelar
        this.views.btnSupplierCancel.addActionListener(this);
        //Label Proveedores
        this.views.jLabelSuppliers.addMouseListener(this);
        getSupplierName();
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()== views.btnSupplierRegister){
            if(views.txtSupplierName.getText().equals("")
                    ||views.txtSupplierDescription.getText().equals("")
                    ||views.txtSupplierAddress.getText().equals("")
                    ||views.txtSupplierPhone.getText().equals("")
                    || views.txtSupplierEmail.getText().equals("")
                    ||views.cmbSupplierCity.getSelectedItem().toString().equals("")){
                JOptionPane.showMessageDialog(null,"Todos los campos son obligatorios");
            }else{
                supplier.setName(views.txtSupplierName.getText().trim());
                supplier.setDescription(views.txtSupplierDescription.getText().trim());
                supplier.setAddress(views.txtSupplierAddress.getText().trim());
                supplier.setTelephone(views.txtSupplierPhone.getText().trim());
                supplier.setEmail(views.txtSupplierEmail.getText().trim());
                supplier.setCity(views.cmbSupplierCity.getSelectedItem().toString());
                if(supplierDao.registerSuppliersQuery(supplier)){
                    cleanTable();
                    cleanFields();
                    listAllSuppliers();
                    JOptionPane.showMessageDialog(null, "Proveedor registrado con exito");
                }else{
                    JOptionPane.showMessageDialog(null,"Error al registrar proveedor");
                }
            }
        }else if(e.getSource()==views.btnSupplierUpdate){
            if(views.txtSupplierID.equals("")){
                JOptionPane.showMessageDialog(null, "Selecciona un proveedor para continuar");
            }else{
                 if(views.txtSupplierName.getText().equals("")
                    ||views.txtSupplierDescription.getText().equals("")
                    ||views.txtSupplierAddress.getText().equals("")
                    ||views.txtSupplierPhone.getText().equals("")
                    || views.txtSupplierEmail.getText().equals("")
                    ||views.cmbSupplierCity.getSelectedItem().toString().equals("")){
                JOptionPane.showMessageDialog(null,"Todos los campos son obligatorios");
            }else{
                supplier.setName(views.txtSupplierName.getText().trim());
                supplier.setDescription(views.txtSupplierDescription.getText().trim());
                supplier.setAddress(views.txtSupplierAddress.getText().trim());
                supplier.setTelephone(views.txtSupplierPhone.getText().trim());
                supplier.setEmail(views.txtSupplierEmail.getText().trim());
                supplier.setCity(views.cmbSupplierCity.getSelectedItem().toString());
                supplier.setId(Integer.parseInt(views.txtSupplierID.getText().trim()));
                
                if(supplierDao.updateSuppliersQuery(supplier)){
                    cleanTable();
                    cleanFields();
                    listAllSuppliers();
                    JOptionPane.showMessageDialog(null,"Proveedor modificado con exito");
                }else{
                    JOptionPane.showMessageDialog(null,"Error al modificar proveedor");
                }
            }
          }
        }else if(e.getSource()==views.btnSupplierDelete){
            int row= views.tableSuppliers.getSelectedRow();
            if(row== -1){
                JOptionPane.showMessageDialog(null,"Debes de seleccionar el proveedor que deseas eliminar");
            }else{
                int id=Integer.parseInt(views.tableSuppliers.getValueAt(row, 0).toString());
                int question = JOptionPane.showConfirmDialog(null,"En realidad, ¿quieres eliminar este proveedor?");
                if(question==0 &&supplierDao.deleteSuppliersQuery(id)!=false){
                    cleanFields();
                    cleanTable();
                    listAllSuppliers();
                    JOptionPane.showMessageDialog(null, "Proveedor eliminado con exito");
                }else{
                    JOptionPane.showMessageDialog(null, "Error al eliminar este proveedor");
                }
            }
        }else if(e.getSource()== views.btnSupplierCancel){
            cleanFields();
            views.btnSupplierRegister.setEnabled(true);
        }
 
    }

    public void cleanFields(){
        views.txtSupplierID.setText("");
        views.txtSupplierID.setEditable(true);
        views.txtSupplierName.setText("");
        views.txtSupplierDescription.setText("");
        views.txtSupplierAddress.setText("");
        views.txtSupplierPhone.setText("");
        views.txtSupplierEmail.setText("");
        views.cmbSupplierCity.setSelectedItem(0);
    }
    public void listAllSuppliers(){
        if(rol.equals("Administrador")){
            List<Suppliers> list= supplierDao.listSuppliersQuery(views.txtSuppliersSearch.getText());
            model = (DefaultTableModel)views.tableSuppliers.getModel();
            Object[] row = new Object[7];
            for(int i =0; i<list.size(); i++){
                row[0]= list.get(i).getId();
                row[1]= list.get(i).getName();
                row[2]= list.get(i).getDescription();
                row[3]= list.get(i).getAddress();
                row[4]= list.get(i).getTelephone();
                row[5]= list.get(i).getEmail();
                row[6]= list.get(i).getCity();
                model.addRow(row);
            }
            views.tableSuppliers.setModel(model);
        }
    }
    @Override
    public void mouseClicked(MouseEvent e) {
        if(e.getSource()==views.tableSuppliers){
            int row = views.tableSuppliers.rowAtPoint(e.getPoint());
            views.txtSupplierID.setText(views.tableSuppliers.getValueAt(row, 0).toString());
            views.txtSupplierName.setText(views.tableSuppliers.getValueAt(row, 1).toString());
            views.txtSupplierDescription.setText(views.tableSuppliers.getValueAt(row, 2).toString());
            views.txtSupplierAddress.setText(views.tableSuppliers.getValueAt(row, 3).toString());
            views.txtSupplierPhone.setText(views.tableSuppliers.getValueAt(row, 4).toString());
            views.txtSupplierEmail.setText(views.tableSuppliers.getValueAt(row, 5).toString());
            views.cmbSupplierCity.setSelectedItem(views.tableSuppliers.getValueAt(row, 6).toString());
            
            views.btnSupplierRegister.setEnabled(false);
            views.txtSupplierID.setEditable(false);
        }else if(e.getSource()==views.jLabelSuppliers){
            if(rol.equals("Administrador")){
                views.jTabbedPane1.setSelectedIndex(4);
                cleanFields();
                cleanTable();
                listAllSuppliers();
            }else{
                views.jTabbedPane1.setEnabledAt(4, false);
                views.jLabelSuppliers.setEnabled(false);
                JOptionPane.showMessageDialog(null, "No tienes privilegios de administrador para acceder a esta vista");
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
 
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if(e.getSource()==views.txtSuppliersSearch){
         cleanTable();
         listAllSuppliers();
        }
    }
    public void cleanTable(){
        for (int i=0; i<model.getRowCount();i++){
            model.removeRow(i);
            i=i-1;
        }
    }
    
       //Mostrar el nombre de proveedores
    public void getSupplierName(){
        List<Suppliers> list = supplierDao.listSuppliersQuery(views.txtSuppliersSearch.getText());
        for(int i = 0; i < list.size(); i++){
            int id = list.get(i).getId();
            String name = list.get(i).getName();
            views.cmbPurchaseSuppliers.addItem(new DynamicComboBox(id,name));
        }
    }
    
    
    
}
