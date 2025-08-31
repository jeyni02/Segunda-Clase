package run;

import models.Coche;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        //Crear un objeto de la clase Coche
        Coche coche = new Coche();

        //Asignar valores a los atributos
        coche.marca = "Honda";
        coche.modelo = "Civic Sedan";
        coche.color = "Azul";
        coche.combustible = "Gasolina";
        coche.anio = 1972;
        coche.precio = 24595.00f;

        //Mostrar en consola
        System.out.println(coche.mostrarDatos());

        //Mostrar en ventana
        JOptionPane.showMessageDialog(null, coche.mostrarDatos());

    }
}
