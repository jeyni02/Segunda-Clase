package run;

import models.Book;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        //Crear un objeto de la clase Book
        Book book = new Book();

        //Asignar valores a los atributos
        book.title = "H de Harry";
        book.author = "Darlis Stefany";
        book.genero = "Romance";
        book.languaje = "Español";
        book.numOfPages = 744;
        book.aniopublicacion = 2016;

        //Mostrar en consola
        System.out.println(book.mostrarDatos());

        //Mostrar en ventana
        JOptionPane.showMessageDialog(null, book.mostrarDatos());
    }
}
