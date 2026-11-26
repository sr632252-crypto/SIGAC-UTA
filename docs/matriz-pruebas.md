# Matriz de pruebas – SIGAC-UTA

Las pruebas están en `src/pruebas`. Se ejecutan con:

```bash
javac -d bin @fuentes.txt
java -cp bin pruebas.CasoIntegrador
java -cp bin pruebas.PruebasSIGAC
```

o con las opciones 6 y 7 del menú. Cada prueba usa un sistema nuevo cargado con los datos del caso integrador, salvo las que prueban una estructura sola.

Resultado de la última ejecución: **CasoIntegrador 27/27** y **PruebasSIGAC 59/59**, sin fallas.

## 1. Caso integrador obligatorio

| # | Acción | Entrada | Resultado esperado | Obtenido |
|---|---|---|---|---|
| 1 | Inorden del ABB | Inserción 50, 30, 70, 20, 40, 60, 80 | 20, 30, 40, 50, 60, 70, 80 | Aprobada |
| 1b | Preorden / posorden (informativo) | Mismo ABB | 50, 30, 20, 40, 70, 60, 80 / 20, 40, 30, 60, 80, 70, 50 | Aprobada |
| 2 | Eliminar 30 (dos hijos) | `eliminarEstudiante(30)` | Inorden 20, 40, 50, 60, 70, 80; preorden 50, 40, 20, 70, 60, 80; ABB válido; 30 no está en ABB, vector ni lista | Aprobada |
| 3 | Tres solicitudes FIFO | (50, PC1), (40, PC2), (70, PC3) | Se atienden #1, #2, #3 en ese orden; la cola queda vacía | Aprobada |
| 4 | Dos operaciones LIFO | Registrar 90 y actualizar nombre de 40, luego deshacer 2 veces | Primero se deshace la actualización, luego el registro; 40 recupera su nombre, 90 desaparece; en la pila queda solo la eliminación de 30 | Aprobada |
| 5 | BFS desde PC1 | Red del examen | BFS: PC1, SW1, PC3, SRV1, PC2. DFS: PC1, SW1, SRV1, PC2, PC3. No alcanzable: PC4 | Aprobada |
| 6 | Recomendar a Ana | Red social del examen | Diego en primer lugar con 2 amigos en común (Beto, Carla) | Aprobada |
| 7 | Recomendar a Ana | Red social del examen | Elena en segundo lugar con 1 amigo en común (Carla); no aparecen Ana, Beto ni Carla | Aprobada |
| 8 | Eliminar arista | `desconectar("SW1", "SRV1")` | Antes: 5 alcanzables, no alcanzable PC4. Después: BFS PC1, SW1, PC3; no alcanzables SRV1, PC2, PC4 | Aprobada |

## 2. Pruebas normales

