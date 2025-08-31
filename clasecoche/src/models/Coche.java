package models;

public class Coche {
    //Atributos del coche
    public String marca;
    public String modelo;
    public String color;
    public String combustible;
    public int anio;
    public double precio;

    //Metodo para mostrar los datos
    public String mostrarDatos(){
        return "Marca: " + marca +
               "\nModelo: " + modelo +
               "\nColor: " + color +
                "\nCombustible: " + combustible +
                "\nAño: " + anio +
                "\nPrecio: " + precio;


    }
}
