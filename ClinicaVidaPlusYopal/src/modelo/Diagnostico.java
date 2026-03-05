package modelo;

/**
 * Clase Diagnostico
 * Representa un registro del historial clínico de un paciente.
 */
public class Diagnostico {

    public String fecha;
    public String diagnostico;
    public String medicamento;
    public String medico;

    public Diagnostico(String fecha, String diagnostico, String medicamento, String medico) {
        this.fecha = fecha;
        this.diagnostico = diagnostico;
        this.medicamento = medicamento;
        this.medico = medico;
    }

    @Override
    public String toString() {
        return fecha + " | " + diagnostico + " | Medicamento: " + medicamento + " | Médico: " + medico;
    }
}