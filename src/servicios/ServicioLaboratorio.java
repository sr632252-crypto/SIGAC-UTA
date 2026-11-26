package servicios;

import estructuras.GrafoDirigido;
import estructuras.ListaEnlazada;
import modelo.Equipo;

/**
 * M4 - Red de laboratorios con un grafo dirigido y ponderado.
 */
public class ServicioLaboratorio {

    private final GrafoDirigido red = new GrafoDirigido();

    public void agregarEquipo(String id, String tipo) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El identificador del equipo no puede estar vacio");
        }
        String t = (tipo == null || tipo.trim().isEmpty()) ? "Equipo" : tipo.trim();
        red.agregarEquipo(new Equipo(id.trim().toUpperCase(), t));
    }

    public void conectar(String origen, String destino, int peso) {
        red.conectar(origen, destino, peso);
    }

    public void desconectar(String origen, String destino) {
        red.desconectar(origen, destino);
    }

    public void eliminarEquipo(String id) {
        red.eliminarEquipo(id);
    }

    public boolean existeEquipo(String id) {
        return red.existeEquipo(id);
    }

    public boolean existeConexion(String origen, String destino) {
        return red.existeConexion(origen, destino);
    }

    public ListaEnlazada<String> bfs(String origen) {
        return red.bfs(origen);
    }

    public ListaEnlazada<String> dfs(String origen) {
        return red.dfs(origen);
    }

    public ListaEnlazada<String> noAlcanzables(String origen) {
        return red.noAlcanzables(origen);
    }

    public String reporteConectividad(String origen) {
        ListaEnlazada<String> alcanzados = red.bfs(origen);
        ListaEnlazada<String> sinAcceso = red.noAlcanzables(origen);
        return "Desde " + origen.toUpperCase() + " se alcanzan " + alcanzados.tamanio() + " equipos: "
                + texto(alcanzados) + "\nNo alcanzables (" + sinAcceso.tamanio() + "): "
                + (sinAcceso.estaVacia() ? "ninguno" : texto(sinAcceso));
    }

    public String mostrarRed() {
        return red.mostrar();
    }

    public int cantidadEquipos() {
        return red.cantidadEquipos();
    }

    public int cantidadConexiones() {
        return red.cantidadConexiones();
    }

    // Convierte [A, B, C] en "A, B, C"
    public static String texto(ListaEnlazada<String> lista) {
        StringBuilder sb = new StringBuilder();
        for (String s : lista) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(s);
        }
        return sb.toString();
    }
}
