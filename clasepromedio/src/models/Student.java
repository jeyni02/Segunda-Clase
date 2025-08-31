package models;

public class Student {
    public String name;
    public String registration;
    public int age;
    public String career;
    public int semester;
    public int group;
    public double average;
    public boolean scholarship;

    // Método para verificar si aprueba
    public String aprobado() {
        if (average >= 70) {
            return name + " ha aprobado con un promedio de " + average;
        } else {
            return name + " no aprobó. Promedio: " + average;
        }
    }

    // Método para mostrar información completa
    public String mostrarDatos() {
        return "Nombre: " + name +
                "\nMatrícula: " + registration +
                "\nEdad: " + age +
                "\nCarrera: " + career +
                "\nSemestre: " + semester +
                "\nGrupo: " + group +
                "\nPromedio: " + average +
                "\nBecado: " + (scholarship ? "Sí" : "No");
    }
}
