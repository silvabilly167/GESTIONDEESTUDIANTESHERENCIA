package gestionestudiantes;

/**
 * Clase base que representa a un estudiante.
 * Contiene atributos comunes y métodos que serán heredados.
 */
public class Estudiante {
    protected String nombre;
    protected String matricula;
    protected double[] calificaciones;

    public Estudiante(String nombre, String matricula, double[] calificaciones) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.calificaciones = calificaciones;
    }

    public double calcularPromedio() {
        double suma = 0;
        for (double c : calificaciones) {
            suma += c;
        }
        return suma / calificaciones.length;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Promedio: " + calcularPromedio());
    }
}
