package estructuras;

import modelo.Recomendacion;
import modelo.Usuario;

/**
 * Grafo no dirigido y sin pesos: una amistad A - B se guarda en ambos usuarios.
 * Los nombres se comparan sin importar mayusculas.
 */
public class GrafoSocial {

    private final ListaEnlazada<NodoUsuario> usuarios = new ListaEnlazada<>();

    // O(U)
    public void agregarUsuario(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del usuario no puede estar vacio");
        }
        if (buscar(nombre) != null) {
            throw new IllegalArgumentException("El usuario " + nombre.trim() + " ya existe");
        }
        usuarios.agregarAlFinal(new NodoUsuario(new Usuario(nombre.trim())));
    }

    public boolean existeUsuario(String nombre) {
        return buscar(nombre) != null;
    }

    private NodoUsuario buscar(String nombre) {
        if (nombre == null) {
            return null;
        }
        for (NodoUsuario u : usuarios) {
            if (u.getNombre().equalsIgnoreCase(nombre.trim())) {
                return u;
            }
        }
        return null;
    }

    private NodoUsuario obtener(String nombre) {
        NodoUsuario u = buscar(nombre);
        if (u == null) {
            throw new IllegalArgumentException("No existe el usuario: " + nombre);
        }
        return u;
    }

    // O(U + grado)
    public void agregarAmistad(String nombreA, String nombreB) {
        NodoUsuario a = obtener(nombreA);
        NodoUsuario b = obtener(nombreB);
        if (a == b) {
            throw new IllegalArgumentException("Un usuario no puede ser amigo de si mismo");
        }
        if (a.getAmigos().contiene(b)) {
            throw new IllegalArgumentException(a.getNombre() + " y " + b.getNombre() + " ya son amigos");
        }
        a.getAmigos().agregarAlFinal(b);
        b.getAmigos().agregarAlFinal(a);
    }

    public void eliminarAmistad(String nombreA, String nombreB) {
        NodoUsuario a = obtener(nombreA);
        NodoUsuario b = obtener(nombreB);
        if (!a.getAmigos().contiene(b)) {
            throw new IllegalArgumentException(a.getNombre() + " y " + b.getNombre() + " no son amigos");
        }
        a.getAmigos().eliminar(b);
        b.getAmigos().eliminar(a);
    }

    public boolean sonAmigos(String nombreA, String nombreB) {
        NodoUsuario a = buscar(nombreA);
        NodoUsuario b = buscar(nombreB);
        return a != null && b != null && a.getAmigos().contiene(b);
    }

    public ListaEnlazada<String> amigosDe(String nombre) {
        ListaEnlazada<String> nombres = new ListaEnlazada<>();
        for (NodoUsuario amigo : obtener(nombre).getAmigos()) {
            nombres.agregarAlFinal(amigo.getNombre());
        }
        return nombres;
    }

    /*
     * Recomendacion de segundo grado:
     * 1. Se recorre cada amigo directo del usuario.
     * 2. Se recorren los amigos de ese amigo.
     * 3. Se descarta al propio usuario y a quien ya es amigo directo.
     * 4. Cada vez que un candidato aparece se suma un amigo en comun.
     * 5. Se ordena por cantidad de amigos en comun (mayor primero) y luego por nombre.
     * Complejidad: O(d * g * c) para contar y O(c^2) para ordenar,
     * d = amigos del usuario, g = grado promedio, c = candidatos.
     */
    public VectorDinamico<Recomendacion> recomendar(String nombre) {
        NodoUsuario usuario = obtener(nombre);
        ListaEnlazada<Recomendacion> candidatos = new ListaEnlazada<>();

        for (NodoUsuario amigo : usuario.getAmigos()) {
            for (NodoUsuario posible : amigo.getAmigos()) {
                if (posible == usuario || usuario.getAmigos().contiene(posible)) {
                    continue;
                }
                Recomendacion r = buscarCandidato(candidatos, posible.getNombre());
                if (r == null) {
                    r = new Recomendacion(posible.getNombre());
                    candidatos.agregarAlFinal(r);
                }
                r.agregarAmigoEnComun(amigo.getNombre());
            }
        }

        VectorDinamico<Recomendacion> resultado = new VectorDinamico<>();
        for (Recomendacion r : candidatos) {
            resultado.agregar(r);
        }
        ordenarPorInsercion(resultado);
        return resultado;
    }

    private Recomendacion buscarCandidato(ListaEnlazada<Recomendacion> candidatos, String nombre) {
        for (Recomendacion r : candidatos) {
            if (r.getNombre().equals(nombre)) {
                return r;
            }
        }
        return null;
    }

    private void ordenarPorInsercion(VectorDinamico<Recomendacion> v) {
        for (int i = 1; i < v.tamanio(); i++) {
            Recomendacion actual = v.obtener(i);
            int j = i - 1;
            while (j >= 0 && vaAntes(actual, v.obtener(j))) {
                v.reemplazar(j + 1, v.obtener(j));
                j--;
            }
            v.reemplazar(j + 1, actual);
        }
    }

    private boolean vaAntes(Recomendacion a, Recomendacion b) {
        if (a.getCantidadEnComun() != b.getCantidadEnComun()) {
            return a.getCantidadEnComun() > b.getCantidadEnComun();
        }
        return a.getNombre().compareToIgnoreCase(b.getNombre()) < 0;
    }

    public int cantidadUsuarios() {
        return usuarios.tamanio();
    }

    public String mostrar() {
        if (usuarios.estaVacia()) {
            return "(no hay usuarios)\n";
        }
        StringBuilder sb = new StringBuilder();
        for (NodoUsuario u : usuarios) {
            sb.append(u.getNombre()).append(" - amigos: ").append(u.getAmigos()).append("\n");
        }
        return sb.toString();
    }
}
