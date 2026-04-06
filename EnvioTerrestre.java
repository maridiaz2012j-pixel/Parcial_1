package modelos;

public class EnvioTerrestre extends Envio {

    public EnvioTerrestre(String cliente, String codigo, double peso, double distancia) {
        super(cliente, codigo, peso, distancia);
    }

    @Override
    public double calcularCosto() {
        return (distancia * 1500) + (peso * 2000);
    }
}