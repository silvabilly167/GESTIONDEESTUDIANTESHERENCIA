package gestionestudiantes;

/**
 * Clase principal que prueba la herencia entre las clases de estudiantes.
 */
public class Main {
    public static void main(String[] args) {
        double[] calificaciones1 = {8.5, 9.0, 7.5};
        double[] calificaciones2 = {9.5, 9.8, 10.0};

        EstudiantePresencial presencial = new EstudiantePresencial("Luis Pérez", "A001", calificaciones1, 12);
        EstudianteEnLinea enLinea = new EstudianteEnLinea("Ana López", "A002", calificaciones2, "Moodle");

        System.out.println("=== Estudiante Presencial ===");
        presencial.mostrarInfo();
        presencial.evaluarAsistencia();

        System.out.println();
        System.out.println("=== Estudiante En Línea ===");
        enLinea.mostrarInfo();
        enLinea.mostrarPlataforma();
    }
}
