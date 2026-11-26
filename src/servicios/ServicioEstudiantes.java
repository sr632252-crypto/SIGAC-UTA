package servicios;

import estructuras.ArbolBinarioBusqueda;
import estructuras.ListaEnlazada;
import estructuras.VectorDinamico;
import modelo.Estudiante;

/**
 * M1 - CRUD de estudiantes.
 * Se guarda el mismo objeto en:
 * - el vector (registro principal, busqueda secuencial por indice),
 * - la lista enlazada (orden de inscripcion),
 * - el ABB (indice por matricula),
 * - el arbol general (jerarquia academica).
 */
public class ServicioEstudiantes {

    private final VectorDinamico<Estudiante> vector = new VectorDinamico<>();
    private final ListaEnlazada<Estudiante> lista = new ListaEnlazada<>();
    private final ArbolBinarioBusqueda abb = new ArbolBinarioBusqueda();
    private final ServicioOrganizacion organizacion;
    private int ultimasComparacionesSecuencial;

    public ServicioEstudiantes(ServicioOrganizacion organizacion) {
        if (organizacion == null) {
            throw new IllegalArgumentException("Se necesita el servicio de organizacion");
        }
        this.organizacion = organizacion;
    }

    public void registrar(Estudiante e) {
        if (e == null) {
            throw new IllegalArgumentException("El estudiante no puede ser nulo");
        }
        validarMatricula(e.getMatricula());
        validarNombre(e.getNombre());
        if (abb.buscar(e.getMatricula()) != null) {
            throw new IllegalArgumentException("La matricula " + e.getMatricula() + " ya esta registrada");
        }
        e.setNombre(e.getNombre().trim());
        e.setCarrera(organizacion.claveCarrera(e.getCarrera()));

        // primero el arbol general porque tambien valida claves repetidas
        organizacion.agregarEstudiante(e);
        abb.insertar(e);
        vector.agregar(e);
        lista.agregarAlFinal(e);
    }

    // Busqueda principal usando el ABB: O(h)
    public Estudiante buscar(int matricula) {
        return abb.buscar(matricula);
    }

    public Estudiante obtener(int matricula) {
        Estudiante e = buscar(matricula);
        if (e == null) {
            throw new IllegalArgumentException("No existe un estudiante con matricula " + matricula);
        }
        return e;
    }

    // Busqueda secuencial en el vector: O(n)
    public Estudiante buscarSecuencial(int matricula) {
        ultimasComparacionesSecuencial = 0;
        for (int i = 0; i < vector.tamanio(); i++) {
            ultimasComparacionesSecuencial++;
            if (vector.obtener(i).getMatricula() == matricula) {
                return vector.obtener(i);
            }
        }
        return null;
    }

    // Busqueda secuencial en la lista enlazada: O(n)
    public Estudiante buscarEnLista(int matricula) {
        for (Estudiante e : lista) {
            if (e.getMatricula() == matricula) {
                return e;
            }
        }
        return null;
    }

    public int getUltimasComparacionesSecuencial() {
        return ultimasComparacionesSecuencial;
    }

    public int getUltimasComparacionesABB() {
        return abb.getUltimasComparaciones();
    }

    // Devuelve una copia del estado anterior para poder deshacer
    public Estudiante actualizar(int matricula, String nuevoNombre, String nuevaCarrera) {
        Estudiante e = obtener(matricula);
        validarNombre(nuevoNombre);
        String carrera = organizacion.claveCarrera(nuevaCarrera);
        Estudiante anterior = e.copiar();
        e.setNombre(nuevoNombre.trim());
        e.setCarrera(carrera);
        organizacion.actualizarEstudiante(e);
        return anterior;
    }

    // Eliminacion segura: se valida que exista y se quita de todas las estructuras
    public Estudiante eliminar(int matricula) {
        if (abb.estaVacio()) {
            throw new IllegalStateException("No hay estudiantes registrados");
        }
        Estudiante e = obtener(matricula);
        for (int i = 0; i < vector.tamanio(); i++) {
            if (vector.obtener(i).getMatricula() == matricula) {
                vector.eliminarEn(i);
                break;
            }
        }
        lista.eliminar(e);
        abb.eliminar(matricula);
        organizacion.quitarEstudiante(matricula);
        return e;
    }

    public String compararBusqueda(int matricula) {
        Estudiante sec = buscarSecuencial(matricula);
        int cSec = ultimasComparacionesSecuencial;
        buscar(matricula);
        int cAbb = abb.getUltimasComparaciones();
        return "Matricula " + matricula + (sec == null ? " (no existe)" : "")
                + " -> secuencial: " + cSec + " comparaciones | ABB: " + cAbb + " comparaciones";
    }

    // Tabla con las comparaciones de cada estudiante registrado
    public String compararTodas() {
        if (vector.estaVacio()) {
            return "No hay estudiantes registrados\n";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-10s %-12s %-6s%n", "Matricula", "Secuencial", "ABB"));
        int totalSec = 0;
        int totalAbb = 0;
        for (int i = 0; i < vector.tamanio(); i++) {
            int m = vector.obtener(i).getMatricula();
            buscarSecuencial(m);
            buscar(m);
            totalSec += ultimasComparacionesSecuencial;
            totalAbb += abb.getUltimasComparaciones();
            sb.append(String.format("%-10d %-12d %-6d%n", m, ultimasComparacionesSecuencial, abb.getUltimasComparaciones()));
        }
        int n = vector.tamanio();
        sb.append(String.format("Promedio   %-12.2f %-6.2f%n", (double) totalSec / n, (double) totalAbb / n));
        sb.append("Altura del ABB: ").append(abb.altura()).append("\n");
        return sb.toString();
    }

    public String listarVector() {
        if (vector.estaVacio()) {
            return "No hay estudiantes registrados\n";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < vector.tamanio(); i++) {
            sb.append("[").append(i).append("] ").append(vector.obtener(i)).append("\n");
        }
        return sb.toString();
    }

    public String listarLista() {
        if (lista.estaVacia()) {
            return "No hay estudiantes registrados\n";
        }
        StringBuilder sb = new StringBuilder();
        int pos = 1;
        for (Estudiante e : lista) {
            sb.append(pos++).append(". ").append(e).append("\n");
        }
        return sb.toString();
    }

    private void validarMatricula(int matricula) {
        if (matricula <= 0) {
            throw new IllegalArgumentException("La matricula debe ser un numero positivo");
        }
    }

    private void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
    }

    public int cantidad() {
        return vector.tamanio();
    }

    public int cantidadEnLista() {
        return lista.tamanio();
    }

    public boolean estaVacio() {
        return vector.estaVacio();
    }

    public ArbolBinarioBusqueda getAbb() {
        return abb;
    }
}
