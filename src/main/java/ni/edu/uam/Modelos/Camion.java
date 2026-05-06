package ni.edu.uam.Modelos;

public class Camion extends Vehiculo {
    private double capacidadCarga; // en toneladas
    private int numEjes;

    public Camion(String marca, String modelo, int año, int velocidadMax, double capacidadCarga, int numEjes) {
        super(marca, modelo, año, velocidadMax);
        this.capacidadCarga = capacidadCarga;
        this.numEjes = numEjes;
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() +
                "\nCapacidad de carga: " + capacidadCarga + " Tons" +
                "\nNúmero de ejes: " + numEjes;
    }
}