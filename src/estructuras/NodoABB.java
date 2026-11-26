package estructuras;

import modelo.Estudiante;

/**
 * Nodo del arbol binario de busqueda. La clave es la matricula del estudiante.
 */
class NodoABB {

    Estudiante dato;
    NodoABB izquierdo;
    NodoABB derecho;

    NodoABB(Estudiante dato) {
        this.dato = dato;
    }

    int clave() {
        return dato.getMatricula();
    }
}
