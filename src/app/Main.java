package app;

import estructuras.ArbolBinarioBusqueda;
import estructuras.ListaEnlazada;
import modelo.Estudiante;
import modelo.Solicitud;
import pruebas.CasoIntegrador;
import pruebas.PruebasSIGAC;
import servicios.ServicioLaboratorio;
import servicios.SistemaSIGAC;

import java.util.Scanner;

/**
 * Menu en consola del Sistema Inteligente de Gestion Academica y Conectividad (SIGAC-UTA).
 */
public class Main {

    private static final Scanner teclado = new Scanner(System.in);
    private static final SistemaSIGAC sistema = new SistemaSIGAC();

    public static void main(String[] args) {
        sistema.cargarCasoIntegrador();
        System.out.println("SIGAC-UTA - Sistema Inteligente de Gestion Academica y Conectividad");
        System.out.println("Se cargaron los datos del caso integrador (7 estudiantes, 6 equipos, 5 usuarios).");

        int opcion;
        do {
            System.out.println();
            System.out.println("========== MENU PRINCIPAL ==========");
            System.out.println("1. Gestion de estudiantes (M1)");
            System.out.println("2. Atencion e historial (M2)");
            System.out.println("3. Organizacion academica (M3)");
            System.out.println("4. Red de laboratorios (M4)");
            System.out.println("5. Recomendaciones sociales (M5)");
            System.out.println("6. Ejecutar caso integrador del examen");
            System.out.println("7. Ejecutar pruebas (normales, extremas y erroneas)");
            System.out.println("0. Salir");
            opcion = leerEntero("Opcion: ");
            switch (opcion) {
                case 1: menuEstudiantes(); break;
                case 2: menuAtencion(); break;
                case 3: menuOrganizacion(); break;
                case 4: menuLaboratorio(); break;
                case 5: menuSocial(); break;
                case 6: CasoIntegrador.ejecutar(); break;
                case 7: PruebasSIGAC.ejecutar(); break;
                case 0: System.out.println("Hasta luego."); break;
                default: System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    // ===================== M1 =====================
    private static void menuEstudiantes() {
        int op;
        do {
            System.out.println();
            System.out.println("--- M1. Gestion de estudiantes ---");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Buscar por matricula");
            System.out.println("3. Actualizar estudiante");
            System.out.println("4. Eliminar estudiante");
            System.out.println("5. Listar (vector)");
            System.out.println("6. Listar (lista enlazada)");
            System.out.println("7. Comparar busqueda secuencial vs ABB");
            System.out.println("0. Volver");
            op = leerEntero("Opcion: ");
            try {
                switch (op) {
                    case 1: registrarEstudiante(); break;
                    case 2: buscarEstudiante(); break;
                    case 3: actualizarEstudiante(); break;
                    case 4: eliminarEstudiante(); break;
                    case 5: System.out.print(sistema.getEstudiantes().listarVector()); break;
                    case 6: System.out.print(sistema.getEstudiantes().listarLista()); break;
                    case 7: System.out.print(sistema.getEstudiantes().compararTodas()); break;
                    case 0: break;
                    default: System.out.println("Opcion no valida.");
                }
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (op != 0);
    }

    private static void registrarEstudiante() {
        int matricula = leerEntero("Matricula: ");
        if (sistema.getEstudiantes().buscar(matricula) != null) {
            throw new IllegalArgumentException("La matricula " + matricula + " ya esta registrada");
        }
        String nombre = leerTexto("Nombre: ");
        String carrera = elegirCarrera();
        sistema.registrarEstudiante(new Estudiante(matricula, nombre, carrera));
        System.out.println("Estudiante registrado.");
    }

    private static void buscarEstudiante() {
        int matricula = leerEntero("Matricula: ");
        Estudiante e = sistema.getEstudiantes().buscar(matricula);
        System.out.println(e == null ? "No existe un estudiante con esa matricula." : "Encontrado: " + e);
        System.out.println(sistema.getEstudiantes().compararBusqueda(matricula));
    }

    private static void actualizarEstudiante() {
        int matricula = leerEntero("Matricula: ");
        Estudiante actual = sistema.getEstudiantes().obtener(matricula);
        System.out.println("Datos actuales: " + actual);
        String nombre = leerTexto("Nuevo nombre (Enter para mantener): ");
        if (nombre.isEmpty()) {
            nombre = actual.getNombre();
        }
        System.out.println("Nueva carrera:");
        String carrera = elegirCarrera();
        sistema.actualizarEstudiante(matricula, nombre, carrera);
        System.out.println("Estudiante actualizado.");
    }

    // Eliminacion segura: se muestra el estudiante y se pide confirmacion
    private static void eliminarEstudiante() {
        int matricula = leerEntero("Matricula a eliminar: ");
        Estudiante e = sistema.getEstudiantes().obtener(matricula);
        String r = leerTexto("Se eliminara " + e + ". Confirmar (S/N): ");
        if (r.equalsIgnoreCase("S")) {
            sistema.eliminarEstudiante(matricula);
            System.out.println("Estudiante eliminado. Se puede deshacer desde el menu 2.");
        } else {
            System.out.println("Eliminacion cancelada.");
        }
    }

    private static String elegirCarrera() {
        ListaEnlazada<String> carreras = sistema.getOrganizacion().carreras();
        for (int i = 0; i < carreras.tamanio(); i++) {
            System.out.println("  " + (i + 1) + ". " + carreras.obtener(i));
        }
        int n = leerEntero("Carrera (numero): ");
        if (n < 1 || n > carreras.tamanio()) {
            throw new IllegalArgumentException("Numero de carrera no valido");
        }
        return carreras.obtener(n - 1);
    }

    // ===================== M2 =====================
    private static void menuAtencion() {
        int op;
        do {
            System.out.println();
            System.out.println("--- M2. Atencion e historial ---");
            System.out.println("1. Nueva solicitud de laboratorio");
            System.out.println("2. Ver solicitudes pendientes (FIFO)");
            System.out.println("3. Procesar siguiente solicitud");
            System.out.println("4. Ver ultimas operaciones (LIFO)");
            System.out.println("5. Deshacer ultima operacion");
            System.out.println("0. Volver");
            op = leerEntero("Opcion: ");
            try {
                switch (op) {
                    case 1:
                        int m = leerEntero("Matricula del estudiante: ");
                        String eq = leerTexto("Equipo (ej. PC1): ");
                        String motivo = leerTexto("Motivo: ");
                        Solicitud s = sistema.crearSolicitud(m, eq, motivo);
                        System.out.println("Solicitud en cola: " + s);
                        break;
                    case 2: System.out.print(sistema.getAtencion().verSolicitudes()); break;
                    case 3: System.out.println(sistema.procesarSolicitud()); break;
                    case 4:
                        int n = leerEntero("Cuantas operaciones mostrar: ");
                        System.out.print(sistema.getAtencion().verUltimasOperaciones(n));
                        break;
                    case 5: System.out.println(sistema.deshacer()); break;
                    case 0: break;
                    default: System.out.println("Opcion no valida.");
                }
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (op != 0);
    }

    // ===================== M3 =====================
    private static void menuOrganizacion() {
        int op;
        ArbolBinarioBusqueda abb = sistema.getEstudiantes().getAbb();
        do {
            System.out.println();
            System.out.println("--- M3. Organizacion academica ---");
            System.out.println("1. Mostrar jerarquia (arbol general)");
            System.out.println("2. Agregar facultad");
            System.out.println("3. Agregar carrera");
            System.out.println("4. Recorridos del ABB (preorden, inorden, posorden)");
            System.out.println("5. Insertar estudiante en el ABB");
            System.out.println("6. Buscar estudiante en el ABB");
            System.out.println("7. Eliminar estudiante del ABB");
            System.out.println("8. Datos del ABB (tamanio, altura, raiz)");
            System.out.println("0. Volver");
            op = leerEntero("Opcion: ");
            try {
                switch (op) {
                    case 1: System.out.print(sistema.getOrganizacion().mostrarJerarquia()); break;
                    case 2:
                        String fac = leerTexto("Clave de la facultad (ej. FCA): ");
                        String descF = leerTexto("Nombre de la facultad: ");
                        sistema.getOrganizacion().agregarFacultad(fac, descF);
                        System.out.println("Facultad agregada.");
                        break;
                    case 3:
                        System.out.println("Facultades: " + sistema.getOrganizacion().facultades());
                        String f = leerTexto("Facultad: ");
                        String car = leerTexto("Clave de la carrera: ");
                        String descC = leerTexto("Nombre de la carrera: ");
                        sistema.getOrganizacion().agregarCarrera(f, car, descC);
                        System.out.println("Carrera agregada.");
                        break;
                    case 4:
                        if (abb.estaVacio()) {
                            System.out.println("El ABB esta vacio.");
                        } else {
                            System.out.println("Preorden: " + ArbolBinarioBusqueda.matriculas(abb.preorden()));
                            System.out.println("Inorden:  " + ArbolBinarioBusqueda.matriculas(abb.inorden()));
                            System.out.println("Posorden: " + ArbolBinarioBusqueda.matriculas(abb.posorden()));
                        }
                        break;
                    case 5: registrarEstudiante(); break;
                    case 6:
                        int mb = leerEntero("Matricula: ");
                        Estudiante e = abb.buscar(mb);
                        System.out.println(e == null ? "No encontrado" : "Encontrado: " + e
                                + " | camino: " + sistema.getOrganizacion().caminoEstudiante(mb));
                        System.out.println("Comparaciones en el ABB: " + abb.getUltimasComparaciones());
                        break;
                    case 7: eliminarEstudiante(); break;
                    case 8:
                        System.out.println("Tamanio: " + abb.tamanio() + " | Altura: " + abb.altura()
                                + " | Raiz: " + abb.matriculaRaiz() + " | Valido: " + abb.esValido());
                        break;
                    case 0: break;
                    default: System.out.println("Opcion no valida.");
                }
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (op != 0);
    }

    // ===================== M4 =====================
    private static void menuLaboratorio() {
        int op;
        ServicioLaboratorio lab = sistema.getLaboratorio();
        do {
            System.out.println();
            System.out.println("--- M4. Red de laboratorios ---");
            System.out.println("1. Mostrar red");
            System.out.println("2. Agregar equipo");
            System.out.println("3. Agregar conexion (arista dirigida con peso)");
            System.out.println("4. Eliminar conexion");
            System.out.println("5. Eliminar equipo");
            System.out.println("6. Recorrido BFS");
            System.out.println("7. Recorrido DFS");
            System.out.println("8. Equipos no alcanzables");
            System.out.println("0. Volver");
            op = leerEntero("Opcion: ");
            try {
                switch (op) {
                    case 1: System.out.print(lab.mostrarRed()); break;
                    case 2:
                        String id = leerTexto("Id del equipo: ");
                        String tipo = leerTexto("Tipo (PC, Switch, Servidor...): ");
                        lab.agregarEquipo(id, tipo);
                        System.out.println("Equipo agregado.");
                        break;
                    case 3:
                        String o = leerTexto("Origen: ");
                        String d = leerTexto("Destino: ");
                        int peso = leerEntero("Peso (latencia en ms): ");
                        lab.conectar(o, d, peso);
                        System.out.println("Conexion agregada.");
                        break;
                    case 4:
                        String o2 = leerTexto("Origen: ");
                        String d2 = leerTexto("Destino: ");
                        lab.desconectar(o2, d2);
                        System.out.println("Conexion eliminada.");
                        break;
                    case 5:
                        String ide = leerTexto("Id del equipo: ");
                        lab.eliminarEquipo(ide);
                        System.out.println("Equipo y sus conexiones eliminados.");
                        break;
                    case 6:
                        String ob = leerTexto("Origen: ");
                        System.out.println("BFS: " + ServicioLaboratorio.texto(lab.bfs(ob)));
                        break;
                    case 7:
                        String od = leerTexto("Origen: ");
                        System.out.println("DFS: " + ServicioLaboratorio.texto(lab.dfs(od)));
                        break;
                    case 8:
                        String on = leerTexto("Origen: ");
                        System.out.println(lab.reporteConectividad(on));
                        break;
                    case 0: break;
                    default: System.out.println("Opcion no valida.");
                }
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (op != 0);
    }

    // ===================== M5 =====================
    private static void menuSocial() {
        int op;
        do {
            System.out.println();
            System.out.println("--- M5. Recomendaciones sociales ---");
            System.out.println("1. Mostrar red social");
            System.out.println("2. Agregar usuario");
            System.out.println("3. Registrar amistad");
            System.out.println("4. Eliminar amistad");
            System.out.println("5. Ver amigos de un usuario");
            System.out.println("6. Recomendar contactos");
            System.out.println("0. Volver");
            op = leerEntero("Opcion: ");
            try {
                switch (op) {
                    case 1: System.out.print(sistema.getSocial().mostrarRed()); break;
                    case 2:
                        sistema.getSocial().agregarUsuario(leerTexto("Nombre: "));
                        System.out.println("Usuario agregado.");
                        break;
                    case 3:
                        sistema.getSocial().agregarAmistad(leerTexto("Usuario 1: "), leerTexto("Usuario 2: "));
                        System.out.println("Amistad registrada.");
                        break;
                    case 4:
                        sistema.getSocial().eliminarAmistad(leerTexto("Usuario 1: "), leerTexto("Usuario 2: "));
                        System.out.println("Amistad eliminada.");
                        break;
                    case 5:
                        System.out.println("Amigos: " + sistema.getSocial().amigosDe(leerTexto("Usuario: ")));
                        break;
                    case 6:
                        System.out.print(sistema.getSocial().reporteRecomendaciones(leerTexto("Usuario: ")));
                        break;
                    case 0: break;
                    default: System.out.println("Opcion no valida.");
                }
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (op != 0);
    }

    // ===================== Lectura de datos =====================
    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (!teclado.hasNextLine()) {
                System.out.println();
                System.exit(0);
            }
            String linea = teclado.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero entero.");
            }
        }
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        if (!teclado.hasNextLine()) {
            System.out.println();
            System.exit(0);
        }
        return teclado.nextLine().trim();
    }
}
