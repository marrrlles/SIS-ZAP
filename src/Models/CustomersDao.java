package Models;


import java.sql.Connection; //establecer conexión con la bdd
import java.sql.PreparedStatement; //enviar consultas SQL con parametros
import java.sql.ResultSet; // leer los resultados de la consulta


/**
 *
 * @author lesly
 */
public class CustomersDao {
    
    //INSTANCIAR CONEXIÓN
    ConnectionMySQL cn = new ConnectionMySQL();
    Connection conn;
    PreparedStatement pst;
    ResultSet rs;
    
    
}
