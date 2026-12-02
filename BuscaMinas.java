package RepasoExamen;

import java.util.Scanner;

/**
 * Desarrolla una aplicación Java que, utilizando Arrays bidimensionales,
 * permita recrear una versión simplificada del Buscaminas, enfocada en la
 * gestión de vecinos y límites del tablero.
 *
 * @author anaza
 */
public class BuscaMinas {

    //PROCESO
    //Se carga el tablero del usuario con guiones.
    public static void cargarTableroUsuario(String[][] tableroUsuario) {
        for (int i = 0; i < tableroUsuario.length; i++) {
            for (int j = 0; j < tableroUsuario[i].length; j++) {
                tableroUsuario[i][j] = " - ";
            }
        }

    }

    //Se visualiza el tablero del usuario.
    public static void visualizarTableroUsuario(String[][] tableroUsuario) {
        System.out.println("  1   2   3   4   5   6   7   8");
        for (int i = 0; i < tableroUsuario.length; i++) {
            System.out.print((i + 1) + "");
            for (int j = 0; j < tableroUsuario[i].length; j++) {
                System.out.print(tableroUsuario[i][j] + " ");
            }
            System.out.println("");
        }
    }

    //Se carga el tablero de las minas teniendo en cuanta los limites y los espacios libres.
    public static void cargarTableroMinas(String[][] tableroMinas) {
        for (int i = 0; i < tableroMinas.length; i++) {
            for (int j = 0; j < tableroMinas[i].length; j++) {
                tableroMinas[i][j] = " - ";
            }
        }

        int minasColocadas = 0;
        int totalMinas = 8;

        while (minasColocadas < totalMinas) {

            //Valores que no salgan de los limites del tablero.
            int fila = (int) (0 + Math.random() * (tableroMinas.length - 1 - 0 + 1));
            int columna = (int) (0 + Math.random() * (tableroMinas[0].length - 1 - 0 + 1));

            //Asignacion de la posicion si hay un espacio libre en el tablero.
            if (tableroMinas[fila][columna].equals(" - ")) {
                tableroMinas[fila][columna] = " * ";
                minasColocadas++;
            }
        }

    }

    //Para comprobar la posicion de las minas.
    public static void visualizarTableroMinas(String[][] tableroMinas) {
        System.out.println("  1   2   3   4   5   6   7   8");
        for (int i = 0; i < tableroMinas.length; i++) {
            System.out.print((i + 1) + "");
            for (int j = 0; j < tableroMinas[i].length; j++) {
                System.out.print(tableroMinas[i][j] + " ");
            }
            System.out.println("");
        }
    }

    //Se indica las coordenadas a seleccionar y se cuentan las minas adyacentes, visualizando el numero en la posicion.
    public static void seleccionarPosicion(String[][] tableroMinas, String[][] tableroUsuario, Scanner sc) {

        boolean juegoActivo = true;
        int fila, columna;

        do {

            do {
                System.out.print("Introduce la fila: ");
                fila = sc.nextInt();
                System.out.print("Introduce la columna: ");
                columna = sc.nextInt();

            } while (fila < 1 || fila > tableroMinas.length || columna < 1 || columna > tableroMinas[0].length);

            //Se pasa a indice del array (0-7).
            fila--;
            columna--;

            if (tableroMinas[fila][columna].equals(" * ")) {

                System.out.println("\nBoom! Has encontrado una mina.");
                System.out.println("\n---TABLERO MINAS---");
                visualizarTableroMinas(tableroMinas);
                juegoActivo = false;

            } else {

                int contadorMinas = 0;

                //arriba
                if (fila > 0 && tableroMinas[fila - 1][columna].equals(" * ")) {
                    contadorMinas++;
                }

                //derecha
                if (columna < tableroMinas[0].length - 1 && tableroMinas[fila][columna + 1].equals(" * ")) {
                    contadorMinas++;
                }

                //abajo
                 if (fila < tableroMinas.length - 1 && tableroMinas[fila + 1][columna].equals(" * ")) {
                    contadorMinas++;
                }

                //izquierda
                if (columna > 0 && tableroMinas[fila][columna - 1].equals(" * ")) {
                    contadorMinas++;
                }

                System.out.println("\nNumero minas adyacentes: " + contadorMinas);

                tableroUsuario[fila][columna] = " " + contadorMinas + " ";

                visualizarTableroUsuario(tableroUsuario);

            }

        } while (juegoActivo == true);

    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //DECLARACION VARIABLES
        Scanner sc = new Scanner(System.in);
        String[][] tableroUsuario = new String[8][8];
        String[][] tableroMinas = new String[8][8];

        //PROGRAMA
        System.out.println("BUSCAMINAS SIMPLIFICADO");
        System.out.println("-----------------------");

        System.out.println("\nCargando tablero minas...");
        cargarTableroMinas(tableroMinas); //Se carga el tablero de las minas.

        System.out.println("\n---TABLERO USUARIO---");
        cargarTableroUsuario(tableroUsuario); //Se carga el tablero con los espacios.
        visualizarTableroUsuario(tableroUsuario); //Se visualiza el tablero.

        System.out.println("");

        seleccionarPosicion(tableroMinas, tableroUsuario, sc); //Se selecciona la posicion deseada.

        sc.close();
        System.out.println("\nFin del programa.");
    }

}
