
package Controllers;

import Models.EmployeesDao;
import static Models.EmployeesDao.Name_user;
import static Models.EmployeesDao.address_user;
import static Models.EmployeesDao.email_user;
import static Models.EmployeesDao.idUser;
import static Models.EmployeesDao.phoneNumber_user;
import Views.SystemView;
import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

/**
 *
 * @author lesly
 */
public class SettingsControllers  implements MouseListener{ //implementar los eventos para el mouse
    
    private SystemView views; //se esta instanciando lo que es la clase y se pone como objeto views 
    public SettingsControllers(SystemView views){ //generar metodo constructor y tiene como parametros SystemViews que son los que recibe
       this.views = views; // referencia la importacion 
       
       //para colocar los Jlabel en escucha 
       //se hace referencia al objeto views, el cual es una instancia de SystemViews,jLabelProducts es un componente gráfico
       //y se agrega un escuchador "mouseListener" diciendo que esta clase (this) va a escuchar  los eventos del mouse
       this.views.jLabelProducts.addMouseListener(this);
       this.views.jLabelPurchases.addMouseListener(this);
       this.views.jLabelSales.addMouseListener(this);
//       this.views.jLabelCustomers.addMouseListener(this);
       this.views.jLabelEmployees.addMouseListener(this);
       this.views.jLabelSuppliers.addMouseListener(this);
       this.views.jLabelCategories.addMouseListener(this);
       this.views.jLabelReports.addMouseListener(this);
       this.views.jLabelSettings.addMouseListener(this);
       Profile();
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        
    }

    @Override
    public void mousePressed(MouseEvent e) {
        
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        
    }

    @Override
    public void mouseEntered(MouseEvent e) { //verificar donde esta posicionado el cursor en un momento determinado
        //verificar si el componente que generó el evento del mouse es jLabel..., si es así, cambiará de color a verde
        //e.getSource() -> devuelve el componente que genero el mouse, es decir, si el usuario pasa el cursor por arriba de el.
        // == views.jLabelProducts -> se compara si el componente si es el dicho anteriormente.
        // views.panelBtnProducts.setBackground(new Color (152,202,63)); -> si la condición es verdadera, cambiará a verde
       
        if(e.getSource() == views.jLabelProducts ){ 
            views.panelBtnProducts.setBackground(new Color (227,218,201));
        }
        else if (e.getSource() == views.jLabelPurchases){
            views.panelBtnPurchases.setBackground(new Color (227,218,201));
        }
        else if(e.getSource() == views.jLabelSales){
            views.panelBtnSales.setBackground(new Color (227,218,201));
        }
//        else if (e.getSource() == views.jLabelCustomers){
//            views.panelBtnEmployees.setBackground(new Color (227,218,201));
//        }
        else if(e.getSource() == views.jLabelEmployees){
            views.panelBtnEmployees.setBackground(new Color (227,218,201));
        }
        else if(e.getSource() == views.jLabelSuppliers){
            views.panelBtnSuppliers.setBackground(new Color (227,218,201));
        }
        else if(e.getSource () == views.jLabelCategories){
            views.panelBtnCategories.setBackground(new Color (227,218,201));
        }
        else if(e.getSource() == views. jLabelReports){
            views.panelBtnReports.setBackground(new Color (227,218,201));
        }
        else if( e.getSource() == views.jLabelSettings){
            views.panelBtnSettings.setBackground(new Color (227,218,201));
        }
    }

    @Override
    public void mouseExited(MouseEvent e) { // si la persona dejo de estar sobre alguna de las opciones
        //es lo mismo que el metodo de arriba, solo que con el color de la interfaz (cafe)
        if(e.getSource() == views.jLabelProducts){
            views.panelBtnProducts.setBackground(new Color (140,113,97));
        }
        else if(e.getSource() == views.jLabelPurchases){
            views.panelBtnPurchases.setBackground(new Color (140,113,97));
        }
        else if(e.getSource() == views.jLabelSales){
            views.panelBtnSales.setBackground(new Color (140,113,97));
        }
//        else if(e.getSource() == views.jLabelCustomers){
//            views.panelBtnEmployees.setBackground(new Color (140,113,97));
//        }
        else if(e.getSource() == views.jLabelEmployees){
            views.panelBtnEmployees.setBackground(new Color (140,113,97));
        }
        else if(e.getSource() == views.jLabelCategories){
            views.panelBtnCategories.setBackground(new Color (140,113,97));
        }
        else if(e.getSource() == views.jLabelSuppliers){
            views.panelBtnSuppliers.setBackground(new Color(140,113,97));
        }
        else if(e.getSource() == views.jLabelReports){
            views.panelBtnReports.setBackground(new Color (140,113,97));
        }
        else if(e.getSource() == views.jLabelSettings){
            views.panelBtnSettings.setBackground(new Color (140,113,97));
        }
    }

    private void Profile() {
        this.views.txtProfileIdentification.setText(""+idUser);
        this.views.txtProfileName.setText(Name_user);
        this.views.txtProfileAddress.setText(address_user);
        this.views.txtProfilePhone.setText(phoneNumber_user);
        this.views.txtProfileEmail.setText(email_user);
    }
    
}
