package estructuras;

import modelo.Estudiante;

/**
 * Arbol binario de busqueda (ABB) ordenado por matricula.
 *
 * Reglas:
 * - Menores a la izquierda, mayores a la derecha.
 * - No se aceptan matriculas repetidas.
 * - Politica de eliminacion con dos hijos: se reemplaza por el SUCESOR inorden
 *   (el menor del subarbol derecho) y luego se elimina ese sucesor.
 */
public class ArbolBinarioBusqueda {

    private NodoABB raiz;
    private int tamanio;
    private int ultimasComparaciones;

    // O(h): h es la altura. Promedio O(log n), peor caso O(n) si el arbol se degenera
    public void insertar(Estudiante estudiante) {
        if (estudiante == null) {
            throw new IllegalArgumentException("No se puede insertar un estudiante nulo en el ABB");
        }
        raiz = insertar(raiz, estudiante);
        tamanio++;
    }

    private NodoABB insertar(NodoABB nodo, Estudiante estudiante) {
        if (nodo == null) {
            return new NodoABB(estudiante);
        }
        int clave = estudiante.getMatricula();
        if (clave < nodo.clave()) {
            nodo.izquierdo = insertar(nodo.izquierdo, estudiante);
        } else if (clave > nodo.clave()) {
            nodo.derecho = insertar(nodo.derecho, estudiante);
        } else {
            throw new IllegalArgumentException("La matricula " + clave + " ya existe en el ABB");
        }
        return nodo;
    }

    // O(h). Guarda cuantas comparaciones se hicieron para comparar con la busqueda secuencial
    public Estudiante buscar(int matricula) {
        ultimasComparaciones = 0;
        NodoABB actual = raiz;
        while (actual != null) {
            ultimasComparaciones++;
            if (matricula == actual.clave()) {
                return actual.dato;
            }
            actual = matricula < actual.clave() ? actual.izquierdo : actual.derecho;
        }
        return null;
    }

    public int getUltimasComparaciones() {
        return ultimasComparaciones;
    }

    // O(h)
    public Estudiante eliminar(int matricula) {
        if (raiz == null) {
            throw new IllegalStateException("El ABB esta vacio");
        }
        Estudiante encontrado = buscar(matricula);
        if (encontrado == null) {
            throw new IllegalArgumentException("La matricula " + matricula + " no existe en el ABB");
        }
        raiz = eliminar(raiz, matricula);
        tamanio--;
        return encontrado;
    }

    private NodoABB eliminar(NodoABB nodo, int matricula) {
        if (nodo == null) {
            return null;
        }
        if (matricula < nodo.clave()) {
            nodo.izquierdo = eliminar(nodo.izquierdo, matricula);
        } else if (matricula > nodo.clave()) {
            nodo.derecho = eliminar(nodo.derecho, matricula);
        } else {
            // Caso 1 y 2: hoja o un solo hijo
            if (nodo.izquierdo == null) {
                return nodo.derecho;
            }
            if (nodo.derecho == null) {
                return nodo.izquierdo;
            }
            // Caso 3: dos hijos -> se copia el sucesor y se borra del subarbol derecho
            NodoABB sucesor = minimo(nodo.derecho);
            nodo.dato = sucesor.dato;
            nodo.derecho = eliminar(nodo.derecho, sucesor.clave());
        }
        return nodo;
    }

    private NodoABB minimo(NodoABB nodo) {
        while (nodo.izquierdo != null) {
            nodo = nodo.izquierdo;
        }
        return nodo;
    }

    // Recorridos: todos son O(n)
    public ListaEnlazada<Estudiante> preorden() {
        ListaEnlazada<Estudiante> lista = new ListaEnlazada<>();
        preorden(raiz, lista);
        return lista;
    }

    private void preorden(NodoABB nodo, ListaEnlazada<Estudiante> lista) {
        if (nodo != null) {
            lista.agregarAlFinal(nodo.dato);
            preorden(nodo.izquierdo, lista);
            preorden(nodo.derecho, lista);
        }
    }

    public ListaEnlazada<Estudiante> inorden() {
        ListaEnlazada<Estudiante> lista = new ListaEnlazada<>();
        inorden(raiz, lista);
        return lista;
    }

    private void inorden(NodoABB nodo, ListaEnlazada<Estudiante> lista) {
        if (nodo != null) {
            inorden(nodo.izquierdo, lista);
            lista.agregarAlFinal(nodo.dato);
            inorden(nodo.derecho, lista);
        }
    }

    public ListaEnlazada<Estudiante> posorden() {
        ListaEnlazada<Estudiante> lista = new ListaEnlazada<>();
        posorden(raiz, lista);
        return lista;
    }

    private void posorden(NodoABB nodo, ListaEnlazada<Estudiante> lista) {
        if (nodo != null) {
            posorden(nodo.izquierdo, lista);
            posorden(nodo.derecho, lista);
            lista.agregarAlFinal(nodo.dato);
        }
    }

    // Altura: arbol vacio = 0, solo raiz = 1
    public int altura() {
        return altura(raiz);
    }

    private int altura(NodoABB nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho));
    }

    // Revisa que el inorden este estrictamente ordenado (propiedad del ABB)
    public boolean esValido() {
        Integer anterior = null;
        for (Estudiante e : inorden()) {
            if (anterior != null && e.getMatricula() <= anterior) {
                return false;
            }
            anterior = e.getMatricula();
        }
        return true;
    }

    public Integer matriculaRaiz() {
        return raiz == null ? null : raiz.clave();
    }

    public int tamanio() {
        return tamanio;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    // Convierte una lista de estudiantes en "20, 30, 40"
    public static String matriculas(ListaEnlazada<Estudiante> lista) {
        StringBuilder sb = new StringBuilder();
        for (Estudiante e : lista) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(e.getMatricula());
        }
        return sb.toString();
    }
}
