package pruebas;

/**
 * Ayuda sencilla para las pruebas (sin JUnit): cuenta aprobadas y fallidas.
 */
public class Verificador {

    private int aprobadas;
    private int fallidas;

    public void titulo(String texto) {
        System.out.println();
        System.out.println("=== " + texto + " ===");
    }

    public void verificar(String nombre, boolean condicion) {
        if (condicion) {
            aprobadas++;
            System.out.println("[OK]    " + nombre);
        } else {
            fallidas++;
            System.out.println("[FALLA] " + nombre);
        }
    }

    public void verificarIgual(String nombre, Object esperado, Object obtenido) {
        boolean iguales = esperado == null ? obtenido == null : esperado.equals(obtenido);
        if (iguales) {
            aprobadas++;
            System.out.println("[OK]    " + nombre + " -> " + obtenido);
        } else {
            fallidas++;
            System.out.println("[FALLA] " + nombre + " -> esperado: " + esperado + " | obtenido: " + obtenido);
        }
    }

    // La prueba pasa si la accion lanza la excepcion indicada
    public void verificarExcepcion(String nombre, Class<? extends Throwable> tipo, Runnable accion) {
        try {
            accion.run();
            fallidas++;
            System.out.println("[FALLA] " + nombre + " -> no se lanzo " + tipo.getSimpleName());
        } catch (Throwable t) {
            if (tipo.isInstance(t)) {
                aprobadas++;
                System.out.println("[OK]    " + nombre + " -> " + t.getMessage());
            } else {
                fallidas++;
                System.out.println("[FALLA] " + nombre + " -> se lanzo " + t.getClass().getSimpleName() + ": " + t.getMessage());
            }
        }
    }

    public void resumen() {
        System.out.println();
        System.out.println("Resultado: " + aprobadas + " aprobadas, " + fallidas + " fallidas, "
                + (aprobadas + fallidas) + " en total");
    }

    public int getAprobadas() {
        return aprobadas;
    }

    public int getFallidas() {
        return fallidas;
    }

    public boolean todoCorrecto() {
        return fallidas == 0;
    }
}
