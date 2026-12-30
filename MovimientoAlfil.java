package RelE_EjerciciosAvanzados_Ana_Zafra;

import java.util.Scanner;

/**
 * Escribe un programa que, dada una posición en un tablero de ajedrez, nos diga
 * a qué casillas podría saltar un alfil que se encuentra en esa posición. Como
 * se indica en la figura, el alfil se mueve siempre en diagonal. El tablero
 * cuenta con 64 casillas. Las columnas se indican con las letras de la “a” a la
 * “h” y las filas se indican del 1 al 8.
 *
 * @author Zafra Vallejo, Ana.
 */
public class MovimientoAlfil {

    //PROCESO
    //Se carga el tablero unicamente con los espacios.
    public static void cargarTablero(String[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                tablero[i][j] = " - ";
            }
        }

    }

    //Se visualiza el tablero con los encabezados y con lo cargado anteriormente.
    public static void visualizarTablero(String[][] tablero) {
        System.out.println("  A   B   C   D   E   F   G   H");
        for (int i = 0; i < tablero.length; i++) {
            System.out.print(i + 1);
            for (int j = 0; j < tablero[i].length; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println("");
        }
    }

    //Se pide la posicion del alfil y se llama al metodo posicionesPosibles.
    public static void pedirPosicion(String[][] tablero, Scanner sc) {

        System.out.print("\n---Introduzca la posicion del alfil---");
        System.out.print("\nFila: ");
        int fila = sc.nextInt() - 1; // Se resta menos uno por la coordenada (0,0).
        System.out.print("Columna: ");
        char columnaLetra = sc.next().charAt(0);
        int columna = Character.toUpperCase(columnaLetra) - 'A'; //Resto la posicion con A para que coincida.

        tablero[fila][columna] = " A "; //Se asigna la posicion a " A " que es la representacion del alfil. 

        posicionesPosibles(tablero, fila, columna); //Se convoca aqui para poder utilizar la posicion del alfil.
    }

    //Se calculan las posiciones posibles y se muestra en pantalla tanto escrito como visual.
    public static void posicionesPosibles(String[][] tablero, int fila, int columna) {
        //Arriba-izquierda.
        int filaMovimiento = fila - 1;
        int columnaMovimiento = columna - 1;

        while (filaMovimiento >= 0 && columnaMovimiento >= 0) {
            tablero[filaMovimiento][columnaMovimiento] = " X ";
            filaMovimiento--;
            columnaMovimiento--;
        }

        //Arriba-derecha.
        filaMovimiento = fila - 1;
        columnaMovimiento = columna + 1;

        while (filaMovimiento >= 0 && columnaMovimiento < tablero[0].length) {
            tablero[filaMovimiento][columnaMovimiento] = " X ";
            filaMovimiento--;
            columnaMovimiento++;
        }

        //Abajo-derecha.
        filaMovimiento = fila + 1;
        columnaMovimiento = columna + 1;

        while (filaMovimiento < tablero.length && columnaMovimiento < tablero[0].length) {
            tablero[filaMovimiento][columnaMovimiento] = " X ";
            filaMovimiento++;
            columnaMovimiento++;
        }

        //Abajo-izquierda.
        filaMovimiento = fila + 1;
        columnaMovimiento = columna - 1;

        while (filaMovimiento < tablero.length && columnaMovimiento >= 0) {
            tablero[filaMovimiento][columnaMovimiento] = " X ";
            filaMovimiento++;
            columnaMovimiento--;
        }

        System.out.println("\nEl alfil puede moverse a las siguientes posiciones: ");

        //Se muestran las coordenadas de las posiciones posibles.
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {

                if (tablero[i][j].equals(" X ")) {
                    char letra = (char) ('A' + j);
                    System.out.print((i + 1) + "" + letra + " ");
                }

            }
        }

        System.out.println("");
        System.out.println("");
        
        visualizarTablero(tablero);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //DECLARACION VARIABLES
        Scanner sc = new Scanner(System.in);
        String[][] tablero = new String[8][8];

        //PROGRAMA
        System.out.println("MOVIMIENTOS ALFIL");
        System.out.println("-----------------");
        cargarTablero(tablero); //Se carga el tablero con los espacios marcados.
        visualizarTablero(tablero); //Se visualiza el tablero.
        pedirPosicion(tablero, sc); //Se pide la posicion del alfil para calcular los movimientos posibles.

        sc.close();
        System.out.println("\nFin del programa.");
    }

}
