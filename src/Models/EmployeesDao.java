package Models;

import java.sql.Connection; //establecer conexión con la bdd
import java.sql.PreparedStatement; //enviar consultas SQL con parametros
import java.sql.ResultSet; // leer los resultados de la consulta
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/*@author lesly*/

 /*
- El proposito de la clase es manejar la interacción con la base de datos relacionada con los empleados, en especifico
el inicio de sesión (login).
 */
public class EmployeesDao {
//Instanciar Conexión

    /*
    - Se instancia la clase ConnectionMySQL para usar su metodo "getConnection()".
    - Se definen los objetos necesarios para ejecutar constulas SQL.
     */
    ConnectionMySQL cn = new ConnectionMySQL();
    Connection conn;
    PreparedStatement pst;
    ResultSet rs;

    //variables para enviar datos entre interfaces
    /*
  - Estas variables se usan para almacenar temporalmente los datos del usuario que inicio sesión.
  - Son "static" para que puedan ser accedidas desde otras clases sin necesidad de crear una instancia de EmployeesDao.
     */
    public static int idUser = 0;
    public static String Name_user = "";
    public static String userName_user = "";
    public static String address_user = "";
    public static String phoneNumber_user = "";
    public static String email_user = "";
    public static String role_user = "";

    // LOGIN METHOD
    public Employees loginQuery(String user, String password) {
        /*
        - En este método recibe un nombre y una contraseña.
        - Constula con la base de datos para verificar si existe un empleado con esos datos.
        - Si lo encuentra, llena un objeto "Employees" con los datos del usuario y también los copia a las variables 
         estáticas para ser reutilizados.
        - Si no lo encuentra, el objeto "Employees" se devuelve vacío.
         */

 /*
      - Constulta la tabla de employees buscando el usurio y la contraseña proporcionada, se usan "?" para una busqueda segura,
      evita inyecciones.
         */
        String query = "SELECT * FROM employees WHERE userName = ? AND password = ?";
        Employees employee = new Employees(); //crea un nuevo obj Employees para almacenar

        try {
            conn = cn.getConnection(); // se obtiene la conexión con "conn"
            pst = conn.prepareStatement(query); //se prepara la consulta (pst) y se le asignan los valores de entrada

            //enviar parametros
            pst.setString(1, user);
            pst.setString(2, password);

            rs = pst.executeQuery(); //se ejecuta y se guarda el resultado en rs.

            /*
       - Si hay coincidencia:
       - Si la consulta devuelve una fila, se extraen los campos.
       - Se usaran los getter and setters de la clase de Employees para llenar el objeto.
       - También se copian esos valores a las variables static
             */
            if (rs.next()) { // "rs" tiene los resultados de la consulta, ".next()" mueve el cursor a la primera fila para devolver true si existe
                employee.setId(rs.getInt("id")); //con "rs.getInt("id)" obtiene el valor de id y "employee.setId..." guarda ese valor en employee
                idUser = employee.getId(); //copiar el id en una variable publica

                employee.setFull_name(rs.getString("name"));
                Name_user = employee.getFull_name();

                employee.setUsername(rs.getString("userName"));
                userName_user = employee.getUsername();

                employee.setAddress(rs.getString("address"));
                address_user = employee.getAddress();

                employee.setTelephone(rs.getString("phoneNumber"));
                phoneNumber_user = employee.getTelephone();

                employee.setEmail(rs.getString("email"));
                email_user = employee.getEmail();

                employee.setRol(rs.getString("role"));
                role_user = employee.getRol();

            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "ERROR getting employee: " + e); //Error al obtener el empleado
        }
        return employee;
    }