| ID | Módulo | Descripción | Resultado esperado | Obtenido |
|---|---|---|---|---|
| N01 | M1 | Vector: agregar a, b, c y eliminar la posición 1 | [a, c] | Aprobada |
| N02 | M1 | Lista: agregar 2, 3 al final, 1 al inicio, eliminar 3, agregar 4 | [1, 2, 4] | Aprobada |
| N03 | M2 | Pila: apilar 1, 2, 3 y desapilar tres veces | 3, 2, 1 | Aprobada |
| N04 | M2 | Cola: encolar 1, 2, 3 y desencolar tres veces | 1, 2, 3 | Aprobada |
| N05 | M1 | Registrar 55 y buscar en ABB, vector y lista | Los tres devuelven el mismo objeto | Aprobada |
| N06 | M3 | Cambiar la carrera de 55 a TI | Camino UTA > FISEI > TI > 55 | Aprobada |
| N07a | M3 | Preorden del ABB | 50, 30, 20, 40, 70, 60, 80 | Aprobada |
| N07b | M3 | Inorden del ABB | 20, 30, 40, 50, 60, 70, 80 | Aprobada |
| N07c | M3 | Posorden del ABB | 20, 40, 30, 60, 80, 70, 50 | Aprobada |
| N08 | M3 | Eliminar hoja (20) | Inorden 30, 40, 50, 60, 70, 80 | Aprobada |
| N09 | M3 | Eliminar nodo con un hijo (30, después de quitar 20) | Preorden 50, 40, 70, 60, 80 | Aprobada |
| N10 | M3 | Eliminar raíz con dos hijos (50) | Nueva raíz 60 (sucesor inorden) | Aprobada |
| N10b | M3 | Validar ABB después de N10 | Inorden estrictamente creciente | Aprobada |
| N11 | M3 | Camino del estudiante 50 en el árbol general | UTA > FISEI > Software > 50 | Aprobada |
| N11b | M3 | Altura del árbol general | 4 niveles | Aprobada |
| N12a | M4 | BFS desde PC1 | PC1, SW1, PC3, SRV1, PC2 | Aprobada |
| N12b | M4 | DFS desde PC1 | PC1, SW1, SRV1, PC2, PC3 | Aprobada |
| N12c | M4 | Cantidad de equipos | 6 | Aprobada |
| N13 | M4 | Eliminar equipo SRV1 | Se borran SW1→SRV1 (entrante) y SRV1→PC2 (saliente); quedan 2 conexiones | Aprobada |
| N14 | M5 | Orden de recomendaciones de Ana | Diego, Elena | Aprobada |
| N15 | M2 | Eliminar 70 y deshacer | 70 vuelve al ABB, vector, lista y árbol general (bajo TI) | Aprobada |
| N16 | M1 | Comparar búsqueda de 80 | ABB hace menos comparaciones que la secuencial (2 contra 6) | Aprobada |

## 3. Pruebas extremas

| ID | Módulo | Descripción | Resultado esperado | Obtenido |
|---|---|---|---|---|
| E01 | M1 | Vector con capacidad 1 al que se le agregan 10 000 elementos | Tamaño 10 000, último = 9999 | Aprobada |
| E02 | M3 | ABB con 1000 matrículas en orden ascendente (árbol degenerado) | Altura 1000, buscar 1000 toma 1000 comparaciones, ABB válido | Aprobada |
| E03 | M3 | ABB de un solo nodo, eliminarlo | Árbol vacío, tamaño 0 | Aprobada |
| E04 | M2 | Encolar y desencolar 1000 solicitudes | Mismo orden de entrada, cola vacía | Aprobada |
| E05 | M4 | BFS desde el equipo aislado PC4 | Solo PC4 | Aprobada |
| E05b | M4 | No alcanzables desde PC4 | 5 equipos | Aprobada |
| E06 | M5 | Recomendar a un usuario sin amigos | Lista vacía | Aprobada |
| E07 | M5 | Triángulo donde todos son amigos | Lista vacía (todos son directos) | Aprobada |
| E08 | M1 | Eliminar los 7 estudiantes | Vector, lista y ABB vacíos; el árbol general solo conserva UTA, FISEI y las 3 carreras | Aprobada |
| E09 | M2 | Deshacer 7 veces después de E08 | Vuelven los 7 estudiantes, inorden correcto, pila vacía | Aprobada |

## 4. Pruebas erróneas

