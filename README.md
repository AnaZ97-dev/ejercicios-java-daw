# Ejercicios de Programación en Java (DAW)

Repositorio con ejercicios de programación en Java realizados durante el ciclo de Desarrollo de Aplicaciones Web (DAW). Los archivos se mantienen sueltos en la raíz como clases independientes para facilitar su consulta.

## 🛠️ Tecnologías y Herramientas
* **Lenguaje:** Java (JDK 17)
* **IDE:** Apache NetBeans
* **Entorno:** Consola de texto

## 🎯 Ejercicios Incluidos

1. `AlmacenCajas.java` — Almacén de cajas
   * **Conceptos:** Arrays, lógica de negocio, reparto y equilibrio de carga.
   * **Descripción:** Simula un almacén con estanterías que colocan cajas de distinto peso siguiendo reglas de equilibrio.

2. `Bingo.java` — Cartón de bingo
   * **Conceptos:** Arrays, matrices, números aleatorios, lógica de juego.
   * **Descripción:** Genera, tacha y comprueba líneas o bingo en un cartón.

3. `BuscaMinas.java` — Buscaminas simplificado
   * **Conceptos:** Matrices bidimensionales, gestión de vecinos, límites del tablero.
   * **Descripción:** Tablero 8x8 con minas aleatorias y recuento de minas adyacentes.

4. `ConversorDecimalOctal.java` — Conversor decimal a octal
   * **Conceptos:** Bucle `while`, operador módulo (`%`), división entera.
   * **Descripción:** Convierte un entero decimal positivo a su equivalente en base octal.

5. `DiaSemanaNacimiento.java` — Día de la semana de nacimiento
   * **Conceptos:** `LocalDate`, `DateTimeFormatter`, validación en bucle, `Locale`.
   * **Descripción:** Valida una fecha de nacimiento y devuelve el día de la semana en español.

6. `ExpresionesFisicasMatematicas.java` — Expresiones físicas y matemáticas
   * **Conceptos:** Entrada con `Scanner`, tipos primitivos (`int`, `float`, `double`), casting, `enum`.
   * **Descripción:** Calcula expresiones físicas y matemáticas (área de un círculo, fuerza peso) y aproxima el valor de Pi.

7. `FormacionRomana.java` — Formación romana
   * **Conceptos:** Bucles `while` y `for` anidados, `Math.sqrt()`.
   * **Descripción:** Simula formaciones militares en línea o en cuadrado según el número de soldados.

8. `GestionDeTeatros.java` — Gestión de teatros *(requiere librería externa)*
   * **Conceptos:** Instanciación, constructores, métodos de instancia.
   * **Descripción:** Gestiona teatros, entradas y ocupación apoyándose en clases del curso.

9. `ManipulacionDeCadenas.java` — Manipulación de cadenas
   * **Conceptos:** Métodos de `String` (`trim`, `substring`, `replace`, `length`, `charAt`, `contains`), operador ternario.
   * **Descripción:** Aplica transformaciones sobre cadenas y comprueba si terminan en consonante.

10. `MaquinaExpendedora.java` — Máquina expendedora
    * **Conceptos:** `switch`, `if-else`, validación de datos, cálculo de cambio.
    * **Descripción:** Simula una máquina de bebidas con selección, cobro y devolución de cambio.

11. `MenuVolumen.java` — Menú de volúmenes
    * **Conceptos:** `do-while`, `switch`, fórmulas geométricas.
    * **Descripción:** Menú interactivo para calcular el volumen de cubo, cilindro o esfera.

12. `MovimientoAlfil.java` — Movimiento de alfil
    * **Conceptos:** Matrices, bucles `while`, control de límites.
    * **Descripción:** Calcula las casillas diagonales accesibles para un alfil en un tablero.

13. `ParesEImpares.java` — Pares e impares
    * **Conceptos:** `for`, módulo (`%`), acumuladores.
    * **Descripción:** Recorre los números del 10 al 60 sumando pares y multiplicando impares.

14. `SimulacionDeDados.java` — Simulación de dados *(requiere librería externa)*
    * **Conceptos:** Objetos, llamadas a métodos, reglas de juego.
    * **Descripción:** Simula tiradas y resultados utilizando clases de la tarea.

## 🚀 Cómo ejecutar
1. Clona el repositorio y abre los archivos en Apache NetBeans, IntelliJ o Eclipse.
2. Ejecuta cada clase como una aplicación Java.
3. Sigue las instrucciones que aparecerán en la consola.

> **Nota sobre dependencias y paquetes:** `GestionDeTeatros.java` y `SimulacionDeDados.java` (procedentes de `tarea03`) dependen de la librería externa `libtarea3` del profesor, que no se incluye en este repositorio. Para mantener los archivos independientes en la raíz, se han omitido las declaraciones de paquete de entrega.
