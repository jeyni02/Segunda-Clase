package run;
import models.Student;
import javax.swing.*;
public class Main {
    public static void main(String[] args) {
        Student student = new Student();

        student.name = "Heyling Orozco";
        student.registration = "2025A008";
        student.age = 17;
        student.career = "Medicina";
        student.semester = 1;
        student.group = 8;
        student.average = 97;
        student.scholarship = true;

        // Mostrar información
        System.out.println(student.mostrarDatos());

        JOptionPane.showMessageDialog(null, student.mostrarDatos());

        // Verificar si aprobó
        System.out.println(student.aprobado());
        JOptionPane.showMessageDialog(null, student.aprobado());

    }
}
