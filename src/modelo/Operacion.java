package modelo;

/**
 * Registro de una operacion reversible.
 * "antes" y "despues" son copias del estudiante (pueden ser null).
 */
public class Operacion {

    private final TipoOperacion tipo;
    private final Estudiante antes;
    private final Estudiante despues;

    public Operacion(TipoOperacion tipo, Estudiante antes, Estudiante despues) {
        this.tipo = tipo;
        this.antes = antes;
        this.despues = despues;
    }

    public TipoOperacion getTipo() {
        return tipo;
    }

    public Estudiante getAntes() {
        return antes;
    }

    public Estudiante getDespues() {
        return despues;
    }

    @Override
    public String toString() {
        switch (tipo) {
            case REGISTRAR:
                return "Registro de " + despues;
            case ELIMINAR:
                return "Eliminacion de " + antes;
            default:
                return "Actualizacion de " + antes + " -> " + despues;
        }
    }
}
