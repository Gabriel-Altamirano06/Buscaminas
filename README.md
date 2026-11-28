# Buscaminas en Java

## Descripción del proyecto

Buscaminas es una aplicación desarrollada en Java que permite jugar al clásico juego de búsqueda de minas desde la consola. El objetivo es descubrir todas las casillas que no contienen minas.

El proyecto utiliza Programación Orientada a Objetos y el patrón Modelo-Vista-Controlador (MVC).

## Características principales

- Tablero de 10 filas X 10 columnas.
- Distribución aleatoria de 10 minas.
- Cálculo de minas adyacentes, incluyendo diagonales.
- Descubrimiento de casillas y expansión automática de espacios vacíos.
- Marcado y desmarcado de posibles minas.
- Control de movimientos del jugador.
- Detección de victoria y derrota.
- Guardado y recuperación de partidas.
- Manejo de excepciones para controlar entradas y acciones inválidas.

## Estructura del proyecto

El código está organizado en los siguientes paquetes:

- **ec.edu.ups:** contiene la clase principal `Juego.java`.
- **controlador:** contiene `ControladorJuego.java`, encargado de coordinar el funcionamiento del juego.
- **modelo:** contiene las clases `Casilla`, `Tablero`, `GeneradoMinas`, `Jugador` y `Partida`, además de las excepciones personalizadas.
- **vista:** contiene `VistaConsola.java`, encargada de mostrar el menú, las instrucciones y el tablero.
- **persistencia:** contiene `GestorArchivos.java`, encargado de guardar y cargar las partidas.

Las pruebas unitarias se encuentran en:

`test/ec/edu/ups/modelo/TableroTest.java`

## Requisitos

- Java JDK compatible con la configuración JavaSE-25 del proyecto.
- Eclipse.
- JUnit 5 para ejecutar las pruebas unitarias.

## Ejecución del programa

1. Abrir el proyecto en Eclipse.
2. Ubicar la clase `Juego.java` dentro del paquete `ec.edu.ups`.
3. Hacer clic derecho sobre el archivo.
4. Seleccionar **Run As y despues Java Application**.
5. Utilizar el menú principal para iniciar una partida.
## Comandos del juego

| Comando | Función |
|---|---|
| `D A5` | Descubrir la casilla A5. |
| `A5` | Descubrir directamente la casilla A5. |
| `M B7` | Marcar o desmarcar la casilla B7. |
| `G` | Guardar la partida actual. |
| `S` | Regresar al menú principal. |

Las filas se identifican con letras de la A a la J y las columnas con números del 1 al 10.

## Guardado de partidas

El programa utiliza serialización de objetos Java para conservar el estado del tablero y la información del jugador. Los datos se almacenan en el archivo `partida_buscaminas.dat`.

## Pruebas unitarias

El proyecto incorpora pruebas con JUnit 5 en `TableroTest.java`, que verifican la creación del tablero, la distribución de minas, el cálculo de minas adyacentes, el descubrimiento de casillas, el marcado, las coordenadas inválidas y las condiciones de victoria y derrota.