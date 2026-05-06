package ni.edu.uam;

import ni.edu.uam.Modelos.*;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        Automovil miAuto = new Automovil("Toyota", "Corolla", 2022, 180, 4, "Gasolina");
        Motocicleta miMoto = new Motocicleta("Yamaha", "R1", 2023, 299, 1000, "Deportiva");
        Camion miCamion = new Camion("Volvo", "FH16", 2021, 120, 25.5, 6);


        Vehiculo[] flota = {miAuto, miMoto, miCamion};

        for (Vehiculo v : flota) {
            v.encender();
            JOptionPane.showMessageDialog(null, v.mostrarInformacion());
            v.apagar();
        }
    }
}