package Models;

//@author lesly

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



public class ConnectionMySQL {
    //variables para la conexión de la bbd
    private String database_name = "siszap_db"; //definir una conexión como nula
    private String user = "Les"; 
    private String password = "Saotome.";
    private String url = "jdbc:mysql://localhost:3306/" + database_name;
    ////////
    
    Connection conn = null; //con es el objeto que representa la conexión activa de la bdd
    
    //obtener conexión
    public Connection getConnection() throws ClassNotFoundException{
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);
        }catch(ClassNotFoundException e){
            System.err.println("Error ClassNotFoundException: " + e.getMessage());
        }catch(SQLException e){
            System.err.println("Error SQLException: " + e.getMessage());
        }
        return conn;
    }
}
