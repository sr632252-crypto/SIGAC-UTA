package estructuras;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Lista simplemente enlazada con referencia al primer y ultimo nodo.
 * Implementa Iterable solo para poder usarla en un for-each.
 */
public class ListaEnlazada<T> implements Iterable<T> {

    private Nodo<T> cabeza;
    private Nodo<T> ultimo;
    private int tamanio;

    // O(1)
    public void agregarAlFinal(T dato) {
        validarDato(dato);
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            ultimo.siguiente = nuevo;
        }
        ultimo = nuevo;
        tamanio++;
    }

    // O(1)
    public void agregarAlInicio(T dato) {
        validarDato(dato);
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        if (ultimo == null) {
            ultimo = nuevo;
        }
        tamanio++;
    }

    // O(n)
    public T obtener(int indice) {
        if (indice < 0 || indice >= tamanio) {
            throw new IndexOutOfBoundsException("Indice fuera de rango: " + indice + " (tamanio " + tamanio + ")");
        }
        Nodo<T> actual = cabeza;
        for (int i = 0; i < indice; i++) {
            actual = actual.siguiente;
        }
        return actual.dato;
    }

    // O(1)
    public T primero() {
        if (cabeza == null) {
            throw new IllegalStateException("La lista esta vacia");
        }
        return cabeza.dato;
    }

    // O(n)
    public boolean contiene(T dato) {
        Nodo<T> actual = cabeza;
        while (actual != null) {
            if (actual.dato.equals(dato)) {
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    // O(n): elimina la primera coincidencia (usa equals)
    public boolean eliminar(T dato) {
        if (dato == null || cabeza == null) {
            return false;
        }
        if (cabeza.dato.equals(dato)) {
            cabeza = cabeza.siguiente;
            if (cabeza == null) {
                ultimo = null;
            }
            tamanio--;
            return true;
        }
        Nodo<T> anterior = cabeza;
        while (anterior.siguiente != null) {
            if (anterior.siguiente.dato.equals(dato)) {
                if (anterior.siguiente == ultimo) {
                    ultimo = anterior;
                }
                anterior.siguiente = anterior.siguiente.siguiente;
                tamanio--;
                return true;
            }
            anterior = anterior.siguiente;
        }
        return false;
    }

    // O(n)
    public T eliminarEn(int indice) {
        T dato = obtener(indice);
        if (indice == 0) {
            cabeza = cabeza.siguiente;
            if (cabeza == null) {
                ultimo = null;
            }
        } else {
            Nodo<T> anterior = cabeza;
            for (int i = 0; i < indice - 1; i++) {
                anterior = anterior.siguiente;
            }
            if (anterior.siguiente == ultimo) {
                ultimo = anterior;
            }
            anterior.siguiente = anterior.siguiente.siguiente;
        }
        tamanio--;
        return dato;
    }

    public int tamanio() {
        return tamanio;
    }

    public boolean estaVacia() {
        return tamanio == 0;
    }

    public void limpiar() {
        cabeza = null;
        ultimo = null;
        tamanio = 0;
    }

    private void validarDato(T dato) {
        if (dato == null) {
            throw new IllegalArgumentException("No se puede agregar un elemento nulo a la lista");
        }
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Nodo<T> actual = cabeza;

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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Nodo<T> actual = cabeza;
        while (actual != null) {
            sb.append(actual.dato);
            if (actual.siguiente != null) {
                sb.append(", ");
            }
            actual = actual.siguiente;
        }
        return sb.append("]").toString();
    }
}
