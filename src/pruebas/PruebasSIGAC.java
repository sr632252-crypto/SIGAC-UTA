package pruebas;

import estructuras.ArbolBinarioBusqueda;
import estructuras.Cola;
import estructuras.GrafoSocial;
import estructuras.ListaEnlazada;
import estructuras.Pila;
import estructuras.VectorDinamico;
import modelo.Estudiante;
import servicios.ServicioLaboratorio;
import servicios.SistemaSIGAC;

/**
 * Pruebas normales (N), extremas (E) y erroneas (R).
 * Los codigos coinciden con docs/matriz-pruebas.md
 */
public class PruebasSIGAC {

    private static SistemaSIGAC sistemaConDatos() {
        SistemaSIGAC s = new SistemaSIGAC();
        s.cargarCasoIntegrador();
        return s;
    }

    private static String inorden(SistemaSIGAC s) {
        return ArbolBinarioBusqueda.matriculas(s.getEstudiantes().getAbb().inorden());
    }

    public static boolean ejecutar() {
        Verificador v = new Verificador();
        pruebasNormales(v);
        pruebasExtremas(v);
        pruebasErroneas(v);
        v.resumen();
        return v.todoCorrecto();
    }

    private static void pruebasNormales(Verificador v) {
        v.titulo("PRUEBAS NORMALES");

        VectorDinamico<String> vec = new VectorDinamico<>();
        vec.agregar("a");
        vec.agregar("b");
        vec.agregar("c");
        vec.eliminarEn(1);
        v.verificarIgual("N01 Vector agrega y elimina en posicion", "[a, c]", vec.toString());

        ListaEnlazada<Integer> lista = new ListaEnlazada<>();
        lista.agregarAlFinal(2);
        lista.agregarAlFinal(3);
        lista.agregarAlInicio(1);
        lista.eliminar(3);
        lista.agregarAlFinal(4);
        v.verificarIgual("N02 Lista enlazada inserta al inicio/final y elimina", "[1, 2, 4]", lista.toString());

        Pila<Integer> pila = new Pila<>();
        pila.apilar(1);
        pila.apilar(2);
        pila.apilar(3);
        v.verificarIgual("N03 Pila LIFO", "3,2,1", pila.desapilar() + "," + pila.desapilar() + "," + pila.desapilar());

        Cola<Integer> cola = new Cola<>();
        cola.encolar(1);
        cola.encolar(2);
        cola.encolar(3);
        v.verificarIgual("N04 Cola FIFO", "1,2,3", cola.desencolar() + "," + cola.desencolar() + "," + cola.desencolar());

        SistemaSIGAC s = sistemaConDatos();
        s.registrarEstudiante(new Estudiante(55, "Nuevo Estudiante", "software"));
        Estudiante abb = s.getEstudiantes().buscar(55);
        Estudiante sec = s.getEstudiantes().buscarSecuencial(55);
        Estudiante lis = s.getEstudiantes().buscarEnLista(55);
        v.verificar("N05 Registrar y buscar por matricula (ABB, vector y lista dan el mismo objeto)",
                abb != null && abb == sec && abb == lis);

        s.actualizarEstudiante(55, "Nuevo Estudiante", "TI");
        v.verificarIgual("N06 Actualizar carrera mueve al estudiante en el arbol general",
                "UTA > FISEI > TI > 55", s.getOrganizacion().caminoEstudiante(55));

        SistemaSIGAC s2 = sistemaConDatos();
        ArbolBinarioBusqueda arbol = s2.getEstudiantes().getAbb();
        v.verificarIgual("N07a Preorden", "50, 30, 20, 40, 70, 60, 80", ArbolBinarioBusqueda.matriculas(arbol.preorden()));
        v.verificarIgual("N07b Inorden", "20, 30, 40, 50, 60, 70, 80", ArbolBinarioBusqueda.matriculas(arbol.inorden()));
        v.verificarIgual("N07c Posorden", "20, 40, 30, 60, 80, 70, 50", ArbolBinarioBusqueda.matriculas(arbol.posorden()));

        s2.eliminarEstudiante(20);
        v.verificarIgual("N08 Eliminar hoja (20)", "30, 40, 50, 60, 70, 80", inorden(s2));

        s2.eliminarEstudiante(30);
        v.verificarIgual("N09 Eliminar nodo con un hijo (30, queda 40)", "50, 40, 70, 60, 80",
                ArbolBinarioBusqueda.matriculas(arbol.preorden()));

        s2.eliminarEstudiante(50);
        v.verificarIgual("N10 Eliminar raiz con dos hijos (50, sucesor 60)", Integer.valueOf(60), arbol.matriculaRaiz());
        v.verificar("N10b El ABB sigue siendo valido", arbol.esValido());

        SistemaSIGAC s3 = sistemaConDatos();
        v.verificarIgual("N11 Jerarquia Universidad > Facultad > Carrera > Estudiante",
                "UTA > FISEI > Software > 50", s3.getOrganizacion().caminoEstudiante(50));
        v.verificarIgual("N11b Altura del arbol general (4 niveles)", 4, s3.getOrganizacion().getArbol().altura());

        ServicioLaboratorio lab = s3.getLaboratorio();
        v.verificarIgual("N12a BFS desde PC1", "PC1, SW1, PC3, SRV1, PC2", ServicioLaboratorio.texto(lab.bfs("PC1")));
        v.verificarIgual("N12b DFS desde PC1", "PC1, SW1, SRV1, PC2, PC3", ServicioLaboratorio.texto(lab.dfs("PC1")));
        v.verificarIgual("N12c Seis equipos en la red", 6, lab.cantidadEquipos());

        lab.eliminarEquipo("SRV1");
        v.verificar("N13 Eliminar equipo borra sus aristas entrantes y salientes",
                !lab.existeEquipo("SRV1") && lab.cantidadConexiones() == 2
                        && ServicioLaboratorio.texto(lab.bfs("SW1")).equals("SW1"));

        v.verificarIgual("N14 Orden de recomendaciones para Ana", "Diego,Elena",
                s3.getSocial().recomendar("Ana").obtener(0).getNombre() + ","
                        + s3.getSocial().recomendar("Ana").obtener(1).getNombre());

        SistemaSIGAC s4 = sistemaConDatos();
        s4.eliminarEstudiante(70);
        s4.deshacer();
        v.verificar("N15 Deshacer eliminacion restaura en ABB, vector, lista y arbol general",
                s4.getEstudiantes().buscar(70) != null
                        && s4.getEstudiantes().buscarSecuencial(70) != null
                        && s4.getEstudiantes().buscarEnLista(70) != null
                        && s4.getOrganizacion().caminoEstudiante(70).equals("UTA > FISEI > TI > 70")
                        && s4.getEstudiantes().getAbb().esValido());

        s4.getEstudiantes().buscarSecuencial(80);
        int compSec = s4.getEstudiantes().getUltimasComparacionesSecuencial();
        s4.getEstudiantes().buscar(80);
        int compAbb = s4.getEstudiantes().getUltimasComparacionesABB();
        v.verificar("N16 Buscar 80: el ABB hace menos comparaciones (" + compAbb + ") que la secuencial (" + compSec + ")",
                compAbb < compSec);
    }

