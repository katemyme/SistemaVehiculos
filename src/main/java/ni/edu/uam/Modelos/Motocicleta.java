package ni.edu.uam.Modelos;

public class Motocicleta extends Vehiculo {
    private int cilindrada;
    private String tipo; // deportiva, urbana, etc.

    public Motocicleta(String marca, String modelo, int año, int velocidadMax, int cilindrada, String tipo) {
        super(marca, modelo, año, velocidadMax);
        this.cilindrada = cilindrada;
        this.tipo = tipo;
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() +
                "\nCilindrada: " + cilindrada + "cc" +
                "\nTipo: " + tipo;
    }
}