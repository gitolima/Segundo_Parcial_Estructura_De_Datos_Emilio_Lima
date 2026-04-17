Examen Parcial - Estructura de Datos

Información del Estudiante
- Nombre: Carlos Emilio Lima Ordoñez
- Carné: 202500147
- Curso: Estructuras de Datos
- Catedrático: Ing. Brandon Chitay

Descripción del Proyecto
Este proyecto consiste en la implementación de una lista doblemente enlazada circular en Java. Cada nodo contiene un dato entero, una referencia al nodo anterior y una referencia al nodo siguiente. Al ser circular, el último nodo apunta al primero y el primero apunta al último.

Operaciones implementadas:
- Insertar al inicio
- Insertar al final
- Eliminar al inicio
- Eliminar al final
- Buscar elemento
- Imprimir la lista
- Menú interactivo

Video Explicativo
- Enlace al video: https://youtu.be/G20r9AEZbmY

Instrucciones de Compilación y Ejecución
Abra la terminal en la carpeta del proyecto y ejecute:

```bash
javac Nodo.java ListaDobleCircular.java Main.java
java Main
```

Resultados
Ejemplo de ejecución:

```text
LISTA DOBLEMENTE ENLAZADA CIRCULAR

1. Insertar al inicio
2. Insertar al final
3. Eliminar al inicio
4. Eliminar al final
5. Buscar elemento
6. Imprimir lista
7. Salir

Seleccione una opción: 1
Ingrese el dato a insertar al inicio: 10
Elemento 10 insertado al inicio.
Lista: 10 <-> (circular -> 10)

Seleccione una opción: 2
Ingrese el dato a insertar al final: 20
Elemento 20 insertado al final.
Lista: 10 <-> 20 <-> (circular -> 10)

Seleccione una opción: 1
Ingrese el dato a insertar al inicio: 5
Elemento 5 insertado al inicio.
Lista: 5 <-> 10 <-> 20 <-> (circular -> 5)

Seleccione una opción: 5
Ingrese el elemento a buscar: 20
Resultado: Elemento encontrado.

Seleccione una opción: 4
Elemento 20 eliminado al final.
Lista: 5 <-> 10 <-> (circular -> 5)

Seleccione una opción: 3
Elemento 5 eliminado al inicio.
Lista: 10 <-> (circular -> 10)

Seleccione una opción: 6
Lista: 10 <-> (circular -> 10)
```

Estructura del Proyecto
| Archivo | Descripción |
|---------|-------------|
| `Nodo.java` | Clase que representa cada nodo de la lista 
| `ListaDobleCircular.java` | Clase que contiene todas las operaciones de la lista doblemente enlazada circular
| `Main.java` | Clase principal con el menú interactivo para probar el programa.
| `README.md` | Documento con la descripción, instrucciones, resultados y enlace al video.