    private static void pruebasExtremas(Verificador v) {
        v.titulo("PRUEBAS EXTREMAS");

        VectorDinamico<Integer> grande = new VectorDinamico<>(1);
        for (int i = 0; i < 10000; i++) {
            grande.agregar(i);
        }
        v.verificar("E01 Vector crece de 1 a 10000 elementos",
                grande.tamanio() == 10000 && grande.obtener(9999) == 9999 && grande.capacidad() >= 10000);

        ArbolBinarioBusqueda degenerado = new ArbolBinarioBusqueda();
        for (int i = 1; i <= 1000; i++) {
            degenerado.insertar(new Estudiante(i, "E" + i, "Software"));
        }
        degenerado.buscar(1000);
        v.verificar("E02 ABB degenerado con 1000 matriculas ascendentes (altura 1000, 1000 comparaciones)",
                degenerado.altura() == 1000 && degenerado.getUltimasComparaciones() == 1000 && degenerado.esValido());

        ArbolBinarioBusqueda unico = new ArbolBinarioBusqueda();
        unico.insertar(new Estudiante(1, "Unico", "Software"));
        unico.eliminar(1);
        v.verificar("E03 ABB con un solo nodo queda vacio al eliminarlo", unico.estaVacio() && unico.tamanio() == 0);

        Cola<Integer> cola = new Cola<>();
        for (int i = 0; i < 1000; i++) {
            cola.encolar(i);
        }
        boolean enOrden = true;
        for (int i = 0; i < 1000; i++) {
            if (cola.desencolar() != i) {
                enOrden = false;
            }
        }
        v.verificar("E04 Cola con 1000 solicitudes mantiene el orden FIFO", enOrden && cola.estaVacia());

        SistemaSIGAC s = sistemaConDatos();
        v.verificarIgual("E05 BFS desde el equipo aislado PC4", "PC4", ServicioLaboratorio.texto(s.getLaboratorio().bfs("PC4")));
        v.verificarIgual("E05b Desde PC4 no se alcanza a 5 equipos", 5, s.getLaboratorio().noAlcanzables("PC4").tamanio());

        GrafoSocial gs = new GrafoSocial();
        gs.agregarUsuario("Solo");
        v.verificar("E06 Usuario sin amigos no recibe recomendaciones", gs.recomendar("Solo").estaVacio());

        gs.agregarUsuario("X");
        gs.agregarUsuario("Y");
        gs.agregarAmistad("Solo", "X");
        gs.agregarAmistad("Solo", "Y");
        gs.agregarAmistad("X", "Y");
        v.verificar("E07 Triangulo: todos son amigos directos, no hay recomendaciones", gs.recomendar("Solo").estaVacio());

        SistemaSIGAC s2 = sistemaConDatos();
        int[] todas = {50, 30, 70, 20, 40, 60, 80};
        for (int m : todas) {
            s2.eliminarEstudiante(m);
        }
        v.verificar("E08 Eliminar todos los estudiantes deja vacias todas las estructuras",
                s2.getEstudiantes().estaVacio() && s2.getEstudiantes().cantidadEnLista() == 0
                        && s2.getEstudiantes().getAbb().estaVacio()
                        && s2.getOrganizacion().getArbol().contarNodos() == 5);

        for (int i = 0; i < todas.length; i++) {
            s2.deshacer();
        }
        v.verificar("E09 Deshacer 7 veces restaura todo y vacia el historial",
                s2.getEstudiantes().cantidad() == 7 && s2.getAtencion().operacionesEnHistorial() == 0
                        && inorden(s2).equals("20, 30, 40, 50, 60, 70, 80"));
    }

