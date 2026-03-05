package modelo;

/**
 * Clase Paciente
 * Representa a un paciente que llega al área de urgencias de la clínica.
 * Cada paciente tiene información básica que permite identificarlo y
 * registrar su motivo de consulta.
 */
public class Paciente {

    // Documento de identidad del paciente
    public String documento;

    // Nombre completo del paciente
    public String nombre;

    // Fecha en la que el paciente ingresó a urgencias
    public String fechaIngreso;

    // Nivel de triage (1 = muy urgente, 5 = menos urgente)
    public int triage;

    // Motivo por el cual el paciente acude a urgencias
    public String motivo;

    /**
     * Constructor de la clase Paciente
     * Se utiliza para crear un nuevo paciente con todos sus datos.
     */
    public Paciente(String documento, String nombre, String fechaIngreso, int triage, String motivo) {
        this.documento = documento;
        this.nombre = nombre;
        this.fechaIngreso = fechaIngreso;
        this.triage = triage;
        this.motivo = motivo;
    }

    /**
     * Método toString
     * Sirve para imprimir fácilmente los datos del paciente en consola.
     */
    @Override
    public String toString() {
        return "Paciente: " + nombre +
                " | Documento: " + documento +
                " | Triage: " + triage +
                " | Motivo: " + motivo;
    }
}