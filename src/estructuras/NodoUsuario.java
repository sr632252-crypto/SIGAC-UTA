package estructuras;

import modelo.Usuario;

/**
 * Vertice del grafo social. Sus amigos se guardan en una lista enlazada.
 */
public class NodoUsuario {

    private final Usuario usuario;
    private final ListaEnlazada<NodoUsuario> amigos = new ListaEnlazada<>();

    public NodoUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public String getNombre() {
        return usuario.getNombre();
    }

    public ListaEnlazada<NodoUsuario> getAmigos() {
        return amigos;
    }

    @Override
    public String toString() {
        return usuario.getNombre();
    }
}
