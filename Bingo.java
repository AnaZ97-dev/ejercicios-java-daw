package RepasoExamen;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Programa que simula una partida de bingo con un unico carton.
 *
 * @author Zafra Vallejo, Ana.
 */

public class Bingo {

    //PROCESO
    //Se comprueba que la columna tiene los numneros suficientes.
    public static boolean columnaValida(int[][] matriz, int j) {

        //Si sumo toda la columna y sale -2, no es valida.
        int suma = matriz[0][j] + matriz[1][j] + matriz[2][j];
        if (suma == -2) {
            return false;
        } else {
            return true;
        }

    }

    //Se colocan los -1 en los espacios correspondientes.
    public static void ponerEspaciosBlanco(int[][] matriz) {

        int i = 0;
        int espaciosFila = 0;
        while (i < 3) {
            while (espaciosFila < 4) {
                int j = (int) (Math.random() * 9);
                if (matriz[i][j] != -1 && columnaValida(matriz, j)) {
                    matriz[i][j] = -1;
                    espaciosFila++;
                }
            }
            i++;
            espaciosFila = 0;
        }
    }

    //Se visualiza el carton.
    public static void visualizarCarton(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == -2) {
                    System.out.print(" X  ");
                } else {
                    System.out.printf("%2d  ", matriz[i][j]);
                }
            }
            System.out.println("");
        }
    }
    
    //Se comprueba si un numero ya esta en la columna.
    public static boolean numeroEnColumna(int[][] matriz, int j, int numero) {
        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i][j] == numero) {
                return true;
            }
        }
        return false;
    }

    //Se colocan los numeros del 1 al 89 aleatoriamente, sin repetir en la columna.
    public static void darValores(int[][] matriz) {
        int minimo = 1;
        int maximo = 9;
        int i = 0, j = 0;

        while (j < 9) {
            while (i < 3) {

                if (matriz[i][j] != -1) {
                    int numeroAPoner;
                    do {
                        numeroAPoner = (int) (minimo + Math.random() * (maximo - minimo + 1));
                    } while (numeroEnColumna(matriz, j, numeroAPoner));
                    matriz[i][j] = numeroAPoner;
                }
                i++;
            }
            i = 0;
            j++;
            minimo = minimo + 10;
            maximo = maximo + 10;
        }
    }

    //Se van sacando los numeros del 1 al 99 sin repetir.
    public static int sacarNumero(int[] numerosYaSalidos, int pointer) {

        boolean repetido = true;
        int numAleatorio = 1;
        while (repetido == true) {
            numAleatorio = (int) (1 + Math.random() * (99 - 1 + 1));
            repetido = false;
            for (int i = 0; i < pointer; i++) {
                if (numerosYaSalidos[i] == numAleatorio) {
                    repetido = true;
                }
            }
        }

        numerosYaSalidos[pointer] = numAleatorio;

        return numAleatorio;
    }

    //Se visualiza en un array los numeros ya salidos.
    public static void verArrayNumerosYaSalidos(int[] numerosYaSalidos, int pointer) {
        Arrays.sort(numerosYaSalidos, 0, pointer);
        for (int i = 0; i < pointer; i++) {
            System.out.print(numerosYaSalidos[i] + " ");
        }
        System.out.println("");
    }

    //Se tachan los numeros.
    public static void tacharNumero(int[][] matriz, int numSacado) {

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == numSacado) {
                    matriz[i][j] = -2;
                }
            }
        }
    }

    //Se comprueba que el carton esta completado.
    public static boolean cartonCompleto(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] > 0) {
                    return false; // todavía queda algún número sin tachar.
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        //DECLARACION VARIABLES
        Scanner sc = new Scanner(System.in);
        int[][] carton = new int[3][9];
        int[] numerosYaSalidos = new int[99];
        int pointer = 0;

        //PROGRAMA
        System.out.println("BINGO");
        System.out.println("-----");
        ponerEspaciosBlanco(carton); //Se colocan los espacios en blanco.
        darValores(carton); //Se dan los valores aleatoriamente.
        visualizarCarton(carton); //Se visualiza el carton.

        int opcion = -1;
        boolean bingo = false;

        do {
            System.out.print("\nQuieres sacar un numero? (Si es 1, No o salir es 0): ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                int numSacado = sacarNumero(numerosYaSalidos, pointer);
                pointer++;
                System.out.println("\nHa salido el " + numSacado);
                System.out.println("\nTodos los numeros que ya han salido: ");
                verArrayNumerosYaSalidos(numerosYaSalidos, pointer); //Se muestra los numeros salidos anteriormente.
                tacharNumero(carton, numSacado); //Se tacha el numero que acaba de salir si se encuentra en el carton.

                System.out.println("");
                visualizarCarton(carton); //Se muestra la actualizacion del carton.

                if (cartonCompleto(carton)) {
                    System.out.println("\nBINGO! Has ganado.");
                    bingo = true;
                }
            }
        } while (opcion != 0 && !bingo);

        sc.close();
        System.out.println("\nFin del programa.");
    }

}
