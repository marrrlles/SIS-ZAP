package Controllers;

import Models.Categories;
import Models.CategoriesDao;
import Models.DynamicComboBox;
import static Models.EmployeesDao.role_user;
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
import org.jdesktop.swingx.autocomplete.AutoCompleteDecorator;

public class CategoriesController implements ActionListener, KeyListener, MouseListener{
    private Categories category;
    private CategoriesDao categoryDao;
    private SystemView views;
    String rol =role_user;
    DefaultTableModel model= new DefaultTableModel();

    public CategoriesController(Categories category, CategoriesDao categoryDao, SystemView views) {
        this.category = category;
        this.categoryDao = categoryDao;
        this.views = views;
        //Register
        this.views.btnCategoryRegister.addActionListener(this);
        //buscar
        this.views.txtSearchCategory.addKeyListener(this);
        //modificar
        this.views.btnCategoryRegister.addActionListener(this);
        //tabla
        this.views.tableCategory.addMouseListener(this);
        //eliminar
        this.views.btnCategoryDelete.addActionListener(this);
        //cancelar
        this.views.btn_cancel_category.addActionListener(this);
        //menu category
        this.views.jLabelCategories.addMouseListener(this);
        getCategoryName();
        AutoCompleteDecorator.decorate(views.cmbProductCategory);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==views.btnCategoryRegister){
            if(views.txtCategoryName.getText().equals("")){
                JOptionPane.showMessageDialog(null,"El campo de nombre es obligatorio");
            }else{
                category.setName(views.txtCategoryName.getText().trim());
                if(categoryDao.registerCategoryQuery(category)){
                    cleanTable();
                    cleanFields();
                    listAllCategories();
                    JOptionPane.showMessageDialog(null,"Categoria registrada con exito");
                }else{
                    JOptionPane.showMessageDialog(null, "Hubo un error al registrar categoria");
                }
            }
        }else if(e.getSource()==views.btnCategoryRegister){
            if(views.txtCategoryID.getText().equals("")){
                JOptionPane.showMessageDialog(null, "Selecciona una fila para continuar");
            }else{
                if(views.txtCategoryID.getText().equals("")
                        ||views.txtCategoryName.getText().equals("")){
                    JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");
                }else{
                    category.setId(Integer.parseInt(views.txtCategoryID.getText()));
                    category.setName(views.txtCategoryName.getText());
                    if(categoryDao.updateCategoryQuery(category)){
                        cleanTable();
                        cleanFields();
                        listAllCategories();
                        views.btnCategoryRegister.setEnabled(true);
                    }
                }
            }
        }else if(e.getSource()==views.btnCategoryDelete){
            int row=views.tableCategory.getSelectedRow();
            if(row== -1){
                JOptionPane.showMessageDialog(null, "Selecciona la categoria a eliminar");
            }else{
                int id =Integer.parseInt(views.tableCategory.getValueAt(row, 0).toString());
                int question= JOptionPane.showConfirmDialog(null, "¿En realidad quieres eliminar esta categoria?");
                if(question == 0 && categoryDao.deleteCategoriesQuery(id)!=false){
                    cleanFields();
                    cleanTable();
                    listAllCategories();
                    views.btnCategoryRegister.setEnabled(true);
                    JOptionPane.showMessageDialog(null, "Categoria Eliminada con exito");
                }
            }
        }else if(e.getSource()==views.btn_cancel_category){
            cleanFields();
            views.btnCategoryRegister.setEnabled(true);
        }
    }
    public void cleanFields(){
        views.txtCategoryID.setText("");
        views.txtCategoryName.setText("");
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if(e.getSource()==views.txtSearchCategory){
            cleanTable();
            listAllCategories();
        }
    }
    public void cleanTable(){
        for(int i=0;i<model.getRowCount();i++){
            model.removeRow(i);
            i=i-1;
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if(e.getSource()==views.tableCategory){
            int row= views.tableCategory.rowAtPoint(e.getPoint());
            views.txtCategoryID.setText(views.tableCategory.getValueAt(row, 0).toString());
            views.txtCategoryName.setText(views.tableCategory.getValueAt(row, 1).toString());
            views.btnCategoryRegister.setEnabled(false);
        }else if(e.getSource()==views.jLabelCategories){
            if(rol.equals("Administrador")){
                views.jTabbedPane1.setSelectedIndex(5);
                cleanFields();
                cleanTable();
                listAllCategories();
            }else{
                views.jTabbedPane1.setEnabledAt(6, false);
                views.jLabelCategories.setEnabled(false);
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
    public void listAllCategories(){
        if(rol.equals("Administrador")){
            List<Categories> list = categoryDao.listCategoriesQuery(views.txtSearchCategory.getText());
            model = (DefaultTableModel)views.tableCategory.getModel();
            Object[] row = new Object [2];
            for (int i=0; i<list.size();i++){
                row[0] = list.get(i).getId();
                row[1] = list.get(i).getName();
                model.addRow(row);
            }
            views.tableCategory.setModel(model);
        }
    }

    //Mostrar el nombre de las categorias
    public void getCategoryName(){
        List<Categories> list = categoryDao.listCategoriesQuery(views.txtSearchCategory.getText());
        for(int i = 0; i < list.size(); i++){
            int id = list.get(i).getId();
            String name = list.get(i).getName();
            views.cmbProductCategory.addItem(new DynamicComboBox(id,name));
        }
    }
    
}
