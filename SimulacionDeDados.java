package tarea03;

import libtarea3.Dado;

/**
 * Ejercicio 2: Uso de la clase Dado
 *
 * @author Ana Zafra Vallejo
 */
public class SimulacionDeDados {

    public static void main(String[] args) {

        //----------------------------------------------
        //          Declaración de variables 
        //----------------------------------------------
        //Constantes
        // Variables de entrada (dados y puntuación máxima)
        byte t1 = 0;
        byte t2 = 0;
        byte t3 = 0;
        int puntuacionMaxima;

        // Variables de salida
        // Variables auxiliares
        int sumaAcumulada = 0;
        int dadoGanador;
        byte puntosUltimaTirada;
        Dado dadoGanadorObj = null;

        // Clase Scanner para petición de datos de entrada (no es necesario)
        //----------------------------------------------
        //                Entrada de datos 
        //----------------------------------------------
        //En realidad no hay entrada de datos como tal, pero podemos considerar
        //el número máximo como información de entrada ya que variará el
        //comportamiento del programa.
        //1. Cálculo del número aleatorio de puntos (entre 30 y 60)
        puntuacionMaxima = (int) (30 + Math.random() * (60 - 30 + 1));

        //----------------------------------------------
        //                 Procesamiento
        //----------------------------------------------  
        //2. Creación de 3 dados (jugadores) de 6 caras
        Dado dado1 = new Dado(6);
        Dado dado2 = new Dado(6);
        Dado dado3 = new Dado(6);

        //3. Lanzamiento de los dados y acumulación de las puntuaciones
        //3.1 Lanzamos cada uno de los dados y mostramos las puntuaciones
        //Utilizamos los métodos de la clase para contar los lanzamientos   
        //3.2 Utilizando los métodos de la clase, acumulamos las puntuaciones
        //de todos los dados en todos los lanzamientos.
        //4. Comprobación de cuál de los dados ha sido el ganador y consulta de
        //todas sus tiradas
        //----------------------------------------------
        //      Salida de resultados
        //----------------------------------------------
        System.out.println("LANZAMIENTO DE DADOS");
        System.out.println("----------------------------------------");
        System.out.printf("Número máximo de puntos: %d", puntuacionMaxima);

        System.out.println("\n\n                 DADO1   DADO2   DADO3");

        //Bucle para el numero de lanzamientos hasta llegar al valor maximo.
        while (sumaAcumulada < puntuacionMaxima) {

            t1 = dado1.lanzar();
            t2 = dado2.lanzar();
            t3 = dado3.lanzar();

            sumaAcumulada += t1 + t2 + t3;

            System.out.printf("\nLanzamiento nº %d:  %d       %d       %d", dado1.getNumeroLanzamientos(), t1, t2, t3);

        }

        //Estructura de control condicional para evaluar el dado ganador con su ultima tirada. 
        //Referencia Dado a objeto ganador para llamar a getSerieHistoricaLanzamientos()
        dadoGanador = 1;
        puntosUltimaTirada = t1;
        dadoGanadorObj = dado1;

        if (t2 > puntosUltimaTirada) {
            dadoGanador = 2;
            puntosUltimaTirada = t2;
            dadoGanadorObj = dado2;
        }
        if (t3 > puntosUltimaTirada) {
            dadoGanador = 3;
            puntosUltimaTirada = t3;
            dadoGanadorObj = dado3;
        }

        System.out.printf("\n\nJuego Terminado. La suma de los lanzamientos es: %d.", sumaAcumulada);
        System.out.printf("\nEl ganador es el dado %d con %d puntos en la última jugada.", dadoGanador, puntosUltimaTirada);
        System.out.printf("\nEl valor %d ha salido %d veces en todo el juego y se han realizado un total de %d lanzamientos.", puntosUltimaTirada, Dado.getNumeroVecesCaraGlobal(puntosUltimaTirada), Dado.getNumeroLanzamientosGlobal());
        System.out.printf("\nTodos los lanzamientos del dado %d: %s.", dadoGanador, dadoGanadorObj.getSerieHistoricaLanzamientos());

        System.out.println("\n\nFin del programa.");
    }
}
