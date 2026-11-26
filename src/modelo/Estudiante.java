package modelo;

/**
 * Datos basicos de un estudiante. La matricula es la clave unica.
 */
public class Estudiante {

    private final int matricula;
    private String nombre;
    private String carrera;

    public Estudiante(int matricula, String nombre, String carrera) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.carrera = carrera;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    // Copia usada por el historial para poder deshacer cambios
    public Estudiante copiar() {
        return new Estudiante(matricula, nombre, carrera);
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (!(otro instanceof Estudiante)) {
            return false;
        }
        return matricula == ((Estudiante) otro).matricula;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(matricula);
    }

    @Override
    public String toString() {
        return matricula + " - " + nombre + " (" + carrera + ")";
    }
}
