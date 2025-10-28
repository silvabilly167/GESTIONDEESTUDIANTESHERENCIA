package gestionestudiantes;

/**
 * Subclase que representa a un estudiante en línea.
 * Hereda de Estudiante y agrega el atributo plataforma.
 */
public class EstudianteEnLinea extends Estudiante {
    private String plataforma;

    public EstudianteEnLinea(String nombre, String matricula, double[] calificaciones, String plataforma) {
        super(nombre, matricula, calificaciones);
        this.plataforma = plataforma;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Plataforma: " + plataforma);
    }

    public void mostrarPlataforma() {
        System.out.println(nombre + " usa la plataforma " + plataforma);
    }
}
