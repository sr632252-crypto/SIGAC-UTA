package estructuras;

import modelo.Equipo;

/**
 * Grafo dirigido y ponderado con listas de adyacencia.
 *
 * Convenciones para que las pruebas sean reproducibles:
 * - Las aristas van de origen a destino (A -> B no implica B -> A).
 * - Los vecinos se recorren en el orden en que se agregaron las aristas.
 * - Los ids de los equipos se comparan sin importar mayusculas.
 */
public class GrafoDirigido {

    private final ListaEnlazada<Vertice> vertices = new ListaEnlazada<>();

    // O(V) por la verificacion de duplicados
    public void agregarEquipo(Equipo equipo) {
        if (equipo == null) {
            throw new IllegalArgumentException("El equipo no puede ser nulo");
        }
        if (equipo.getId() == null || equipo.getId().trim().isEmpty()) {
            throw new IllegalArgumentException("El equipo necesita un identificador");
        }
        if (buscarVertice(equipo.getId()) != null) {
            throw new IllegalArgumentException("El equipo " + equipo.getId() + " ya existe");
        }
        vertices.agregarAlFinal(new Vertice(equipo));
    }

    public boolean existeEquipo(String id) {
        return buscarVertice(id) != null;
    }

    // O(V)
    private Vertice buscarVertice(String id) {
        if (id == null) {
            return null;
        }
        for (Vertice v : vertices) {
            if (v.getId().equalsIgnoreCase(id.trim())) {
                return v;
            }
        }
        return null;
    }

    private Vertice obtenerVertice(String id) {
        Vertice v = buscarVertice(id);
        if (v == null) {
            throw new IllegalArgumentException("No existe el equipo: " + id);
        }
        return v;
    }

    // O(V + grado del origen)
    public void conectar(String origen, String destino, int peso) {
        Vertice a = obtenerVertice(origen);
        Vertice b = obtenerVertice(destino);
        if (a == b) {
            throw new IllegalArgumentException("Un equipo no se puede conectar consigo mismo");
        }
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor a 0");
        }
        if (buscarArista(a, b) != null) {
            throw new IllegalArgumentException("La conexion " + a.getId() + " -> " + b.getId() + " ya existe");
        }
        a.getSalientes().agregarAlFinal(new Arista(b, peso));
    }

    private Arista buscarArista(Vertice a, Vertice b) {
        for (Arista arista : a.getSalientes()) {
            if (arista.getDestino() == b) {
                return arista;
            }
        }
        return null;
    }

    public boolean existeConexion(String origen, String destino) {
        Vertice a = buscarVertice(origen);
        Vertice b = buscarVertice(destino);
        return a != null && b != null && buscarArista(a, b) != null;
    }

    // O(V + grado del origen)
    public void desconectar(String origen, String destino) {
        Vertice a = obtenerVertice(origen);
        Vertice b = obtenerVertice(destino);
        Arista arista = buscarArista(a, b);
        if (arista == null) {
            throw new IllegalArgumentException("No existe la conexion " + a.getId() + " -> " + b.getId());
        }
        a.getSalientes().eliminar(arista);
    }

    // O(V + E): primero se quitan las aristas que llegan al equipo y luego el vertice
    public void eliminarEquipo(String id) {
        Vertice eliminado = obtenerVertice(id);
        for (Vertice v : vertices) {
            Arista entrante = buscarArista(v, eliminado);
            if (entrante != null) {
                v.getSalientes().eliminar(entrante);
            }
        }
        vertices.eliminar(eliminado);
    }

    private void limpiarVisitados() {
        for (Vertice v : vertices) {
            v.visitado = false;
        }
    }

    // BFS: O(V + E). Usa la cola propia del proyecto
    public ListaEnlazada<String> bfs(String origen) {
        Vertice inicio = obtenerVertice(origen);
        limpiarVisitados();
        ListaEnlazada<String> orden = new ListaEnlazada<>();
        Cola<Vertice> cola = new Cola<>();
        inicio.visitado = true;
        cola.encolar(inicio);
        while (!cola.estaVacia()) {
            Vertice actual = cola.desencolar();
            orden.agregarAlFinal(actual.getId());
            for (Arista arista : actual.getSalientes()) {
                Vertice vecino = arista.getDestino();
                if (!vecino.visitado) {
                    vecino.visitado = true;
                    cola.encolar(vecino);
                }
            }
        }
        return orden;
    }

    // DFS recursivo: O(V + E)
    public ListaEnlazada<String> dfs(String origen) {
        Vertice inicio = obtenerVertice(origen);
        limpiarVisitados();
        ListaEnlazada<String> orden = new ListaEnlazada<>();
        dfs(inicio, orden);
        return orden;
    }

    private void dfs(Vertice actual, ListaEnlazada<String> orden) {
        actual.visitado = true;
        orden.agregarAlFinal(actual.getId());
        for (Arista arista : actual.getSalientes()) {
            if (!arista.getDestino().visitado) {
                dfs(arista.getDestino(), orden);
            }
        }
    }

    // O(V + E): equipos que no aparecen en el BFS desde el origen
    public ListaEnlazada<String> noAlcanzables(String origen) {
        bfs(origen);
        ListaEnlazada<String> resultado = new ListaEnlazada<>();
        for (Vertice v : vertices) {
            if (!v.visitado) {
                resultado.agregarAlFinal(v.getId());
            }
        }
        return resultado;
    }

    public boolean hayCamino(String origen, String destino) {
        Vertice b = obtenerVertice(destino);
        bfs(origen);
        return b.visitado;
    }

    public int cantidadEquipos() {
        return vertices.tamanio();
    }

    public int cantidadConexiones() {
        int total = 0;
        for (Vertice v : vertices) {
            total += v.getSalientes().tamanio();
        }
        return total;
    }

    public boolean estaVacio() {
        return vertices.estaVacia();
    }

    public String mostrar() {
        if (vertices.estaVacia()) {
            return "(la red no tiene equipos)\n";
        }
        StringBuilder sb = new StringBuilder();
        for (Vertice v : vertices) {
            sb.append(v.getEquipo()).append(" -> ");
            if (v.getSalientes().estaVacia()) {
                sb.append("(sin conexiones de salida)");
            } else {
                sb.append(v.getSalientes());
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
