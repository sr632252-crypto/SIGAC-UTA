package modelo;

/**
 * Equipo de la red de laboratorios (PC, switch, servidor, etc.).
 */
public class Equipo {

    private final String id;
    private final String tipo;

    public Equipo(String id, String tipo) {
        this.id = id;
        this.tipo = tipo;
    }

    public String getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return id + " [" + tipo + "]";
    }
}
