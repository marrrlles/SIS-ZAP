package siszap.modelo;

public class Categoria {
    private int    idCategoria;
    private String nombreCategoria;
    private String descripcion;

    public Categoria() {}
    public Categoria(int id, String nombre, String desc) {
        this.idCategoria     = id;
        this.nombreCategoria = nombre;
        this.descripcion     = desc;
    }

    public int    getIdCategoria()              { return idCategoria; }
    public void   setIdCategoria(int id)        { this.idCategoria = id; }
    public String getNombreCategoria()          { return nombreCategoria; }
    public void   setNombreCategoria(String n)  { this.nombreCategoria = n; }
    public String getDescripcion()              { return descripcion; }
    public void   setDescripcion(String d)      { this.descripcion = d; }

    @Override public String toString() { return nombreCategoria; }
}