    private static void pruebasErroneas(Verificador v) {
        v.titulo("PRUEBAS ERRONEAS");
        SistemaSIGAC s = sistemaConDatos();

        v.verificarExcepcion("R01 Matricula duplicada", IllegalArgumentException.class,
                () -> s.registrarEstudiante(new Estudiante(50, "Repetido", "Software")));
        v.verificar("R01b El duplicado no altera las estructuras",
                s.getEstudiantes().cantidad() == 7 && s.getEstudiantes().cantidadEnLista() == 7
                        && s.getEstudiantes().getAbb().tamanio() == 7);

        v.verificarExcepcion("R02 Estudiante nulo", IllegalArgumentException.class,
                () -> s.registrarEstudiante(null));
        v.verificarExcepcion("R03 Matricula negativa", IllegalArgumentException.class,
                () -> s.registrarEstudiante(new Estudiante(-5, "Negativo", "Software")));
        v.verificarExcepcion("R04 Nombre vacio", IllegalArgumentException.class,
                () -> s.registrarEstudiante(new Estudiante(91, "   ", "Software")));
        v.verificarExcepcion("R05 Carrera inexistente", IllegalArgumentException.class,
                () -> s.registrarEstudiante(new Estudiante(92, "Sin carrera", "Medicina")));
        v.verificar("R06 Buscar matricula inexistente devuelve null", s.getEstudiantes().buscar(999) == null);
        v.verificarExcepcion("R07 Eliminar matricula inexistente", IllegalArgumentException.class,
                () -> s.eliminarEstudiante(999));
        v.verificarExcepcion("R08 Desapilar pila vacia", IllegalStateException.class,
                () -> new Pila<String>().desapilar());
        v.verificarExcepcion("R09 Procesar sin solicitudes pendientes", IllegalStateException.class,
                () -> s.procesarSolicitud());
        v.verificarExcepcion("R10 Deshacer sin operaciones", IllegalStateException.class,
                () -> s.deshacer());
        v.verificarExcepcion("R11 Conectar a equipo inexistente", IllegalArgumentException.class,
                () -> s.getLaboratorio().conectar("PC1", "PC9", 1));
        v.verificarExcepcion("R12 Conexion duplicada", IllegalArgumentException.class,
                () -> s.getLaboratorio().conectar("PC1", "SW1", 5));
        v.verificarExcepcion("R13 Peso no positivo", IllegalArgumentException.class,
                () -> s.getLaboratorio().conectar("PC2", "PC4", 0));
        v.verificarExcepcion("R14 Conectar un equipo consigo mismo", IllegalArgumentException.class,
                () -> s.getLaboratorio().conectar("PC1", "PC1", 1));
        v.verificarExcepcion("R15 Eliminar conexion inexistente", IllegalArgumentException.class,
                () -> s.getLaboratorio().desconectar("PC4", "PC1"));
        v.verificarExcepcion("R16 BFS desde equipo inexistente", IllegalArgumentException.class,
                () -> s.getLaboratorio().bfs("PC99"));
        v.verificarExcepcion("R17a Amistad consigo mismo", IllegalArgumentException.class,
                () -> s.getSocial().agregarAmistad("Ana", "Ana"));
        v.verificarExcepcion("R17b Amistad duplicada", IllegalArgumentException.class,
                () -> s.getSocial().agregarAmistad("Beto", "Ana"));
        v.verificarExcepcion("R17c Recomendar a usuario inexistente", IllegalArgumentException.class,
                () -> s.getSocial().recomendar("Zoe"));
        v.verificarExcepcion("R18a Solicitud con estudiante inexistente", IllegalArgumentException.class,
                () -> s.crearSolicitud(999, "PC1", "x"));
        v.verificarExcepcion("R18b Solicitud con equipo inexistente", IllegalArgumentException.class,
                () -> s.crearSolicitud(50, "PC9", "x"));
        v.verificarExcepcion("R19 Equipo duplicado", IllegalArgumentException.class,
                () -> s.getLaboratorio().agregarEquipo("pc1", "PC"));
        v.verificarExcepcion("R20 Eliminar en ABB vacio", IllegalStateException.class,
                () -> new ArbolBinarioBusqueda().eliminar(10));
        v.verificarExcepcion("R21 Indice fuera de rango en el vector", IndexOutOfBoundsException.class,
                () -> new VectorDinamico<String>().obtener(0));
        v.verificarExcepcion("R22 Cargar el caso integrador dos veces", IllegalStateException.class,
                () -> s.cargarCasoIntegrador());

        // Solicitud de un estudiante que luego se elimina: se descarta al procesar
        s.crearSolicitud(60, "PC2", "Practica");
        s.eliminarEstudiante(60);
        v.verificar("R23 Solicitud de estudiante eliminado se descarta", s.procesarSolicitud().contains("descartada"));
    }

    public static void main(String[] args) {
        boolean ok = ejecutar();
        if (!ok) {
            System.exit(1);
        }
    }
}
