package estructuras;

import modelo.Diagnostico;

/**
 * NodoDiagnostico
 * Nodo que se utiliza para implementar la pila del historial clínico.
 */
public class NodoDiagnostico {

    // Diagnóstico almacenado
    public Diagnostico dato;

    // Referencia al siguiente nodo
    public NodoDiagnostico siguiente;

    /**
     * Constructor del nodo
     */
    public NodoDiagnostico(Diagnostico dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}