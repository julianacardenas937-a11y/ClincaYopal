package estructuras;

import modelo.Medico;

/**
 * NodoMedico
 * Representa cada nodo dentro del árbol binario de búsqueda.
 */
public class NodoMedico {

    // Dato que almacena el nodo
    public Medico dato;

    // Hijo izquierdo
    public NodoMedico izq;

    // Hijo derecho
    public NodoMedico der;

    /**
     * Constructor del nodo
     */
    public NodoMedico(Medico dato) {
        this.dato = dato;
        this.izq = null;
        this.der = null;
    }
}