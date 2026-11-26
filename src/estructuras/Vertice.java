package estructuras;

import modelo.Equipo;

/**
 * Vertice del grafo de laboratorios. Guarda sus aristas de salida en una lista enlazada.
 */
public class Vertice {

    private final Equipo equipo;
    private final ListaEnlazada<Arista> salientes = new ListaEnlazada<>();
    boolean visitado;

    public Vertice(Equipo equipo) {
        this.equipo = equipo;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public String getId() {
        return equipo.getId();
    }

    public ListaEnlazada<Arista> getSalientes() {
        return salientes;
    }
}
