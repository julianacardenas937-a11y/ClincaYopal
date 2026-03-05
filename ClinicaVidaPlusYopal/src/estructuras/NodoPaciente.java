package estructuras;

import modelo.Paciente;

/**
 * NodoPaciente
 * Representa un nodo dentro de la lista enlazada que se usará para la cola.
 */
public class NodoPaciente {

    // Dato que almacena el nodo
    public Paciente dato;

    // Referencia al siguiente nodo de la lista
    public NodoPaciente siguiente;

    /**
     * Constructor del nodo
     * @param dato paciente que se almacenará en el nodo
     */
    public NodoPaciente(Paciente dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}