| ID | Módulo | Entrada inválida | Resultado esperado | Obtenido |
|---|---|---|---|---|
| R01 | M1 | Registrar matrícula 50 otra vez | Error "La matricula 50 ya esta registrada" | Aprobada |
| R01b | M1 | Revisar estructuras después de R01 | Siguen con 7 estudiantes | Aprobada |
| R02 | M1 | Registrar `null` | Error "El estudiante no puede ser nulo" | Aprobada |
| R03 | M1 | Matrícula -5 | Error "La matricula debe ser un numero positivo" | Aprobada |
| R04 | M1 | Nombre en blanco | Error "El nombre no puede estar vacio" | Aprobada |
| R05 | M3 | Carrera "Medicina" | Error "No existe la carrera" | Aprobada |
| R06 | M1 | Buscar 999 | Devuelve null (no encontrado) | Aprobada |
| R07 | M1 | Eliminar 999 | Error "No existe un estudiante con matricula 999" | Aprobada |
| R08 | M2 | Desapilar pila vacía | Error "La pila esta vacia" | Aprobada |
| R09 | M2 | Procesar con la cola vacía | Error "No hay solicitudes pendientes" | Aprobada |
| R10 | M2 | Deshacer sin historial | Error "No hay operaciones para deshacer" | Aprobada |
| R11 | M4 | Conectar PC1 con PC9 (no existe) | Error "No existe el equipo: PC9" | Aprobada |
| R12 | M4 | Conectar PC1 → SW1 otra vez | Error "La conexion ya existe" | Aprobada |
| R13 | M4 | Peso 0 | Error "El peso debe ser mayor a 0" | Aprobada |
| R14 | M4 | Conectar PC1 → PC1 | Error "no se puede conectar consigo mismo" | Aprobada |
| R15 | M4 | Eliminar PC4 → PC1 (no existe) | Error "No existe la conexion" | Aprobada |
| R16 | M4 | BFS desde PC99 | Error "No existe el equipo" | Aprobada |
| R17a | M5 | Amistad Ana – Ana | Error "no puede ser amigo de si mismo" | Aprobada |
| R17b | M5 | Amistad Beto – Ana (ya existe) | Error "ya son amigos" | Aprobada |
| R17c | M5 | Recomendar a "Zoe" | Error "No existe el usuario" | Aprobada |
| R18a | M6 | Solicitud de matrícula 999 | Error "No existe un estudiante" | Aprobada |
| R18b | M6 | Solicitud para PC9 | Error "No existe el equipo" | Aprobada |
| R19 | M4 | Agregar equipo "pc1" | Error "El equipo PC1 ya existe" | Aprobada |
| R20 | M3 | Eliminar en un ABB vacío | Error "El ABB esta vacio" | Aprobada |
| R21 | M1 | `obtener(0)` en vector vacío | `IndexOutOfBoundsException` | Aprobada |
| R22 | M6 | Cargar el caso integrador dos veces | Error "solo se cargan en un sistema vacio" | Aprobada |
| R23 | M6 | Solicitud de 60, luego se elimina 60 y se procesa | La solicitud se descarta | Aprobada |

## 5. Pruebas manuales del menú

| Acción en el menú | Resultado esperado |
|---|---|
| Escribir letras donde se pide un número | "Debe ingresar un numero entero." y vuelve a pedir |
| M1 > 1 con matrícula 50 | Error de duplicado antes de pedir el nombre |
| M1 > 4 y responder N | "Eliminacion cancelada." |
| M1 > 4 y responder S, luego M2 > 5 | El estudiante vuelve a aparecer |
| M2 > 1 con equipo PC9 | Error "No existe el equipo: PC9" |
| M4 > 4 (SW1, SRV1) y luego M4 > 8 (PC1) | No alcanzables: SRV1, PC2, PC4 |
| M5 > 6 con Zoe | Error "No existe el usuario: Zoe" |
| Opción 9 en el menú principal | "Opcion no valida." |

## 6. Capturas de ejecución

Capturas tomadas en VS Code ejecutando el proyecto (Windows, JDK 25 del Extension Pack for Java).

**Caso integrador (27/27)**

![Caso integrador parte 1](capturas/01-caso-integrador-parte1.png)
![Caso integrador parte 2](capturas/02-caso-integrador-parte2.png)

**Pruebas normales, extremas y erróneas (59/59)**

![Pruebas normales](capturas/03-pruebas-normales.png)
![Pruebas extremas](capturas/04-pruebas-extremas.png)
![Pruebas erroneas](capturas/05-pruebas-erroneas.png)

**Menú principal**

![Menu principal](capturas/06-menu-principal.png)

También están las salidas completas en texto:

- `capturas/salida-caso-integrador.txt`
- `capturas/salida-pruebas.txt`
- `capturas/salida-menu.txt` (recorrido por los menús M1 a M5)
