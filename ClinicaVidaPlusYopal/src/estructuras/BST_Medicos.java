package estructuras;

import modelo.Medico;

/**
 * Árbol Binario de Búsqueda para almacenar médicos.
 */
public class BST_Medicos {

    private NodoMedico raiz;

    public void insertar(Medico m) {
        raiz = insertarRec(raiz, m);
    }

    private NodoMedico insertarRec(NodoMedico nodo, Medico m) {

        if (nodo == null) {
            return new NodoMedico(m);
        }

        if (m.codigo < nodo.dato.codigo) {
            nodo.izq = insertarRec(nodo.izq, m);
        } else {
            nodo.der = insertarRec(nodo.der, m);
        }

        return nodo;
    }

    public Medico buscar(int codigo) {
        return buscarRec(raiz, codigo);
    }

    private Medico buscarRec(NodoMedico nodo, int codigo) {

        if (nodo == null) return null;

        if (codigo == nodo.dato.codigo)
            return nodo.dato;

        if (codigo < nodo.dato.codigo)
            return buscarRec(nodo.izq, codigo);

        return buscarRec(nodo.der, codigo);
    }

    public void inOrden() {
        inOrdenRec(raiz);
    }

    private void inOrdenRec(NodoMedico nodo) {

        if (nodo != null) {
            inOrdenRec(nodo.izq);
            System.out.println(nodo.dato);
            inOrdenRec(nodo.der);
        }
    }

    public int altura() {
        return alturaRec(raiz);
    }

    private int alturaRec(NodoMedico nodo) {

        if (nodo == null)
            return -1;

        return 1 + Math.max(alturaRec(nodo.izq), alturaRec(nodo.der));
    }

    /*
     COMPLEJIDAD

     En un BST balanceado:
     insertar() = O(log n)
     buscar() = O(log n)

     En el peor caso (árbol degenerado):
     insertar() = O(n)
     buscar() = O(n)

     Esto ocurre si los códigos se insertan en orden ascendente,
     porque el árbol se convierte prácticamente en una lista enlazada.
     */
}