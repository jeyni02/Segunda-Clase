package run;

import models.Student;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        System.out.println("Sesion 2, Miercoles, 27 de agosto"); //variables primitivas
        int numero = 0;
        int Numero = 1;
        int numer0 = 3;
        System.out.println(""+numero);
        System.out.println(""+Numero);
        System.out.println(""+numer0);
        float salario = 25000.00f;
        System.out.println(""+salario);
        double promedio = salario*0.5;
        System.out.println(""+promedio);
        String carrera = "Ingenieria en Sistemas de la Informacion";
        JOptionPane.showMessageDialog(null,carrera);


        Student student = new Student("Jeyni","Orozco","Sistemas",100);
        JOptionPane.showMessageDialog(null,student);

    }
}


