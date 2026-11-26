# SIGAC-UTA

Sistema Inteligente de Gestión Académica y Conectividad. Práctico integrador de Estructura de Datos, Ingeniería en Software, Universidad Técnica de Ambato.

El sistema maneja estudiantes, la jerarquía académica, solicitudes de laboratorio con historial para deshacer, la red de equipos del laboratorio y recomendaciones de contactos. Todas las estructuras están hechas a mano: no se usa `ArrayList`, `LinkedList`, `TreeMap`, `TreeSet`, `HashMap` ni librerías de grafos. Lo único de Java que se usa es `Scanner` para leer el teclado y las interfaces `Iterable`/`Iterator` para poder recorrer nuestras listas con un `for`.

## Requisitos

- JDK 11 o superior (lo probamos con JDK 21)
- VS Code con el Extension Pack for Java (opcional)

## Cómo compilar y ejecutar

Desde la carpeta del proyecto:

```bash
javac -d bin @fuentes.txt
java -cp bin app.Main
```

`fuentes.txt` tiene la lista de todos los `.java`, así el comando funciona igual en Windows (CMD o PowerShell), Linux y Mac.

Para correr solo las pruebas:

```bash
java -cp bin pruebas.CasoIntegrador
java -cp bin pruebas.PruebasSIGAC
```

También se pueden ejecutar desde el menú (opciones 6 y 7).

En VS Code basta con abrir la carpeta y darle "Run" a `src/app/Main.java`. El archivo `.vscode/settings.json` ya indica que el código está en `src`.

## Estructura del proyecto

```
SIGAC-UTA/
├── src/
│   ├── modelo/        Estudiante, Equipo, Usuario, Solicitud, Operacion, TipoOperacion, Recomendacion
│   ├── estructuras/   VectorDinamico, ListaEnlazada, Pila, Cola, ArbolGeneral, ArbolBinarioBusqueda,
│   │                  GrafoDirigido, GrafoSocial y sus nodos (Nodo, NodoGeneral, NodoABB, Vertice, Arista, NodoUsuario)
│   ├── servicios/     ServicioEstudiantes, ServicioAtencion, ServicioOrganizacion,
│   │                  ServicioLaboratorio, ServicioSocial y SistemaSIGAC (integración)
│   ├── pruebas/       Verificador, CasoIntegrador, PruebasSIGAC
│   └── app/Main.java  Menú en consola
├── docs/
│   ├── matriz-pruebas.md
│   └── contribuciones.md
├── fuentes.txt
└── README.md
```

## Módulos

| Módulo | Estructura | Dónde está |
|---|---|---|
| M1 Gestión de estudiantes | Vector y lista enlazada | `ServicioEstudiantes`, `VectorDinamico`, `ListaEnlazada` |
| M2 Atención e historial | Cola FIFO y pila LIFO | `ServicioAtencion`, `Cola`, `Pila` |
| M3 Organización académica | Árbol general y ABB | `ServicioOrganizacion`, `ArbolGeneral`, `ArbolBinarioBusqueda` |
| M4 Red de laboratorios | Grafo dirigido ponderado | `ServicioLaboratorio`, `GrafoDirigido` |
| M5 Recomendaciones | Grafo social no dirigido | `ServicioSocial`, `GrafoSocial` |
| M6 Integración | Todas | `SistemaSIGAC`, `Main`, paquete `pruebas` |

### Cómo se integran

- Un estudiante registrado queda al mismo tiempo en el vector, la lista enlazada, el ABB y el árbol general (debajo de su carrera). Los cuatro guardan el mismo objeto, así que un cambio se ve en todos.
- Registrar, actualizar y eliminar estudiantes guarda una operación en la pila. Deshacer aplica la operación contraria en todas las estructuras.
- Una solicitud de laboratorio solo se acepta si la matrícula existe en el ABB y el equipo existe en el grafo. Si el estudiante se elimina antes de que lo atiendan, la solicitud se descarta al procesarla.

## Convenciones (para que las pruebas den siempre lo mismo)

