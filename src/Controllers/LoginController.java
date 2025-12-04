/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controllers;

import Models.Employees;
import Models.EmployeesDao;
import Views.LoginView;
import Views.SystemView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 *
 * @author karlo
 */
public class LoginController implements ActionListener{
    
    private Employees employee;
    private EmployeesDao employees_dao;
    private LoginView login_view;

    public LoginController(Employees employee, EmployeesDao employees_dao, LoginView login_view) {
        this.employee = employee;
        this.employees_dao = employees_dao;
        this.login_view = login_view;
        this.login_view.btn_Enter.addActionListener(this);
    }
    
    

    @Override
    public void actionPerformed(ActionEvent e) {
        
        //Obteniendo los datos de la vista
        String user = login_view.txt_userName.getText().trim();
        String pass = String.valueOf(login_view.txt_password.getPassword());
        if(e.getSource()==login_view.btn_Enter){
            if(!user.equals("") && !pass.equals("")){
                employee=employees_dao.loginQuery(user, pass);
                if(employee.getUsername()!=null){
                    if(employee.getRol().equals("Administrador")){
                        SystemView admin = new SystemView();
                        admin.setVisible(true);
                    }else{
                        SystemView aux = new SystemView();
                        aux.setVisible(true);
                    }
                    this.login_view.dispose();
                }else{
                    JOptionPane.showMessageDialog(null, "Usuario o Password incorrecto");
                }
            }else{
                JOptionPane.showMessageDialog(null, "Uno de los campos esta vacio");
            }
        }
        
    }
    
}
