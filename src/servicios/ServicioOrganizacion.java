package servicios;

import estructuras.ArbolGeneral;
import estructuras.ListaEnlazada;
import estructuras.NodoGeneral;
import modelo.Estudiante;

/**
 * M3 - Jerarquia academica con arbol general:
 * Universidad -> Facultad -> Carrera -> Estudiantes.
 */
public final class ServicioOrganizacion {

    public static final String UNIVERSIDAD = "Universidad";
    public static final String FACULTAD = "Facultad";
    public static final String CARRERA = "Carrera";
    public static final String ESTUDIANTE = "Estudiante";

    private final ArbolGeneral arbol;

    public ServicioOrganizacion() {
        arbol = new ArbolGeneral("UTA", UNIVERSIDAD, "Universidad Tecnica de Ambato");
        agregarFacultad("FISEI", "Ingenieria en Sistemas, Electronica e Industrial");
        agregarCarrera("FISEI", "Software", "Ingenieria en Software");
        agregarCarrera("FISEI", "TI", "Tecnologias de la Informacion");
        agregarCarrera("FISEI", "Telecomunicaciones", "Telecomunicaciones");
    }

    public void agregarFacultad(String clave, String descripcion) {
        arbol.agregar(arbol.getRaiz().getClave(), clave, FACULTAD, descripcion);
    }

    public void agregarCarrera(String facultad, String clave, String descripcion) {
        NodoGeneral nodoFacultad = arbol.buscar(facultad);
        if (nodoFacultad == null || !nodoFacultad.getTipo().equals(FACULTAD)) {
            throw new IllegalArgumentException("No existe la facultad: " + facultad);
        }
        arbol.agregar(nodoFacultad.getClave(), clave, CARRERA, descripcion);
    }

    public boolean existeCarrera(String carrera) {
        NodoGeneral nodo = arbol.buscar(carrera);
        return nodo != null && nodo.getTipo().equals(CARRERA);
    }

    // Devuelve la clave tal como esta guardada (ej. "software" -> "Software")
    public String claveCarrera(String carrera) {
        if (carrera == null || carrera.trim().isEmpty()) {
            throw new IllegalArgumentException("La carrera no puede estar vacia");
        }
        NodoGeneral nodo = arbol.buscar(carrera);
        if (nodo == null || !nodo.getTipo().equals(CARRERA)) {
            throw new IllegalArgumentException("No existe la carrera: " + carrera.trim());
        }
        return nodo.getClave();
    }

    public ListaEnlazada<String> carreras() {
        ListaEnlazada<String> nombres = new ListaEnlazada<>();
        for (NodoGeneral nodo : arbol.nodosDeTipo(CARRERA)) {
            nombres.agregarAlFinal(nodo.getClave());
        }
        return nombres;
    }

    public ListaEnlazada<String> facultades() {
        ListaEnlazada<String> nombres = new ListaEnlazada<>();
        for (NodoGeneral nodo : arbol.nodosDeTipo(FACULTAD)) {
            nombres.agregarAlFinal(nodo.getClave());
        }
        return nombres;
    }

    public void agregarEstudiante(Estudiante e) {
        arbol.agregar(e.getCarrera(), String.valueOf(e.getMatricula()), ESTUDIANTE, e.getNombre());
    }

    public void quitarEstudiante(int matricula) {
        arbol.eliminar(String.valueOf(matricula));
    }

    public void actualizarEstudiante(Estudiante e) {
        String clave = String.valueOf(e.getMatricula());
        NodoGeneral nodo = arbol.buscar(clave);
        if (nodo == null) {
            throw new IllegalArgumentException("El estudiante no esta en la jerarquia: " + clave);
        }
        nodo.setDescripcion(e.getNombre());
        if (!nodo.getPadre().getClave().equals(e.getCarrera())) {
            arbol.mover(clave, e.getCarrera());
        }
    }

    public String caminoEstudiante(int matricula) {
        return arbol.camino(String.valueOf(matricula));
    }

    public String mostrarJerarquia() {
        return arbol.mostrar();
    }

    public ArbolGeneral getArbol() {
        return arbol;
    }
}
