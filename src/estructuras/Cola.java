package estructuras;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Cola FIFO con nodos enlazados. Se inserta por el final y se atiende por el frente.
 */
public class Cola<T> implements Iterable<T> {

    private Nodo<T> frente;
    private Nodo<T> fin;
    private int tamanio;

    // O(1)
    public void encolar(T dato) {
        if (dato == null) {
            throw new IllegalArgumentException("No se puede encolar un elemento nulo");
        }
        Nodo<T> nuevo = new Nodo<>(dato);
        if (fin == null) {
            frente = nuevo;
        } else {
            fin.siguiente = nuevo;
        }
        fin = nuevo;
        tamanio++;
    }

    // O(1)
    public T desencolar() {
        if (frente == null) {
            throw new IllegalStateException("La cola esta vacia");
        }
        T dato = frente.dato;
        frente = frente.siguiente;
        if (frente == null) {
            fin = null;
        }
        tamanio--;
        return dato;
    }

    // O(1)
    public T verFrente() {
        if (frente == null) {
            throw new IllegalStateException("La cola esta vacia");
        }
        return frente.dato;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int tamanio() {
        return tamanio;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Nodo<T> actual = frente;

            @Override
            public boolean hasNext() {
                return actual != null;
            }

            @Override
            public T next() {
                if (actual == null) {
                    throw new NoSuchElementException();
                }
                T dato = actual.dato;
                actual = actual.siguiente;
                return dato;
            }
        };
    }
}
