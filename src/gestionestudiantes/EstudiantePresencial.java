package gestionestudiantes;

/**
 * Subclase que representa a un estudiante presencial.
 * Hereda de Estudiante y agrega el atributo asistencias.
 */
public class EstudiantePresencial extends Estudiante {
    private int asistencias;

    public EstudiantePresencial(String nombre, String matricula, double[] calificaciones, int asistencias) {
        super(nombre, matricula, calificaciones);
        this.asistencias = asistencias;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Asistencias: " + asistencias);
    }

    public void evaluarAsistencia() {
        if (asistencias >= 10) {
            System.out.println("Asistencia completa");
        } else {
            System.out.println("Debe mejorar su asistencia");
        }
    }
}
