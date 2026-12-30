package tarea03;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

/**
 * Ejercicio 3: Día de cumpleaños
 *
 * @author Ana Zafra Vallejo
 */
public class DiaSemanaNacimiento {

    public static void main(String[] args) {
        //----------------------------------------------
        //          Declaración de variables 
        //----------------------------------------------
        // Constantes
        final DateTimeFormatter formatoFecha
                = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // Variables de entrada
        int dia = 0, mes = 0, anio = 0;

        // Variables de salida
        int vecesDiaSemana = 0;

        // Variables auxiliares
        int anioActual = LocalDate.now().getYear();
        boolean valido = false;

        // Objeto Scanner para lectura desde teclado
        Scanner sc = new Scanner(System.in);

        //----------------------------------------------
        //                Entrada de datos 
        //----------------------------------------------
        System.out.println("DÍA DE CUMPLEAÑOS");
        System.out.println("-----------------");

        // 1. Entrada de datos: lectura de año de nacimiento
        // 1.1.- Leer y comprobar el año de nacimiento (entre 1900 y año actual)
        do {
            try {
                System.out.printf("\nIntroduce año de nacimiento (1900-%d): ", anioActual);
                anio = sc.nextInt();
                sc.nextLine(); //Limpieza buffer

                if (anio < 1900 || anio > anioActual) {
                    System.out.printf("Error: Introduce un valor entre 1900 y %d.\n", anioActual);
                } else {
                    valido = true;
                }
            } catch (InputMismatchException ex) {
                System.out.printf("Error: Introduce un valor entre 1900 y %d.\n", anioActual);
                sc.nextLine(); //Limpieza buffer
            }

        } while (!valido);

        // 1.2.- Leer y comprobar el mes de nacimiento 
        valido = false;

        do {
            try {
                System.out.print("\nIntroduce tu mes de nacimiento con números: ");
                mes = sc.nextInt();
                sc.nextLine(); //Limpieza buffer

                if (mes < 1 || mes > 12) {
                    System.out.println("Error: Introduce un valor entre 1 y 12.\n");
                } else {
                    valido = true;
                }
            } catch (InputMismatchException ex) {
                System.out.println("Error: Introduce un valor entre 1 y 12.\n");
                sc.nextLine(); //Limpieza buffer
            }

        } while (!valido);

        // 1.3.- Averiguamos cuántos días tiene el mes de nacimiento
        int maxDias = LocalDate.of(anio, mes, 1).lengthOfMonth();

        // 1.4.- Leer y comprobar el día de nacimiento 
        valido = false;

        do {
            try {
                System.out.printf("\nIntroduce tu día de nacimiento (1 - %d): ", maxDias);
                dia = sc.nextInt();
                sc.nextLine(); //Limpieza buffer

                if (dia < 1 || dia > maxDias) {
                    System.out.printf("Error: Introduce un valor entre 1 - %d.\n", maxDias);
                } else {
                    valido = true;
                }
            } catch (InputMismatchException ex) {
                System.out.printf("Error: Introduce un valor entre 1 - %d.\n", maxDias);
                sc.nextLine(); //Limpieza buffer
            }

        } while (!valido);

        //----------------------------------------------
        //    Procesamiento + Salida de resultados  
        //----------------------------------------------
        //2.- Cálculo del día de la semana en que cayó el nacimiento   
        String nombreDia = LocalDate.of(anio, mes, dia).getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.forLanguageTag("es-ES"));
        System.out.printf("\nEl día que naciste fue %s.", nombreDia);

        // 3.- Recorremos desde el año posterior al año de nacimiento hasta el año actual (bucle)
        System.out.printf("\n\n¿Cuántas veces tu cumpleaños ha caído en %s?", nombreDia);
        System.out.println("\n----------------------------------------------------");

        LocalDate fechaNacimiento = LocalDate.of(anio, mes, dia);

        for (int i = anio + 1; i <= anioActual; i++) {
            if (mes == 2 && dia == 29 && !LocalDate.of(i, 1, 1).isLeapYear()) {
                continue;
            }

            LocalDate fechaAnio = LocalDate.of(i, mes, dia);

            if (fechaAnio.getDayOfWeek().equals(fechaNacimiento.getDayOfWeek())) {
                vecesDiaSemana++;
                System.out.printf("%d. %s\n", vecesDiaSemana, fechaAnio.format(formatoFecha));

            }
        }
        // 4.- Mostramos por pantalla el número de coincidencias

        System.out.printf("\nNúmero total de coincidencias: %d.", vecesDiaSemana);

        sc.close();
        System.out.println("\n\nFin del programa.");
    }
}
