package estructuras;

/**
 * Pila LIFO con nodos enlazados. El ultimo en entrar es el primero en salir.
 */
public class Pila<T> {

    private Nodo<T> cima;
    private int tamanio;

    // O(1)
    public void apilar(T dato) {
        if (dato == null) {
            throw new IllegalArgumentException("No se puede apilar un elemento nulo");
        }
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.siguiente = cima;
        cima = nuevo;
        tamanio++;
    }

    // O(1)
    public T desapilar() {
        if (cima == null) {
            throw new IllegalStateException("La pila esta vacia");
        }
        T dato = cima.dato;
        cima = cima.siguiente;
        tamanio--;
        return dato;
    }

    // O(1)
    public T verCima() {
        if (cima == null) {
            throw new IllegalStateException("La pila esta vacia");
        }
        return cima.dato;
    }

    // O(n): posicion 0 es la cima. Sirve para ver las ultimas operaciones sin sacarlas
    public T verDesdeCima(int posicion) {
        if (posicion < 0 || posicion >= tamanio) {
            throw new IndexOutOfBoundsException("Posicion fuera de rango: " + posicion);
        }
        Nodo<T> actual = cima;
        for (int i = 0; i < posicion; i++) {
            actual = actual.siguiente;
        }
        return actual.dato;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public int tamanio() {
        return tamanio;
    }
}
