package estructuras;

import modelo.Diagnostico;

/**
 * PilaHistorial
 * Implementa una pila (LIFO).
 * LIFO significa: Last In First Out.
 * El último diagnóstico registrado es el primero en consultarse.
 */
public class PilaHistorial {

    private NodoDiagnostico tope;
    private int tamanio;

    /**
     * push
     * Agrega un diagnóstico a la pila.
     */
    public void push(Diagnostico d) {

        NodoDiagnostico nuevo = new NodoDiagnostico(d);

        nuevo.siguiente = tope;

        tope = nuevo;

        tamanio++;
    }

    /**
     * pop
     * Elimina el diagnóstico más reciente.
     */
    public Diagnostico pop() {

        if (isEmpty()) {
            System.out.println("Historial vacío");
            return null;
        }

        Diagnostico eliminado = tope.dato;

        tope = tope.siguiente;

        tamanio--;

        return eliminado;
    }

    /**
     * peek
     * Consulta el diagnóstico más reciente sin eliminarlo.
     */
    public Diagnostico peek() {
        if (isEmpty()) return null;
        return tope.dato;
    }

    public boolean isEmpty() {
        return tope == null;
    }

    public void mostrarHistorial() {

        NodoDiagnostico actual = tope;

        while (actual != null) {
            System.out.println(actual.dato);
            actual = actual.siguiente;
        }
    }

    /*
     ¿Por qué usar una pila para historial clínico?

     Porque el diagnóstico más reciente es el que normalmente
     necesita consultarse primero.

     Una pila permite acceder rápidamente al último registro
     sin recorrer todo el historial.

     En cambio una cola mostraría primero el diagnóstico más antiguo.
     */
}