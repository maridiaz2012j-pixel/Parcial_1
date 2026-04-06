package modelos;

public class Envio {
    protected String cliente;
    protected String codigo;
    protected double peso;
    protected double distancia;

    public Envio(String cliente, String codigo, double peso, double distancia) {
        this.cliente = cliente;
        this.codigo = codigo;
        this.peso = peso;
        this.distancia = distancia;
    }

    public double calcularCosto() {
        return 0;
    }

    public String getCodigo() {
        return codigo;
    }

    public Object[] toArray() {
        return new Object[]{cliente, codigo, peso, distancia, calcularCosto()};
    }
}