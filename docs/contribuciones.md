# Contribuciones – SIGAC-UTA

Universidad Técnica de Ambato · Ingeniería en Software · Tercer nivel · Estructura de Datos

## Autor

| Estudiante | Usuario de GitHub | Trabajo realizado |
|---|---|---|
| Jonathan Tenorio | sr632252-crypto | Todo el proyecto: módulos M1 a M6, pruebas y documentación |

## Trabajo por módulo

| Módulo | Archivos |
|---|---|
| M1 Estudiantes | `estructuras/Nodo.java`, `estructuras/VectorDinamico.java`, `estructuras/ListaEnlazada.java`, `modelo/Estudiante.java`, `servicios/ServicioEstudiantes.java` |
| M2 Atención e historial | `estructuras/Pila.java`, `estructuras/Cola.java`, `modelo/Solicitud.java`, `modelo/Operacion.java`, `modelo/TipoOperacion.java`, `servicios/ServicioAtencion.java` |
| M3 Organización académica | `estructuras/NodoGeneral.java`, `estructuras/ArbolGeneral.java`, `estructuras/NodoABB.java`, `estructuras/ArbolBinarioBusqueda.java`, `servicios/ServicioOrganizacion.java` |
| M4 Red de laboratorios | `estructuras/Vertice.java`, `estructuras/Arista.java`, `estructuras/GrafoDirigido.java`, `modelo/Equipo.java`, `servicios/ServicioLaboratorio.java` |
| M5 Recomendaciones | `estructuras/NodoUsuario.java`, `estructuras/GrafoSocial.java`, `modelo/Usuario.java`, `modelo/Recomendacion.java`, `servicios/ServicioSocial.java` |
| M6 Integración y pruebas | `servicios/SistemaSIGAC.java`, `app/Main.java`, `pruebas/Verificador.java`, `pruebas/CasoIntegrador.java`, `pruebas/PruebasSIGAC.java` |

## Historial de commits

El trabajo se subió en commits por partes, en este orden, para que el proyecto compile en cada paso:

1. Estructura inicial del proyecto
2. Vector dinámico, lista enlazada y modelo Estudiante (M1)
3. Pila y cola con nodos enlazados (M2)
4. Modelos de solicitud y operaciones reversibles (M2)
5. Árbol general para la jerarquía académica (M3)
6. ABB con eliminación por sucesor inorden y recorridos (M3)
7. Grafo dirigido ponderado con BFS, DFS y no alcanzables (M4)
8. Grafo social y recomendaciones de segundo grado (M5)
9. Servicios de estudiantes y organización académica
10. Servicios de atención, laboratorio y red social
11. Integración en SistemaSIGAC y carga del caso integrador (M6)
12. Menú interactivo en consola (M6)
13. Pruebas del caso integrador y pruebas normales, extremas y erróneas
14. README, matriz de pruebas y contribuciones
15. Salidas de ejecución y capturas

Se pueden ver en: https://github.com/sr632252-crypto/SIGAC-UTA/commits/main

## Cómo actualizar el repositorio

```bash
git add .
git commit -m "Describe el cambio realizado"
git push
```

## Preparación para la comprobación individual

**¿Cómo se elimina un nodo del ABB con dos hijos?** Se busca el sucesor inorden (un paso a la derecha y luego todo a la izquierda), se copia su estudiante en el nodo que se quiere borrar y luego se elimina el sucesor del subárbol derecho. Como el sucesor no tiene hijo izquierdo, esa segunda eliminación es un caso simple. Así el inorden sigue ordenado. Ejemplo: al eliminar 30, su sucesor es 40.

**¿Por qué el BFS usa una cola?** Porque hay que visitar primero todos los vecinos del origen y después los vecinos de esos vecinos. La cola atiende en el mismo orden en que se agregaron, entonces se recorre por niveles. Con una pila el recorrido se iría en profundidad. El equipo se marca como visitado al encolarlo para no meterlo dos veces.

**¿Cómo se excluyen los amigos directos en las recomendaciones?** Al revisar a cada amigo de un amigo se pregunta si es el mismo usuario o si ya está en la lista de amigos del usuario (`usuario.getAmigos().contiene(posible)`). Si es así se salta con `continue` y no se cuenta como candidato.

**¿Cómo se eliminan las aristas entrantes a un vértice?** En una lista de adyacencia cada vértice solo guarda sus aristas de salida, así que para encontrar las que llegan al equipo hay que recorrer todos los vértices y en cada uno buscar una arista cuyo destino sea el equipo a eliminar. Se quitan esas aristas y al final se borra el vértice. Por eso cuesta O(V + E).
