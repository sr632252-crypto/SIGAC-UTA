package estructuras;

/**
 * Nodo del arbol general. Puede tener cualquier cantidad de hijos.
 */
public class NodoGeneral {

    private final String clave;
    private final String tipo;
    private String descripcion;
    private NodoGeneral padre;
    private final ListaEnlazada<NodoGeneral> hijos = new ListaEnlazada<>();

    public NodoGeneral(String clave, String tipo, String descripcion) {
        this.clave = clave;
        this.tipo = tipo;
        this.descripcion = descripcion;
    }

    public String getClave() {
        return clave;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public NodoGeneral getPadre() {
        return padre;
    }

    void setPadre(NodoGeneral padre) {
        this.padre = padre;
    }

    public ListaEnlazada<NodoGeneral> getHijos() {
        return hijos;
    }

    @Override
    public String toString() {
        return tipo + ": " + clave + (descripcion == null || descripcion.isEmpty() ? "" : " - " + descripcion);
    }
}
