package siszap.modelo;

public class DatoGrafica {

    private String etiqueta;
    private double valor;

    public DatoGrafica(String etiqueta, double valor) {
        this.etiqueta = etiqueta;
        this.valor = valor;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public double getValor() {
        return valor;
    }
}