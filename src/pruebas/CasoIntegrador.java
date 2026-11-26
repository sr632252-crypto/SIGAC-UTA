package pruebas;

import estructuras.ArbolBinarioBusqueda;
import estructuras.VectorDinamico;
import modelo.Estudiante;
import modelo.Recomendacion;
import servicios.ServicioLaboratorio;
import servicios.SistemaSIGAC;

/**
 * Ejecuta los 8 resultados obligatorios del caso integrador del examen
 * sobre un sistema nuevo y verifica cada uno.
 */
public class CasoIntegrador {

    public static boolean ejecutar() {
        Verificador v = new Verificador();
        SistemaSIGAC sistema = new SistemaSIGAC();
        sistema.cargarCasoIntegrador();
        ArbolBinarioBusqueda abb = sistema.getEstudiantes().getAbb();

        System.out.println("CASO INTEGRADOR SIGAC-UTA");
        System.out.println("Matriculas insertadas en orden: 50, 30, 70, 20, 40, 60, 80");

        // 1. Inorden
        v.titulo("1. Recorrido inorden del ABB");
        v.verificarIgual("Inorden", "20, 30, 40, 50, 60, 70, 80", ArbolBinarioBusqueda.matriculas(abb.inorden()));
        System.out.println("Preorden:  " + ArbolBinarioBusqueda.matriculas(abb.preorden()));
        System.out.println("Posorden:  " + ArbolBinarioBusqueda.matriculas(abb.posorden()));

        // 2. Eliminar 30 (tiene dos hijos: 20 y 40 -> lo reemplaza su sucesor 40)
        v.titulo("2. Eliminar matricula 30 (politica: sucesor inorden)");
        sistema.eliminarEstudiante(30);
        v.verificarIgual("Inorden despues de eliminar 30", "20, 40, 50, 60, 70, 80",
                ArbolBinarioBusqueda.matriculas(abb.inorden()));
        v.verificarIgual("Preorden despues de eliminar 30", "50, 40, 20, 70, 60, 80",
                ArbolBinarioBusqueda.matriculas(abb.preorden()));
        v.verificar("El ABB conserva su propiedad", abb.esValido());
        v.verificar("La matricula 30 ya no se encuentra", sistema.getEstudiantes().buscar(30) == null);
        v.verificar("La 30 tambien salio del vector y de la lista",
                sistema.getEstudiantes().buscarSecuencial(30) == null && sistema.getEstudiantes().buscarEnLista(30) == null);

        // 3. Tres solicitudes FIFO
        v.titulo("3. Procesar tres solicitudes FIFO");
        sistema.crearSolicitud(50, "PC1", "Practica de Java");
        sistema.crearSolicitud(40, "PC2", "Proyecto de grafos");
        sistema.crearSolicitud(70, "PC3", "Consulta de base de datos");
        System.out.print(sistema.getAtencion().verSolicitudes());
        String r1 = sistema.procesarSolicitud();
        String r2 = sistema.procesarSolicitud();
        String r3 = sistema.procesarSolicitud();
        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);
        v.verificar("Primera atendida es la #1", r1.startsWith("Atendida solicitud #1"));
        v.verificar("Segunda atendida es la #2", r2.startsWith("Atendida solicitud #2"));
        v.verificar("Tercera atendida es la #3", r3.startsWith("Atendida solicitud #3"));
        v.verificarIgual("Cola vacia al final", 0, sistema.getAtencion().solicitudesPendientes());

        // 4. Dos operaciones LIFO
        v.titulo("4. Recuperar dos operaciones LIFO");
        sistema.registrarEstudiante(new Estudiante(90, "Paula Rivera", "TI"));
        sistema.actualizarEstudiante(40, "Andres Chicaiza Ruiz", "Software");
        System.out.println("Ultimas dos operaciones (la cima primero):");
        System.out.print(sistema.getAtencion().verUltimasOperaciones(2));
        String d1 = sistema.deshacer();
        String d2 = sistema.deshacer();
        System.out.println(d1);
        System.out.println(d2);
        v.verificar("Primero se deshace la actualizacion (ultima en entrar)", d1.contains("Actualizacion"));
        v.verificar("Despues se deshace el registro de 90", d2.contains("Registro") && d2.contains("90"));
        v.verificarIgual("Nombre de 40 restaurado", "Andres Chicaiza", sistema.getEstudiantes().buscar(40).getNombre());
        v.verificar("La matricula 90 ya no existe", sistema.getEstudiantes().buscar(90) == null);
        v.verificarIgual("En la pila queda solo la eliminacion de 30", 1, sistema.getAtencion().operacionesEnHistorial());

        // 5. BFS desde PC1
        ServicioLaboratorio lab = sistema.getLaboratorio();
        v.titulo("5. BFS desde PC1 y equipos no alcanzables");
        System.out.print(lab.mostrarRed());
        v.verificarIgual("BFS desde PC1", "PC1, SW1, PC3, SRV1, PC2", ServicioLaboratorio.texto(lab.bfs("PC1")));
        v.verificarIgual("DFS desde PC1", "PC1, SW1, SRV1, PC2, PC3", ServicioLaboratorio.texto(lab.dfs("PC1")));
        v.verificarIgual("No alcanzables desde PC1", "PC4", ServicioLaboratorio.texto(lab.noAlcanzables("PC1")));

        // 6 y 7. Recomendaciones para Ana
        v.titulo("6 y 7. Recomendaciones para Ana");
        System.out.print(sistema.getSocial().reporteRecomendaciones("Ana"));
        VectorDinamico<Recomendacion> recs = sistema.getSocial().recomendar("Ana");
        v.verificarIgual("Cantidad de recomendaciones", 2, recs.tamanio());
        v.verificarIgual("6. Primera recomendacion", "Diego", recs.obtener(0).getNombre());
        v.verificarIgual("6. Diego tiene dos amigos en comun", 2, recs.obtener(0).getCantidadEnComun());
        v.verificarIgual("7. Segunda recomendacion", "Elena", recs.obtener(1).getNombre());
        v.verificarIgual("7. Elena tiene un amigo en comun", 1, recs.obtener(1).getCantidadEnComun());
        boolean sinDirectos = true;
        for (int i = 0; i < recs.tamanio(); i++) {
            String n = recs.obtener(i).getNombre();
            if (n.equals("Ana") || n.equals("Beto") || n.equals("Carla")) {
                sinDirectos = false;
            }
        }
        v.verificar("No se recomienda a Ana ni a sus amigos directos", sinDirectos);

        // 8. Eliminar arista SW1 -> SRV1
        v.titulo("8. Eliminar la arista SW1 -> SRV1");
        System.out.println("Antes:   " + lab.reporteConectividad("PC1").replace("\n", " | "));
        lab.desconectar("SW1", "SRV1");
        System.out.println("Despues: " + lab.reporteConectividad("PC1").replace("\n", " | "));
        v.verificarIgual("BFS desde PC1 despues", "PC1, SW1, PC3", ServicioLaboratorio.texto(lab.bfs("PC1")));
        v.verificarIgual("No alcanzables despues", "SRV1, PC2, PC4", ServicioLaboratorio.texto(lab.noAlcanzables("PC1")));
        v.verificar("SRV1 sigue llegando a PC2 (solo se quito una arista)", ServicioLaboratorio.texto(lab.bfs("SRV1")).equals("SRV1, PC2"));

        v.resumen();
        return v.todoCorrecto();
    }

    public static void main(String[] args) {
        boolean ok = ejecutar();
        if (!ok) {
            System.exit(1);
        }
    }
}
