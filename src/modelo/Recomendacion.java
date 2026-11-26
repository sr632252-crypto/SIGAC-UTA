package modelo;

import estructuras.ListaEnlazada;

/**
 * Contacto recomendado y los amigos que tiene en comun con el usuario.
 */
public class Recomendacion {

    private final String nombre;
    private final ListaEnlazada<String> amigosEnComun = new ListaEnlazada<>();

    public Recomendacion(String nombre) {
        this.nombre = nombre;
    }

    public void agregarAmigoEnComun(String amigo) {
        if (!amigosEnComun.contiene(amigo)) {
            amigosEnComun.agregarAlFinal(amigo);
        }
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidadEnComun() {
        return amigosEnComun.tamanio();
    }

    public ListaEnlazada<String> getAmigosEnComun() {
        return amigosEnComun;
    }

    @Override
    public String toString() {
        return nombre + " (" + getCantidadEnComun() + " en comun: " + amigosEnComun + ")";
    }
}
