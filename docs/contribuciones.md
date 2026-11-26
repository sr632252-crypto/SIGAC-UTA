# Contribuciones – SIGAC-UTA

Universidad Técnica de Ambato · Ingeniería en Software · Tercer nivel · Estructura de Datos

## Integrantes y responsabilidades

> Reemplazar los nombres de los integrantes 2 a 5 y ajustar la tabla si el grupo repartió el trabajo de otra forma. Lo importante es que cada persona suba lo que realmente hizo.

| Integrante | Módulo | Archivos a cargo |
|---|---|---|
| Jonathan Tenorio | M6 Integración y pruebas | `servicios/SistemaSIGAC.java`, `app/Main.java`, `pruebas/*`, `README.md`, `docs/matriz-pruebas.md` |
| Integrante 2 | M1 Estudiantes | `estructuras/Nodo.java`, `estructuras/VectorDinamico.java`, `estructuras/ListaEnlazada.java`, `modelo/Estudiante.java`, `servicios/ServicioEstudiantes.java` |
| Integrante 3 | M2 Atención e historial | `estructuras/Pila.java`, `estructuras/Cola.java`, `modelo/Solicitud.java`, `modelo/Operacion.java`, `modelo/TipoOperacion.java`, `servicios/ServicioAtencion.java` |
| Integrante 4 | M3 Organización académica | `estructuras/NodoGeneral.java`, `estructuras/ArbolGeneral.java`, `estructuras/NodoABB.java`, `estructuras/ArbolBinarioBusqueda.java`, `servicios/ServicioOrganizacion.java` |
| Integrante 5 | M4 y M5 Grafos | `estructuras/Vertice.java`, `estructuras/Arista.java`, `estructuras/GrafoDirigido.java`, `estructuras/NodoUsuario.java`, `estructuras/GrafoSocial.java`, `modelo/Equipo.java`, `modelo/Usuario.java`, `modelo/Recomendacion.java`, `servicios/ServicioLaboratorio.java`, `servicios/ServicioSocial.java` |

## Guía para subir el proyecto a GitHub

### 1. Crear el repositorio (lo hace una sola persona)

1. En GitHub: **New repository**, nombre `SIGAC-UTA`, público, sin README (ya lo tenemos).
2. En **Settings > Collaborators** agregar a los demás integrantes con su usuario de GitHub.

### 2. Configurar Git en cada computadora (una sola vez)

```bash
git config --global user.name "Nombre Apellido"
git config --global user.email "correo-de-su-cuenta-de-github@ejemplo.com"
```

El correo debe ser el mismo de la cuenta de GitHub; si no, los commits no aparecen en el perfil del integrante y el docente no los puede contar.

### 3. Subir la base del proyecto (líder)

```bash
cd SIGAC-UTA
git init
git branch -M main
git add .gitignore .vscode fuentes.txt README.md
git commit -m "Estructura inicial del proyecto y README"
git remote add origin https://github.com/USUARIO/SIGAC-UTA.git
git push -u origin main
```

### 4. Trabajo de cada integrante (en su propia rama)

```bash
git clone https://github.com/USUARIO/SIGAC-UTA.git
cd SIGAC-UTA
git checkout -b feature/m1-estudiantes
# copiar o escribir los archivos de su módulo
git add src/estructuras/VectorDinamico.java src/estructuras/ListaEnlazada.java src/estructuras/Nodo.java
git commit -m "Agrega vector dinamico y lista enlazada"
git push -u origin feature/m1-estudiantes
```

Después, en GitHub: **Compare & pull request** → otro integrante lo revisa → **Merge**.

Antes de empezar cada sesión de trabajo, traer los cambios de los demás:

```bash
git checkout main
git pull
git checkout feature/m1-estudiantes
git merge main
```

### 5. Orden recomendado para que el proyecto compile en cada merge

1. M1 (`Nodo`, `ListaEnlazada`, `VectorDinamico`, `Estudiante`): el resto depende de la lista enlazada.
2. M2 y M3 (pueden ir en paralelo).
3. M4 y M5.
4. M6 (`SistemaSIGAC`, `Main`, pruebas) cuando ya estén los servicios.

Antes de cada push, compilar:

