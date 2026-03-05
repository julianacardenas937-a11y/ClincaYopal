package modelo;

/**
 * Clase Medico
 * Representa a un médico de la clínica.
 * Los médicos se almacenarán dentro del árbol binario de búsqueda (BST).
 */
public class Medico {

    // Código único del médico (clave del árbol)
    public int codigo;

    // Nombre del médico
    public String nombre;

    // Especialidad médica
    public String especialidad;

    // Turno de trabajo
    public String turno;

    // Número de pacientes que ha atendido
    public int pacientesAtendidos;

    /**
     * Constructor de la clase Medico
     */
    public Medico(int codigo, String nombre, String especialidad, String turno, int pacientesAtendidos) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.turno = turno;
        this.pacientesAtendidos = pacientesAtendidos;
    }

    @Override
    public String toString() {
        return "Medico{" +
                "codigo=" + codigo +
                ", nombre='" + nombre + '\'' +
                ", especialidad='" + especialidad + '\'' +
                ", turno='" + turno + '\'' +
                ", pacientesAtendidos=" + pacientesAtendidos +
                '}';
    }
}