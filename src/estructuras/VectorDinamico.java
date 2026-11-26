package estructuras;

/**
 * Vector hecho con un arreglo que duplica su capacidad cuando se llena.
 */
public class VectorDinamico<T> {

    private Object[] datos;
    private int tamanio;

    public VectorDinamico() {
        this(10);
    }

    public VectorDinamico(int capacidadInicial) {
        if (capacidadInicial <= 0) {
            throw new IllegalArgumentException("La capacidad inicial debe ser mayor a 0");
        }
        datos = new Object[capacidadInicial];
    }

    // O(1) amortizado: solo cuando se llena se copia todo (O(n))
    public void agregar(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("No se puede agregar un elemento nulo al vector");
        }
        if (tamanio == datos.length) {
            crecer();
        }
        datos[tamanio] = elemento;
        tamanio++;
    }

    private void crecer() {
        Object[] nuevo = new Object[datos.length * 2];
        for (int i = 0; i < tamanio; i++) {
            nuevo[i] = datos[i];
        }
        datos = nuevo;
    }

    // O(1)
    @SuppressWarnings("unchecked")
    public T obtener(int indice) {
        validarIndice(indice);
        return (T) datos[indice];
    }

    // O(1)
    public void reemplazar(int indice, T elemento) {
        validarIndice(indice);
        if (elemento == null) {
            throw new IllegalArgumentException("No se puede guardar un elemento nulo en el vector");
        }
        datos[indice] = elemento;
    }

    // O(n): se recorren los elementos una posicion a la izquierda
    public T eliminarEn(int indice) {
        validarIndice(indice);
        T eliminado = obtener(indice);
        for (int i = indice; i < tamanio - 1; i++) {
            datos[i] = datos[i + 1];
        }
        tamanio--;
        datos[tamanio] = null;
        return eliminado;
    }

    public int tamanio() {
        return tamanio;
    }

    public int capacidad() {
        return datos.length;
    }

    public boolean estaVacio() {
        return tamanio == 0;
    }

    public void limpiar() {
        for (int i = 0; i < tamanio; i++) {
            datos[i] = null;
        }
        tamanio = 0;
    }

    private void validarIndice(int indice) {
        if (indice < 0 || indice >= tamanio) {
            throw new IndexOutOfBoundsException("Indice fuera de rango: " + indice + " (tamanio " + tamanio + ")");
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < tamanio; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(datos[i]);
        }
        return sb.append("]").toString();
    }
}
