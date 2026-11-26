package modelo;

/**
 * Solicitud de un estudiante para usar un equipo del laboratorio.
 */
public class Solicitud {

    private final int numero;
    private final int matricula;
    private final String equipoId;
    private final String motivo;

    public Solicitud(int numero, int matricula, String equipoId, String motivo) {
        this.numero = numero;
        this.matricula = matricula;
        this.equipoId = equipoId;
        this.motivo = motivo;
    }

    public int getNumero() {
        return numero;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getEquipoId() {
        return equipoId;
    }

    public String getMotivo() {
        return motivo;
    }

    @Override
    public String toString() {
        return "#" + numero + " | matricula " + matricula + " | equipo " + equipoId + " | " + motivo;
    }
}
