package servicios;

import estructuras.GrafoSocial;
import estructuras.ListaEnlazada;
import estructuras.VectorDinamico;
import modelo.Recomendacion;

/**
 * M5 - Red social academica y recomendacion de contactos de segundo grado.
 */
public class ServicioSocial {

    private final GrafoSocial grafo = new GrafoSocial();

    public void agregarUsuario(String nombre) {
        grafo.agregarUsuario(nombre);
    }

    public void agregarAmistad(String a, String b) {
        grafo.agregarAmistad(a, b);
    }

    public void eliminarAmistad(String a, String b) {
        grafo.eliminarAmistad(a, b);
    }

    public boolean sonAmigos(String a, String b) {
        return grafo.sonAmigos(a, b);
    }

    public boolean existeUsuario(String nombre) {
        return grafo.existeUsuario(nombre);
    }

    public ListaEnlazada<String> amigosDe(String nombre) {
        return grafo.amigosDe(nombre);
    }

    public VectorDinamico<Recomendacion> recomendar(String nombre) {
        return grafo.recomendar(nombre);
    }

    public String reporteRecomendaciones(String nombre) {
        VectorDinamico<Recomendacion> lista = grafo.recomendar(nombre);
        if (lista.estaVacio()) {
            return "No hay recomendaciones para " + nombre + "\n";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lista.tamanio(); i++) {
            sb.append(i + 1).append(". ").append(lista.obtener(i)).append("\n");
        }
        return sb.toString();
    }

    public String mostrarRed() {
        return grafo.mostrar();
    }

    public int cantidadUsuarios() {
        return grafo.cantidadUsuarios();
    }
}
