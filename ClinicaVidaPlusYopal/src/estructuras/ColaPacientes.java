package estructuras;

import modelo.Paciente;

/**
 * ColaPacientes
 * Implementación de una Cola (FIFO) usando lista enlazada simple.
 * FIFO significa: First In First Out
 * Es decir: el primero que entra es el primero que sale.
 */
public class ColaPacientes {

    // Primer paciente de la cola
    private NodoPaciente frente;

    // Último paciente de la cola
    private NodoPaciente ultimo;

    // Número de pacientes en la cola
    private int tamanio;

    /**
     * Método enqueue
     * Sirve para agregar un paciente al final de la cola.
     * @param p paciente que se agregará
     */
    public void enqueue(Paciente p) {

        NodoPaciente nuevo = new NodoPaciente(p);

        // Si la cola está vacía, el frente y el último serán el mismo nodo
        if (isEmpty()) {
            frente = nuevo;
            ultimo = nuevo;
        } else {
            // El último nodo apunta al nuevo nodo
            ultimo.siguiente = nuevo;

            // Actualizamos el último nodo
            ultimo = nuevo;
        }

        tamanio++;
    }

    /**
     * Método dequeue
     * Sirve para atender al paciente que está al frente de la cola.
     * @return paciente atendido
     */
    public Paciente dequeue() {

        if (isEmpty()) {
            System.out.println("La cola está vacía");
            return null;
        }

        // Guardamos el paciente que será atendido
        Paciente atendido = frente.dato;

        // Movemos el frente al siguiente nodo
        frente = frente.siguiente;

        tamanio--;

        return atendido;
    }

    /**
     * Método peek
     * Permite ver el primer paciente sin eliminarlo.
     */
    public Paciente peek() {
        if (isEmpty()) return null;
        return frente.dato;
    }

    /**
     * Verifica si la cola está vacía.
     */
    public boolean isEmpty() {
        return frente == null;
    }

    /**
     * Retorna el tamaño de la cola
     */
    public int tamanio() {
        return tamanio;
    }

    /**
     * Recorre toda la cola e imprime los pacientes.
     */
    public void mostrarCola() {

        NodoPaciente actual = frente;

        System.out.println("\nEstado actual de la cola:");

        while (actual != null) {
            System.out.println(actual.dato);
            actual = actual.siguiente;
        }
    }

    /*
     ANÁLISIS DE COMPLEJIDAD

     enqueue() -> O(1)
     Porque siempre insertamos al final de la cola usando el puntero "ultimo",
     sin recorrer la lista.

     dequeue() -> O(1)
     Porque simplemente movemos el puntero "frente" al siguiente nodo.

     Esto hace que la cola sea muy eficiente para gestionar turnos.
     */
}