```bash
javac -d bin @fuentes.txt
```

### 6. Buenas prácticas

- Commits pequeños y con un mensaje que diga qué cambió (no "cambios" o "avance").
- No subir la carpeta `bin/` (ya está en `.gitignore`).
- Si hay conflicto en un merge, resolverlo juntos y compilar antes de hacer push.

## Ejemplos de commits por integrante

Son ejemplos; cada uno debe escribir mensajes según lo que de verdad hizo.

**Jonathan Tenorio (M6)**
```
Agrega clase SistemaSIGAC que integra los servicios
Registra operaciones en la pila al registrar, actualizar y eliminar
Implementa deshacer para registro, actualizacion y eliminacion
Valida estudiante y equipo al crear una solicitud de laboratorio
Agrega carga de datos del caso integrador
Crea menu principal y submenus de M1 a M5
Agrega lectura segura de enteros en el menu
Agrega Verificador para las pruebas sin JUnit
Agrega pruebas del caso integrador (8 resultados)
Agrega pruebas normales, extremas y erroneas
Documenta README y matriz de pruebas
```

**Integrante 2 (M1)**
```
Agrega nodo generico y lista enlazada simple
Agrega vector dinamico que duplica su capacidad
Crea modelo Estudiante con equals por matricula
Implementa registro de estudiantes con rechazo de duplicados
Agrega busqueda secuencial con conteo de comparaciones
Implementa eliminacion segura en vector, lista, ABB y arbol general
Agrega comparacion entre busqueda secuencial y ABB
```

**Integrante 3 (M2)**
```
Implementa pila LIFO con nodos enlazados
Implementa cola FIFO con referencia al frente y al final
Crea modelos Solicitud y Operacion
Agrega servicio de atencion con cola de solicitudes
Agrega consulta de las ultimas operaciones sin desapilar
```

**Integrante 4 (M3)**
```
Implementa arbol general con lista de hijos
Agrega jerarquia UTA > FISEI > carreras
Agrega busqueda, camino y mover nodo en el arbol general
Implementa insercion y busqueda en el ABB
Implementa eliminacion en ABB con sucesor inorden
Agrega recorridos preorden, inorden y posorden
```

**Integrante 5 (M4 y M5)**
```
Implementa grafo dirigido con listas de adyacencia y pesos
Agrega validaciones de aristas duplicadas, lazos y pesos
Implementa BFS usando la cola del proyecto
Implementa DFS recursivo
Agrega deteccion de equipos no alcanzables
Elimina aristas entrantes al borrar un equipo
Implementa grafo social no dirigido
Implementa recomendaciones de segundo grado ordenadas por amigos en comun
```

## Preparación para la comprobación individual

**¿Cómo se elimina un nodo del ABB con dos hijos?** Se busca el sucesor inorden (un paso a la derecha y luego todo a la izquierda), se copia su estudiante en el nodo que se quiere borrar y luego se elimina el sucesor del subárbol derecho. Como el sucesor no tiene hijo izquierdo, esa segunda eliminación es un caso simple. Así el inorden sigue ordenado. Ejemplo: al eliminar 30, su sucesor es 40.

**¿Por qué el BFS usa una cola?** Porque hay que visitar primero todos los vecinos del origen y después los vecinos de esos vecinos. La cola atiende en el mismo orden en que se agregaron, entonces se recorre por niveles. Con una pila el recorrido se iría en profundidad. El equipo se marca como visitado al encolarlo para no meterlo dos veces.

**¿Cómo se excluyen los amigos directos en las recomendaciones?** Al revisar a cada amigo de un amigo se pregunta si es el mismo usuario o si ya está en la lista de amigos del usuario (`usuario.getAmigos().contiene(posible)`). Si es así se salta con `continue` y no se cuenta como candidato.

**¿Cómo se eliminan las aristas entrantes a un vértice?** En una lista de adyacencia cada vértice solo guarda sus aristas de salida, así que para encontrar las que llegan al equipo hay que recorrer todos los vértices y en cada uno buscar una arista cuyo destino sea el equipo a eliminar. Se quitan esas aristas y al final se borra el vértice. Por eso cuesta O(V + E).
