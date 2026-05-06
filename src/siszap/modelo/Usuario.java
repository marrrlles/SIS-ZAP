package siszap.modelo;

import java.time.LocalDateTime;

public class Usuario {
    private int           idUsuario;
    private int           idEmpleado;
    private String        username;
    private String        password;       // hash BCrypt
    private String        rol;            // Administrador | Vendedor
    private boolean       activo;
    private int           intentosFallidos;
    private LocalDateTime bloqueadoHasta;

    // Empleado asociado (join)
    private Empleado empleado;

    public Usuario() {}

    // Getters / Setters
    public int           getIdUsuario()                      { return idUsuario; }
    public void          setIdUsuario(int id)                { this.idUsuario = id; }
    public int           getIdEmpleado()                     { return idEmpleado; }
    public void          setIdEmpleado(int id)               { this.idEmpleado = id; }
    public String        getUsername()                       { return username; }
    public void          setUsername(String u)               { this.username = u; }
    public String        getPassword()                       { return password; }
    public void          setPassword(String p)               { this.password = p; }
    public String        getRol()                            { return rol; }
    public void          setRol(String r)                    { this.rol = r; }
    public boolean       isActivo()                          { return activo; }
    public void          setActivo(boolean a)                { this.activo = a; }
    public int           getIntentosFallidos()               { return intentosFallidos; }
    public void          setIntentosFallidos(int i)          { this.intentosFallidos = i; }
    public LocalDateTime getBloqueadoHasta()                 { return bloqueadoHasta; }
    public void          setBloqueadoHasta(LocalDateTime ldt){ this.bloqueadoHasta = ldt; }
    public Empleado      getEmpleado()                       { return empleado; }
    public void          setEmpleado(Empleado e)             { this.empleado = e; }

    public boolean esBloqueado() {
        return bloqueadoHasta != null && LocalDateTime.now().isBefore(bloqueadoHasta);
    }

    public String getNombreCompletoConRol() {
        if (empleado != null) return empleado.getNombreCompleto() + " [" + rol + "]";
        return username + " [" + rol + "]";
    }

    @Override public String toString() { return username + " [" + rol + "]"; }
}
