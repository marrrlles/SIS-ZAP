/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controllers;

import Models.Employees;
import Models.EmployeesDao;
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
import static Models.EmployeesDao.idUser;

/**
 *
 * @author karlo
 */
public class EmployeesController implements ActionListener, MouseListener, KeyListener {

    private Employees employee;
    private EmployeesDao employeeDao;
    private SystemView views;
    String rol = role_user;
    DefaultTableModel model = new DefaultTableModel();

    public EmployeesController(Employees employee, EmployeesDao employeeDao, SystemView views) {
        this.employee = employee;
        this.employeeDao = employeeDao;
        this.views = views;
        //Boton registrar empleado
        this.views.btnEmployeeRegister.addActionListener(this);
        //Poner a la escucha la tabla
        this.views.tableEmployees.addMouseListener(this);
        //Txt buscar a la escucha
        this.views.txtSearchEmployee.addKeyListener(this);
        //Boton de modificar escucha
        this.views.btnEmployeeUpdate.addActionListener(this);
        //Boton de eliminar
        this.views.btnEmployeeDelete.addActionListener(this);
        //Boton de cancelar
        this.views.btnEmployeeCancel.addActionListener(this);
        //Boton de modificar password
        this.views.jButton1.addActionListener(this);
        //Colocar el label a la escucha
        this.views.jLabelEmployees.addMouseListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == views.btnEmployeeRegister) {
            if (views.txtEmployeId.getText().equals("")
                    || views.txtEmployeeName.getText().equals("")
                    || views.txtEmployeeUser.getText().equals("")
                    || views.txtEmployeeAddress.getText().equals("")
                    || views.txtEmployeePhone.getText().equals("")
                    || views.txtEmployeeEmail.getText().equals("")
                    || views.cmbEmployeeRole.getSelectedItem().toString().equals("")
                    || String.valueOf(views.txtEmployeePassword.getPassword()).equals("")) {
                JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");
            } else {
                employee.setId(Integer.parseInt(views.txtEmployeId.getText().trim()));
                employee.setFull_name(views.txtEmployeeName.getText().trim());
                employee.setUsername(views.txtEmployeeUser.getText().trim());
                employee.setAddress(views.txtEmployeeAddress.getText().trim());
                employee.setTelephone(views.txtEmployeePhone.getText().trim());
                employee.setEmail(views.txtEmployeeEmail.getText().trim());
                employee.setPassword(String.valueOf(views.txtEmployeePassword.getPassword()));
                employee.setRol(views.cmbEmployeeRole.getSelectedItem().toString());

                if (employeeDao.registerEmployeeQuery(employee)) {
                    cleanTable();
                    JOptionPane.showMessageDialog(null, "Empleado registrado con exito");
                    cleanFields();
                    listAllEmployees();
                } else {
                    JOptionPane.showMessageDialog(null, "Ocurrio un error al registrar el empleado");
                }
            }
        } else if (e.getSource() == views.btnEmployeeUpdate) {
            if (views.txtEmployeId.equals("")) {
                JOptionPane.showMessageDialog(null, "Selecciona una fila de la tabla para continuar");
            } else {
                if (views.txtEmployeId.getText().equals("")
                        || views.txtEmployeeName.getText().equals("")
                        || views.cmbEmployeeRole.getSelectedItem().toString().equals("")) {
                    JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");
                } else {
                    employee.setId(Integer.parseInt(views.txtEmployeId.getText().trim()));
                    employee.setFull_name(views.txtEmployeeName.getText().trim());
                    employee.setUsername(views.txtEmployeeUser.getText().trim());
                    employee.setAddress(views.txtEmployeeAddress.getText().trim());
                    employee.setTelephone(views.txtEmployeePhone.getText().trim());
                    employee.setEmail(views.txtEmployeeEmail.getText().trim());
                    employee.setPassword(String.valueOf(views.txtEmployeePassword.getPassword()));
                    employee.setRol(views.cmbEmployeeRole.getSelectedItem().toString());
                    if (employeeDao.updateEmployeQuery(employee)) {
                        cleanTable();
                        listAllEmployees();
                        views.btnEmployeeRegister.setEnabled(true);
                        JOptionPane.showMessageDialog(null, "Datos modificados exitosamente");
                        cleanFields();
                    } else {
                        JOptionPane.showMessageDialog(null, "Ha ocurrido un error al modificar el empleado");
                    }
                }
            }
        } else if (e.getSource() == views.btnEmployeeDelete) {
            int row = views.tableEmployees.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(null, "Debes seleccionar un empleado para eliminarlo");
            } else if (views.tableEmployees.getValueAt(row, 0).equals(idUser)) {
                JOptionPane.showMessageDialog(null, "No puedes eliminaral usuario autenticado");
            } else {
                int id = Integer.parseInt(views.tableEmployees.getValueAt(row, 0).toString());
                int question = JOptionPane.showConfirmDialog(null, "En realidad quieres eliminar este empleado");
                if (question == 0 && employeeDao.deleteEmployeeQuery(id) != false) {
                    cleanTable();
                    cleanFields();
                    views.btnEmployeeRegister.setEnabled(true);
                    views.txtEmployeePassword.setEnabled(true);
                    listAllEmployees();
                    JOptionPane.showMessageDialog(null, "El usuario fue eliminado con exito");
                }
            }
        } else if (e.getSource() == views.btnEmployeeCancel) {
            cleanFields();
            views.btnEmployeeRegister.setEnabled(true);
            views.txtEmployeePassword.setEnabled(true);
            views.txtEmployeId.setEditable(true);
            views.txtEmployeId.setEnabled(true);
        }else if(e.getSource()==views.jButton1){
            String password =String.valueOf(views.txtProfileNewPassword.getPassword());
            String password_confirm = String. valueOf(views.txtProfileConfirmPassword.getPassword());
            if(!password.equals("")&&!password_confirm.equals("")){
                if(password.equals(password_confirm)){
                    employee.setPassword(String.valueOf(views.txtProfileNewPassword.getPassword()));
                    if(employeeDao.updateEmployeePassword(employee)!=false){
                        JOptionPane.showMessageDialog(null, "Se modifico correctamente la contraseña");
                    }else{
                        JOptionPane.showMessageDialog(null, "Ha ocurrido un error al modificar contraseña");
                    }
                }else{
                    JOptionPane.showMessageDialog(null, "Las contraseñas no coinciden");
                }
            }else{
                JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");
            }
        }
    }

    //Listar todos los empleados
    public void listAllEmployees() {
        if (rol.equals("Administrador")) {
            List<Employees> list = employeeDao.listEmployeesQuery(views.txtSearchEmployee.getText());
            model = (DefaultTableModel) views.tableEmployees.getModel();
            Object[] row = new Object[7];
            for (int i = 0; i < list.size(); i++) {
                row[0] = list.get(i).getId();
                row[1] = list.get(i).getFull_name();
                row[2] = list.get(i).getUsername();
                row[3] = list.get(i).getAddress();
                row[4] = list.get(i).getTelephone();
                row[5] = list.get(i).getEmail();
                row[6] = list.get(i).getRol();
                model.addRow(row);
            }
        }
    }

    //Limpiar campos
    public void cleanFields() {
        views.txtEmployeId.setText("");
        views.txtEmployeId.setEditable(true);
        views.txtEmployeeName.setText("");
        views.txtEmployeeUser.setText("");
        views.txtEmployeeAddress.setText("");
        views.txtEmployeePhone.setText("");
        views.txtEmployeeEmail.setText("");
        views.txtEmployeePassword.setText("");
        views.txtEmployeePassword.setEnabled(true);
        views.cmbEmployeeRole.setSelectedItem(0);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == views.tableEmployees) {
            int row = views.tableEmployees.rowAtPoint(e.getPoint());
            views.txtEmployeId.setText(views.tableEmployees.getValueAt(row, 0).toString());
            views.txtEmployeeName.setText(views.tableEmployees.getValueAt(row, 1).toString());
            views.txtEmployeeUser.setText(views.tableEmployees.getValueAt(row, 2).toString());
            views.txtEmployeeAddress.setText(views.tableEmployees.getValueAt(row, 3).toString());
            views.txtEmployeePhone.setText(views.tableEmployees.getValueAt(row, 4).toString());
            views.txtEmployeeEmail.setText(views.tableEmployees.getValueAt(row, 5).toString());
            views.cmbEmployeeRole.setSelectedItem(views.tableEmployees.getValueAt(row, 6).toString());
            views.txtEmployeId.setEditable(false);
            views.txtEmployeePassword.setEnabled(false);
            views.btnEmployeeRegister.setEnabled(false);
        }else if(e.getSource()==views.jLabelEmployees){
            if(rol.equals("Administrador")){
                views.jTabbedPane1.setSelectedIndex(3);
                cleanTable();
                cleanFields();
                listAllEmployees();
            }else{
                views.jTabbedPane1.setEnabledAt(3, false);
                views.jLabelEmployees.setEnabled(false);
                JOptionPane.showMessageDialog(null, "No tiens privilegios de Administrador para acceder a Emepleados");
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
        if (e.getSource() == views.txtSearchEmployee) {
            cleanTable();
            listAllEmployees();
        }
    }

    //Metodo limpiar table
    public void cleanTable() {
        for (int i = 0; i < model.getRowCount(); i++) {
            model.removeRow(i);
            i = i - 1;
        }
    }

}
