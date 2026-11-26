package servicios;

import estructuras.Cola;
import estructuras.Pila;
import modelo.Operacion;
import modelo.Solicitud;

/**
 * M2 - Cola FIFO de solicitudes de laboratorio y pila LIFO del historial.
 */
public class ServicioAtencion {

    private final Cola<Solicitud> solicitudes = new Cola<>();
    private final Pila<Operacion> historial = new Pila<>();
    private int siguienteNumero = 1;

    public Solicitud agregarSolicitud(int matricula, String equipoId, String motivo) {
        if (motivo == null || motivo.trim().isEmpty()) {
            motivo = "Sin motivo";
        }
        Solicitud s = new Solicitud(siguienteNumero, matricula, equipoId, motivo.trim());
        solicitudes.encolar(s);
        siguienteNumero++;
        return s;
    }

    // O(1): siempre sale la solicitud mas antigua
    public Solicitud procesarSiguiente() {
        if (solicitudes.estaVacia()) {
            throw new IllegalStateException("No hay solicitudes pendientes");
        }
        return solicitudes.desencolar();
    }

    public String verSolicitudes() {
        if (solicitudes.estaVacia()) {
            return "No hay solicitudes pendientes\n";
        }
        StringBuilder sb = new StringBuilder();
        int turno = 1;
        for (Solicitud s : solicitudes) {
            sb.append("Turno ").append(turno++).append(": ").append(s).append("\n");
        }
        return sb.toString();
    }

    public int solicitudesPendientes() {
        return solicitudes.tamanio();
    }

    public void registrarOperacion(Operacion op) {
        historial.apilar(op);
    }

    // O(1): sale la ultima operacion registrada
    public Operacion sacarUltimaOperacion() {
        if (historial.estaVacia()) {
            throw new IllegalStateException("No hay operaciones para deshacer");
        }
        return historial.desapilar();
    }

    // Muestra las ultimas n operaciones sin sacarlas de la pila
    public String verUltimasOperaciones(int n) {
        if (historial.estaVacia()) {
            return "El historial esta vacio\n";
        }
        if (n <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }
        int limite = Math.min(n, historial.tamanio());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < limite; i++) {
            sb.append(i + 1).append(". ").append(historial.verDesdeCima(i)).append("\n");
        }
        return sb.toString();
    }

    public int operacionesEnHistorial() {
        return historial.tamanio();
    }
}
