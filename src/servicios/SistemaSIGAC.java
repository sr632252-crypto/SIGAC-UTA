package servicios;

import modelo.Estudiante;
import modelo.Operacion;
import modelo.Solicitud;
import modelo.TipoOperacion;

/**
 * M6 - Punto de integracion. Une todos los servicios para que compartan los datos:
 * - registrar/actualizar/eliminar estudiantes guarda la operacion en la pila,
 * - las solicitudes de laboratorio validan estudiante (ABB) y equipo (grafo),
 * - el arbol general se actualiza junto con el CRUD.
 */
public class SistemaSIGAC {

    private final ServicioOrganizacion organizacion = new ServicioOrganizacion();
    private final ServicioEstudiantes estudiantes = new ServicioEstudiantes(organizacion);
    private final ServicioAtencion atencion = new ServicioAtencion();
    private final ServicioLaboratorio laboratorio = new ServicioLaboratorio();
    private final ServicioSocial social = new ServicioSocial();

    // ---------- Estudiantes con historial ----------

    public void registrarEstudiante(Estudiante e) {
        estudiantes.registrar(e);
        atencion.registrarOperacion(new Operacion(TipoOperacion.REGISTRAR, null, e.copiar()));
    }

    public void actualizarEstudiante(int matricula, String nombre, String carrera) {
        Estudiante anterior = estudiantes.actualizar(matricula, nombre, carrera);
        Estudiante nuevo = estudiantes.obtener(matricula).copiar();
        atencion.registrarOperacion(new Operacion(TipoOperacion.ACTUALIZAR, anterior, nuevo));
    }

    public Estudiante eliminarEstudiante(int matricula) {
        Estudiante eliminado = estudiantes.eliminar(matricula);
        atencion.registrarOperacion(new Operacion(TipoOperacion.ELIMINAR, eliminado.copiar(), null));
        return eliminado;
    }

    // Saca la ultima operacion de la pila y aplica la operacion contraria
    public String deshacer() {
        Operacion op = atencion.sacarUltimaOperacion();
        switch (op.getTipo()) {
            case REGISTRAR:
                estudiantes.eliminar(op.getDespues().getMatricula());
                break;
            case ELIMINAR:
                estudiantes.registrar(op.getAntes().copiar());
                break;
            default:
                Estudiante antes = op.getAntes();
                estudiantes.actualizar(antes.getMatricula(), antes.getNombre(), antes.getCarrera());
                break;
        }
        return "Se deshizo: " + op;
    }

    // ---------- Solicitudes de laboratorio ----------

    public Solicitud crearSolicitud(int matricula, String equipoId, String motivo) {
        if (estudiantes.buscar(matricula) == null) {
            throw new IllegalArgumentException("No existe un estudiante con matricula " + matricula);
        }
        if (!laboratorio.existeEquipo(equipoId)) {
            throw new IllegalArgumentException("No existe el equipo: " + equipoId);
        }
        return atencion.agregarSolicitud(matricula, equipoId.trim().toUpperCase(), motivo);
    }

    // Si el estudiante o el equipo ya no existen la solicitud se descarta
    public String procesarSolicitud() {
        Solicitud s = atencion.procesarSiguiente();
        Estudiante e = estudiantes.buscar(s.getMatricula());
        if (e == null) {
            return "Solicitud #" + s.getNumero() + " descartada: el estudiante " + s.getMatricula() + " ya no existe";
        }
        if (!laboratorio.existeEquipo(s.getEquipoId())) {
            return "Solicitud #" + s.getNumero() + " descartada: el equipo " + s.getEquipoId() + " ya no existe";
        }
        return "Atendida solicitud #" + s.getNumero() + ": " + e.getNombre() + " (" + e.getMatricula()
                + ") usa " + s.getEquipoId() + " - " + s.getMotivo();
    }

    // ---------- Datos del caso integrador ----------

    /*
     * Carga los datos del examen. Esta carga inicial no se guarda en la pila,
     * asi el historial solo tiene las operaciones que hace el usuario.
     */
    public void cargarCasoIntegrador() {
        if (!estudiantes.estaVacio() || laboratorio.cantidadEquipos() > 0 || social.cantidadUsuarios() > 0) {
            throw new IllegalStateException("Los datos del caso integrador solo se cargan en un sistema vacio");
        }
        // Orden de insercion del examen: 50, 30, 70, 20, 40, 60, 80
        estudiantes.registrar(new Estudiante(50, "Carlos Mena", "Software"));
        estudiantes.registrar(new Estudiante(30, "Lucia Paredes", "Software"));
        estudiantes.registrar(new Estudiante(70, "Mateo Villacis", "TI"));
        estudiantes.registrar(new Estudiante(20, "Sofia Lopez", "Software"));
        estudiantes.registrar(new Estudiante(40, "Andres Chicaiza", "Software"));
        estudiantes.registrar(new Estudiante(60, "Valeria Ortiz", "TI"));
        estudiantes.registrar(new Estudiante(80, "Paul Sanchez", "Telecomunicaciones"));

        // Red: PC1 -> SW1 -> SRV1 -> PC2, PC1 -> PC3, PC4 aislado. Peso = latencia en ms
        laboratorio.agregarEquipo("PC1", "PC");
        laboratorio.agregarEquipo("SW1", "Switch");
        laboratorio.agregarEquipo("SRV1", "Servidor");
        laboratorio.agregarEquipo("PC2", "PC");
        laboratorio.agregarEquipo("PC3", "PC");
        laboratorio.agregarEquipo("PC4", "PC");
        laboratorio.conectar("PC1", "SW1", 1);
        laboratorio.conectar("SW1", "SRV1", 2);
        laboratorio.conectar("SRV1", "PC2", 3);
        laboratorio.conectar("PC1", "PC3", 4);

        // Red social
        social.agregarUsuario("Ana");
        social.agregarUsuario("Beto");
        social.agregarUsuario("Carla");
        social.agregarUsuario("Diego");
        social.agregarUsuario("Elena");
        social.agregarAmistad("Ana", "Beto");
        social.agregarAmistad("Ana", "Carla");
        social.agregarAmistad("Beto", "Diego");
        social.agregarAmistad("Carla", "Diego");
        social.agregarAmistad("Carla", "Elena");
    }

    public ServicioOrganizacion getOrganizacion() {
        return organizacion;
    }

    public ServicioEstudiantes getEstudiantes() {
        return estudiantes;
    }

    public ServicioAtencion getAtencion() {
        return atencion;
    }

    public ServicioLaboratorio getLaboratorio() {
        return laboratorio;
    }

    public ServicioSocial getSocial() {
        return social;
    }
}
