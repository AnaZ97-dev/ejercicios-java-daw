package RepasoExamen;

import java.util.Scanner;

/**
 * Un almacén dispone de 8 estanterías inteligentes, cada una con una capacidad
 * máxima de 10 kg.El almacén recibe cajas, cada una con un peso concreto, y
 * debe colocarlas siguiendo unas reglas de organización.
 *
 * @author anaza
 */
public class AlmacenCajas {

    //Se muestran las estanterias.
    public static void visualizarEstanterias(double[] array) {
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + ", ");
        }
        System.out.println("]");
    }

    //Se comprueba si todas las estanterias estan llenas (10 kg).
    public static boolean almacenLleno(double[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] < 10) {
                return false; // Todavia queda hueco en alguna.
            }
        }
        return true;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //DECLARACION VARIABLES
        Scanner sc = new Scanner(System.in);
        double[] array = new double[8];
        boolean negativo = false;
        double peso;

        //PROGRAMA Y PROCESO
        System.out.println("ALMACEN DE CAJAS INTELIGENTES");
        System.out.println("-----------------------------");

        do {
            System.out.print("\nPeso de la caja: ");
            peso = sc.nextDouble();

            //Se comprueba que el peso no sea menor, sino se sale del programa.
            if (peso < 0) {
                System.out.println("No puede ser.");
                negativo = true;

            //Se muestra que no acepta cajas tan pesadas. 
            } else if (peso > 10) {
                System.out.println("No acepta cajas tan pesadas.");

            } else {

                boolean cajaColocada = false;
                int i = 0;

                //Primera pasada: celda con menos de 5 kg y que no pase de 10.
                while (!cajaColocada && i < array.length) {
                    if (array[i] < 5 && array[i] + peso <= 10) {
                        array[i] += peso;
                        cajaColocada = true;
                    } else {
                        i++;
                    }
                }

                //Segunda pasada: cualquier celda donde quepa sin pasar de 10.
                if (!cajaColocada) {
                    i = 0;

                    while (!cajaColocada && i < array.length) {
                        if (array[i] + peso <= 10) {
                            array[i] += peso;
                            cajaColocada = true;
                        } else {
                            i++;
                        }
                    }

                }

                //Se muestra el resultado una sola vez.
                if (cajaColocada) {
                    visualizarEstanterias(array);
                } else {
                    System.out.println("No se puede colocar la caja.");
                }

            }

        } while (!negativo && !almacenLleno(array));

        //Se avisa que el almacen esta completo.
        if (almacenLleno(array)) {
            System.out.println("\nAlmacen completo.");
        }

        sc.close();
        System.out.println("\nFin del programa.");
    }
}
