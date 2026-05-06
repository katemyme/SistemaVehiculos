package ni.edu.uam.Modelos;

import javax.swing.*;

public class Vehiculo {
    private String marca;
    private String modelo;
    private int año;
    private int velocidadMax;

    public Vehiculo() {}

    public Vehiculo(String marca, String modelo, int año, int velocidadMax) {
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.velocidadMax = velocidadMax;
    }


    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public int getAño() { return año; }
    public void setAño(int año) { this.año = año; }
    public int getVelocidadMax() { return velocidadMax; }
    public void setVelocidadMax(int velocidadMax) { this.velocidadMax = velocidadMax; }

    public void encender() {
        JOptionPane.showMessageDialog(null, "BRUMM..\nEl vehículo " + marca + " ha encendido.");
    }

    public void apagar() {
        JOptionPane.showMessageDialog(null, "El vehículo " + marca + " se ha apagado.");
    }

    public String mostrarInformacion() {
        return "Marca: " + marca + "\nModelo: " + modelo + "\nAño: " + año + "\nVelocidad Máx: " + velocidadMax + " km/h";
    }
}