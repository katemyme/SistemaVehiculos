package ni.edu.uam.Modelos;

public class Automovil extends Vehiculo {
    private int numPuertas;
    private String tipoCombustible;

    public Automovil(String marca, String modelo, int año, int velocidadMax, int numPuertas, String tipoCombustible) {
        super(marca, modelo, año, velocidadMax);
        this.numPuertas = numPuertas;
        this.tipoCombustible = tipoCombustible;
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() +
                "\nNúmero de puertas: " + numPuertas +
                "\nTipo de combustible: " + tipoCombustible;
    }
}