- **Dirección de las aristas:** la red de laboratorio es un grafo dirigido. `PC1 -> SW1` no crea `SW1 -> PC1`.
- **Peso de las aristas:** latencia en milisegundos, siempre mayor a 0. PC1→SW1 = 1, SW1→SRV1 = 2, SRV1→PC2 = 3, PC1→PC3 = 4.
- **Orden de vecinos:** BFS y DFS visitan los vecinos en el orden en que se agregaron las aristas (cada arista nueva va al final de la lista de adyacencia).
- **Eliminación en el ABB:** si el nodo tiene dos hijos se reemplaza por su **sucesor inorden** (el menor del subárbol derecho).
- **Red social:** la amistad es en los dos sentidos. Los amigos también se guardan en el orden en que se registran.
- **Desempate de recomendaciones:** si dos candidatos tienen los mismos amigos en común, va primero el que tiene el nombre menor alfabéticamente.
- **Carga inicial:** los datos del caso integrador no se guardan en la pila; el historial empieza vacío.
- **Comparación de ids y nombres:** sin importar mayúsculas (`pc1` = `PC1`).

## Caso integrador

Datos del examen: matrículas 50, 30, 70, 20, 40, 60, 80; red PC1 → SW1 → SRV1 → PC2, PC1 → PC3 y PC4 aislado; Ana amiga de Beto y Carla, Beto y Carla amigos de Diego, Carla amiga de Elena.

| # | Qué se pide | Resultado del programa |
|---|---|---|
| 1 | Inorden del ABB | 20, 30, 40, 50, 60, 70, 80 |
| 2 | Eliminar 30 | 30 tiene dos hijos (20 y 40), lo reemplaza 40. Inorden: 20, 40, 50, 60, 70, 80. Preorden: 50, 40, 20, 70, 60, 80 |
| 3 | Tres solicitudes FIFO | Se atienden #1, #2 y #3 en el orden en que llegaron |
| 4 | Dos operaciones LIFO | Se registra 90 y se actualiza 40; al deshacer sale primero la actualización y luego el registro |
| 5 | BFS desde PC1 | PC1, SW1, PC3, SRV1, PC2. No alcanzable: PC4 |
| 6 | Recomendación a Ana | Diego, 2 amigos en común (Beto y Carla) |
| 7 | Recomendación a Ana | Elena, 1 amigo en común (Carla) |
| 8 | Eliminar arista SW1 → SRV1 | BFS: PC1, SW1, PC3. No alcanzables: SRV1, PC2, PC4 |

El detalle está en `docs/matriz-pruebas.md`.

## Explicación de los algoritmos

**Búsqueda secuencial (vector y lista).** Se revisa elemento por elemento desde el inicio hasta encontrar la matrícula. Si hay n estudiantes, en el peor caso se hacen n comparaciones.

**Búsqueda en el ABB.** Se empieza en la raíz: si la matrícula buscada es menor se baja a la izquierda, si es mayor a la derecha. En cada paso se descarta una parte del árbol, por eso se hacen tantas comparaciones como la altura. Con los datos del examen el ABB tiene altura 3, entonces nunca pasa de 3 comparaciones, mientras que la secuencial llega a 7. La opción 7 del menú M1 muestra esta comparación para todos los estudiantes.

**Eliminación en el ABB.** Hay tres casos:
1. El nodo es hoja: se quita.
2. Tiene un solo hijo: el hijo ocupa su lugar.
3. Tiene dos hijos: se busca el sucesor (bajar una vez a la derecha y luego todo a la izquierda), se copia su dato en el nodo y se elimina el sucesor de su posición original, que siempre cae en el caso 1 o 2.

**Recorridos.** Preorden: raíz, izquierda, derecha. Inorden: izquierda, raíz, derecha (en un ABB sale ordenado). Posorden: izquierda, derecha, raíz.

**Árbol general.** Cada nodo tiene una lista enlazada de hijos. Para buscar se recorre en preorden. Para mostrarlo se imprime cada nodo con una sangría según su nivel.

**Pila para deshacer.** Cada operación se apila con una copia del estudiante antes y después del cambio. Al deshacer se saca la cima (la última operación) y se hace lo contrario: un registro se elimina, una eliminación se vuelve a registrar y una actualización recupera los datos anteriores.

