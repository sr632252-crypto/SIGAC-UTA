package estructuras;

/**
 * Nodo simple usado por la lista enlazada, la pila y la cola.
 */
class Nodo<T> {

    T dato;
    Nodo<T> siguiente;

    Nodo(T dato) {
        this.dato = dato;
    }
}
