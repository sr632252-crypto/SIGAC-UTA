package estructuras;

/**
 * Arbol general (n-ario). Se usa para la jerarquia
 * Universidad -> Facultad -> Carrera -> Estudiantes.
 * Las claves no se repiten en todo el arbol (se comparan sin importar mayusculas).
 */
public class ArbolGeneral {

    private final NodoGeneral raiz;

    public ArbolGeneral(String clave, String tipo, String descripcion) {
        if (clave == null || clave.trim().isEmpty()) {
            throw new IllegalArgumentException("La raiz necesita una clave");
        }
        raiz = new NodoGeneral(clave.trim(), tipo, descripcion);
    }

    public NodoGeneral getRaiz() {
        return raiz;
    }

    // O(n): recorrido en preorden hasta encontrar la clave
    public NodoGeneral buscar(String clave) {
        if (clave == null) {
            return null;
        }
        return buscar(raiz, clave.trim());
    }

    private NodoGeneral buscar(NodoGeneral nodo, String clave) {
        if (nodo.getClave().equalsIgnoreCase(clave)) {
            return nodo;
        }
        for (NodoGeneral hijo : nodo.getHijos()) {
            NodoGeneral encontrado = buscar(hijo, clave);
            if (encontrado != null) {
                return encontrado;
            }
        }
        return null;
    }

    // O(n) por la busqueda del padre y la verificacion de duplicados
    public NodoGeneral agregar(String clavePadre, String clave, String tipo, String descripcion) {
        if (clave == null || clave.trim().isEmpty()) {
            throw new IllegalArgumentException("La clave del nodo no puede estar vacia");
        }
        NodoGeneral padre = buscar(clavePadre);
        if (padre == null) {
            throw new IllegalArgumentException("No existe el nodo padre: " + clavePadre);
        }
        if (buscar(clave) != null) {
            throw new IllegalArgumentException("Ya existe un nodo con la clave: " + clave.trim());
        }
        NodoGeneral nuevo = new NodoGeneral(clave.trim(), tipo, descripcion);
        nuevo.setPadre(padre);
        padre.getHijos().agregarAlFinal(nuevo);
        return nuevo;
    }

    // O(n): elimina el nodo y todo su subarbol
    public void eliminar(String clave) {
        NodoGeneral nodo = buscar(clave);
        if (nodo == null) {
            throw new IllegalArgumentException("No existe el nodo: " + clave);
        }
        if (nodo == raiz) {
            throw new IllegalArgumentException("No se puede eliminar la raiz del arbol");
        }
        nodo.getPadre().getHijos().eliminar(nodo);
        nodo.setPadre(null);
    }

    // O(n): cambia un nodo de padre (por ejemplo, estudiante que cambia de carrera)
    public void mover(String clave, String claveNuevoPadre) {
        NodoGeneral nodo = buscar(clave);
        NodoGeneral nuevoPadre = buscar(claveNuevoPadre);
        if (nodo == null || nuevoPadre == null) {
            throw new IllegalArgumentException("No existe el nodo o el nuevo padre");
        }
        if (nodo == raiz) {
            throw new IllegalArgumentException("No se puede mover la raiz");
        }
        nodo.getPadre().getHijos().eliminar(nodo);
        nuevoPadre.getHijos().agregarAlFinal(nodo);
        nodo.setPadre(nuevoPadre);
    }

    // Camino desde la raiz hasta el nodo, ejemplo: UTA > FISEI > Software > 50
    public String camino(String clave) {
        NodoGeneral nodo = buscar(clave);
        if (nodo == null) {
            throw new IllegalArgumentException("No existe el nodo: " + clave);
        }
        String texto = nodo.getClave();
        NodoGeneral actual = nodo.getPadre();
        while (actual != null) {
            texto = actual.getClave() + " > " + texto;
            actual = actual.getPadre();
        }
        return texto;
    }

    // Altura: un arbol con solo la raiz tiene altura 1
    public int altura() {
        return altura(raiz);
    }

    private int altura(NodoGeneral nodo) {
        int mayor = 0;
        for (NodoGeneral hijo : nodo.getHijos()) {
            int h = altura(hijo);
            if (h > mayor) {
                mayor = h;
            }
        }
        return mayor + 1;
    }

    public int contarNodos() {
        return contarNodos(raiz);
    }

    private int contarNodos(NodoGeneral nodo) {
        int total = 1;
        for (NodoGeneral hijo : nodo.getHijos()) {
            total += contarNodos(hijo);
        }
        return total;
    }

    // Devuelve los nodos de un tipo (por ejemplo todas las carreras)
    public ListaEnlazada<NodoGeneral> nodosDeTipo(String tipo) {
        ListaEnlazada<NodoGeneral> resultado = new ListaEnlazada<>();
        nodosDeTipo(raiz, tipo, resultado);
        return resultado;
    }

    private void nodosDeTipo(NodoGeneral nodo, String tipo, ListaEnlazada<NodoGeneral> resultado) {
        if (nodo.getTipo().equalsIgnoreCase(tipo)) {
            resultado.agregarAlFinal(nodo);
        }
        for (NodoGeneral hijo : nodo.getHijos()) {
            nodosDeTipo(hijo, tipo, resultado);
        }
    }

    // Muestra el arbol con sangria (recorrido en preorden)
    public String mostrar() {
        StringBuilder sb = new StringBuilder();
        mostrar(raiz, 0, sb);
        return sb.toString();
    }

    private void mostrar(NodoGeneral nodo, int nivel, StringBuilder sb) {
        for (int i = 0; i < nivel; i++) {
            sb.append("    ");
        }
        sb.append(nivel == 0 ? "" : "|-- ").append(nodo).append("\n");
        for (NodoGeneral hijo : nodo.getHijos()) {
            mostrar(hijo, nivel + 1, sb);
        }
    }
}
