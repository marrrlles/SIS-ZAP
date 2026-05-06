package siszap.modelo;

public class Empleado {
    private int    idEmpleado;
    private String nombre;
    private String apellidos;
    private String telefono;
    private String correo;
    private String puesto;

    public Empleado() {}

    public Empleado(int idEmpleado, String nombre, String apellidos,
                    String telefono, String correo, String puesto) {
        this.idEmpleado = idEmpleado;
        this.nombre     = nombre;
        this.apellidos  = apellidos;
        this.telefono   = telefono;
        this.correo     = correo;
        this.puesto     = puesto;
    }

    // Getters / Setters
    public int    getIdEmpleado()           { return idEmpleado; }
    public void   setIdEmpleado(int id)     { this.idEmpleado = id; }
    public String getNombre()               { return nombre; }
    public void   setNombre(String n)       { this.nombre = n; }
    public String getApellidos()            { return apellidos; }
    public void   setApellidos(String a)    { this.apellidos = a; }
    public String getTelefono()             { return telefono; }
    public void   setTelefono(String t)     { this.telefono = t; }
    public String getCorreo()               { return correo; }
    public void   setCorreo(String c)       { this.correo = c; }
    public String getPuesto()               { return puesto; }
    public void   setPuesto(String p)       { this.puesto = p; }

    public String getNombreCompleto() { return nombre + " " + apellidos; }

    @Override public String toString() { return getNombreCompleto(); }
}
