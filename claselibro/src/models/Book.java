package models;

public class Book {
    //Atributos
    public String title;
    public String author;
    public String genero;
    public String languaje;
    public int numOfPages;
    public int aniopublicacion;

    //Metodo para mostrar los datos
    public String mostrarDatos() {
        return "Título: " + title +
                "\nAutor: " + author +
                "\nGénero: " + genero +
                "\nIdioma: " + languaje +
                "\nNúmero de páginas: " + numOfPages +
                "\nAño de publicación: " + aniopublicacion;
    }
}