    // REGISTER EMPLOYEE
    public boolean registerEmployeeQuery(Employees employee) {

        String query = "INSERT INTO employees (id, name, userName, address, phoneNumber,"
                + "password, email, role, create, update) VALUES(?,?,?,?,?,?,?,?,?,?)";

        Timestamp dateTime = new Timestamp(new Date().getTime());

        try {
            conn = cn.getConnection();
            pst = conn.prepareStatement(query);

            pst.setInt(1, employee.getId());
            pst.setString(2, employee.getFull_name());
            pst.setString(3, employee.getUsername());
            pst.setString(4, employee.getAddress());
            pst.setString(5, employee.getTelephone());
            pst.setString(6, employee.getPassword());
            pst.setString(7, employee.getEmail());
            pst.setString(8, employee.getRol());
            pst.setTimestamp(9, dateTime);
            pst.setTimestamp(10, dateTime);

            pst.execute();
            return true;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "ERROR when registering employee: " + e);
            return false;
        }
    }

    // LIST EMPLOYEE
    public List listEmployeesQuery(String value) {
        /* - Definir un método que ListEmployeesQuery que devuelve una lista de empleados.
    - Como parámetro tiene String value, que es el texto que se usará para buscar empleados.
    - throws indica que este método puede lanzar excepciones como SQLException o ClassNotFoundException
         */

        List<Employees> list_employees = new ArrayList();  //crear una lista vacía para guardar los obj de Employees que se obtendrán de la DB
        String query = "SELECT * FROM employees ORDER BY role ASC"; //seleccionar todo de employees de forma ordenada el rol de forma ascendente

        //selecciona todos los registros de la tabla employees donde se aplica un filtro para que se devuelvan las filas cuyo "id" 
        //coincida con el patron, es decir "value" que basicamente es lo que queremos buscar
        String query_search_employee = "SELECT * FROM employees where id like";

        try {
            conn = cn.getConnection(); //obtiene una conexión a DB usando el método getConnection

            //si value está vacío, se consulta query para traer a todos los empleados
            if (value.equalsIgnoreCase("")) {
                pst = conn.prepareStatement(query); //prepareStatement para preparar la consulta
                rs = pst.executeQuery(); // ResultSet con los resultados de la DB

                // si value tiene algo, se ejecuta query_search_employee 
            } else {
                pst = conn.prepareStatement(query_search_employee);
                rs = pst.executeQuery();

            }
            while (rs.next()) { //recorre cada fila del ResultSet (rs) mientras haya datos
                Employees employee = new Employees(); //crea un nuevo obj Employees para almacenar los datos de la fila actual

                //Asigna los valos obtenidos de DB (rs) a las propiedades del objeto Employees
                employee.setId(rs.getInt("id"));
                employee.setFull_name(rs.getString("name"));
                employee.setUsername(rs.getString("userName"));
                employee.setAddress(rs.getString("address"));
                employee.setTelephone(rs.getString("phone_number"));
                employee.setEmail(rs.getString("email"));
                employee.setRol(rs.getString("role"));

                list_employees.add(employee); //agrega employee a la list_enployees
            }
        } catch (SQLException e) { //captura los errores y muestra el mensaje de error
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return list_employees; //devuelve la lista completa de los empleados obtenidos
    }

    // MODIFY EMPLOYEE
    public boolean updateEmployeQuery(Employees employee) {
        /* - este método devuelve true si la actualización fue exitosao o false si fallo.
     - recibe como parámetro un objeto Employees llamado employee, que contiene los datos nuevos que queremos guardar.
     - lanza las exepciones si algo falla.
         */

        //en esta consulda, se actualiza de la tabla employee de los campos, como name, username, etc, todo dependiendo o donde (WHERE) es dicho id
        String query = "UPDATE employees SET name = ?, userName = ?,"
                + "address = ?, phoneNumber = ?, email = ?, role = ?, update = ?"
                + " WHERE id = ?";

        Timestamp dateTime = new Timestamp(new Date().getTime());

        //se inicia un bloque try para capturar cualquier excepción 
        try {
            conn = cn.getConnection();
            pst = conn.prepareStatement(query);

            // pst.setStrng(posición, valor) -> asignar un valor de tipo String al parámetro en la posición indicada en el primer "?"
            // employee.getName() -> obtiene el nombre completo del objeto employee y lo coloca en el primer "?"
            pst.setString(1, employee.getFull_name());
            pst.setString(2, employee.getUsername());
            pst.setString(3, employee.getAddress());
            pst.setString(4, employee.getTelephone());
            pst.setString(5, employee.getEmail());
            pst.setString(6, employee.getRol());
            pst.setTimestamp(7, dateTime);
            pst.setInt(8, employee.getId());

            pst.execute(); //para que se ejecute
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "ERROR when modifying employee: " + e); //error al modificar el empleado
            return false;
        }
    }

    // ELIMINATE METHOD
    public boolean deleteEmployeeQuery(int id) {

        String query = "DELETE FORM employees WHERE id =" + id; //elimina el empleado cuyo id estamos pasando
        try {
            conn = cn.getConnection();
            pst = conn.prepareStatement(query);
            pst.execute();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "You cannot delete an employee that has a relationship to another table." + e); //No se puede eliminar un empleado que tenga una relación con otra tabla.
            return false;
        }
    }

    // Change password
    public boolean updateEmployeePassword(Employees employee){
        //String query = "UPDATE employees SET password = ? WHERE userName = '" + userName_user + "'"; //actualizar contraseña solo si el usario es el que esta en sesión
        String query = "UPDATE employees     SET password = ? WHERE userName = '"+ userName_user + "'";
        try {
            conn = cn.getConnection();
            pst = conn.prepareStatement(query);
            pst.setString(1, employee.getPassword());
            pst.executeUpdate();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Ha ocurrido un error al quere modificar el Password:"+ ""+e); //ha ocurrido un error al querer modificar la contraseña
            return false;
        }
    }

}