**Cola de solicitudes.** Las solicitudes entran por el final y se atienden por el frente, así la primera que llegó es la primera que se atiende.

**BFS (búsqueda en anchura).** Se marca el origen y se mete en una cola. Mientras la cola no esté vacía se saca un equipo, se anota y se meten a la cola sus vecinos que todavía no se han visitado. Así se visitan primero los equipos más cercanos al origen. La cola es lo que garantiza ese orden por niveles.

**DFS (búsqueda en profundidad).** Desde el origen se va al primer vecino no visitado y se sigue bajando por ese camino hasta que no haya más; luego se regresa y se prueba el siguiente vecino. Está hecho con recursión.

**Equipos no alcanzables.** Se hace un BFS desde el origen y los equipos que quedan sin marcar son los no alcanzables. Al eliminar una arista se vuelve a correr el BFS y el resultado cambia.

**Eliminar un equipo.** Primero se recorren todos los equipos y se quita cualquier arista que llegue al equipo eliminado (aristas entrantes); luego se quita el vértice con sus aristas de salida. Si no se hiciera eso quedarían aristas apuntando a un equipo que ya no existe.

**Recomendaciones de segundo grado.** Para un usuario U:
1. Se recorre cada amigo A de U.
2. Se recorre cada amigo C de A.
3. Si C es el propio U o ya es amigo directo de U, se salta.
4. Si no, C es candidato y se le suma A como amigo en común.
5. Al final se ordenan los candidatos con inserción, de más a menos amigos en común.

Con Ana: por Beto aparece Diego; por Carla aparecen Diego otra vez y Elena. Diego queda con 2 y Elena con 1.

## Complejidad temporal

n = estudiantes, h = altura del ABB, V = equipos, E = conexiones, U = usuarios, d = amigos del usuario, g = grado promedio, c = candidatos.

| Operación | Estructura | Complejidad | Por qué |
|---|---|---|---|
| Agregar estudiante al final | Vector | O(1) amortizado | Solo copia el arreglo cuando se llena |
| Eliminar del vector | Vector | O(n) | Hay que mover los elementos a la izquierda |
| Búsqueda secuencial | Vector / lista | O(n) | Revisa uno por uno |
| Agregar al final | Lista enlazada | O(1) | Se guarda referencia al último nodo |
| Apilar / desapilar | Pila | O(1) | Siempre se trabaja en la cima |
| Encolar / desencolar | Cola | O(1) | Hay referencia al frente y al final |
| Insertar / buscar / eliminar | ABB | O(h): O(log n) promedio, O(n) peor caso | Se baja un nivel por comparación. Si las matrículas llegan ordenadas el árbol se vuelve una lista (prueba E02) |
| Recorridos pre/in/posorden | ABB | O(n) | Se visita cada nodo una vez |
| Buscar nodo | Árbol general | O(n) | Recorrido en preorden |
| Registrar estudiante (completo) | Sistema | O(n) | Domina la búsqueda de la carrera y el control de claves en el árbol general |
| Agregar arista | Grafo | O(V + grado) | Buscar los vértices y revisar si la arista ya existe |
| BFS / DFS | Grafo | O(V + E) | Cada equipo y cada conexión se revisan una vez |
| Equipos no alcanzables | Grafo | O(V + E) | Un BFS más una pasada por los vértices |
| Eliminar equipo | Grafo | O(V + E) | Hay que revisar las aristas de todos para quitar las entrantes |
| Recomendaciones | Grafo social | O(d·g·(d + c) + c²) | Dos ciclos anidados con búsquedas en listas, y el ordenamiento por inserción |

## Pruebas

- `CasoIntegrador`: los 8 resultados obligatorios (27 verificaciones).
- `PruebasSIGAC`: 22 normales, 10 extremas y 27 erróneas (59 verificaciones).

Las dos clases imprimen `[OK]` o `[FALLA]` por cada verificación y un resumen al final. La lista completa está en `docs/matriz-pruebas.md`.

## Autor

Jonathan Tenorio (sr632252-crypto). Detalle en `docs/contribuciones.md`.
