package tarea03;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import libtarea3.Teatro;

/**
 * Ejercicio 1: Trabajo con teatros
 *
 * @author Ana Zafra Vallejo
 */
public class GestionDeTeatros {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        //----------------------------------------------
        //          Declaración de variables 
        //----------------------------------------------
        // 1.2. Declaración de constante para dar formato de fecha hora 
        final DateTimeFormatter formatoFechaHora
                = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        // 1.1. Declaración de tres variables referencia a objetos instancia de la clase Teatro
        Teatro t1 = null;
        Teatro t2 = null;
        Teatro t3;

        // Clase Scanner para petición de datos de entrada (no es necesario)
        //----------------------------------------------
        //              Presentación
        //----------------------------------------------
        System.out.println("TRABAJO CON TEATROS");
        System.out.println("--------------------");
        System.out.println();

        //----------------------------------------------
        //               Análisis inicial
        //----------------------------------------------        
        // 2. Consulta de valores iniciales
        System.out.println("1.-CONSULTA INICIAL DE VALORES GLOBALES");
        System.out.println("---------------------------------------");
        System.out.println();

        // 2.1. Número de teatros creados hasta el momento
        int teatroTotales = Teatro.getTeatrosTotales();
        System.out.printf("Número de teatros creados hasta el momento: %d.", teatroTotales);

        // 2.2. Número de obras que se están represenando en este momento en todos los teatros
        int numeroObrasRepresentando = Teatro.getObrasActivas();
        System.out.printf("\nNúmero de obras que se están representando en este momento: %d.", numeroObrasRepresentando);

        //2.3. Número de entradas vendidas en todos los teatros y para todas las obras que se han representado hasta el momento
        int entradasVendidasObras = Teatro.getEntradasVendidasTotales();
        System.out.printf("\nNúmero de entradas vendidas hasta el momento: %d.", entradasVendidasObras);

        //----------------------------------------------
        //                Entrada de datos 
        //----------------------------------------------
        // En realidad no hay entrada de datos como tal dado que la información 
        // de entrada es fija y siempre la misma
        System.out.println("\n\n2.-CREACIÓN Y USO DE TEATROS");
        System.out.println("------------------------------\n");

        // 3.- Instanciación de tres objetos Teatro
        System.out.println("Creación de teatros (constructores)");
        System.out.println("-------------------------------------");

        // 3.1.- Intento de crear un teatro con un aforo inferior (hay que gestionar la posible excepción)
        System.out.println("Intentando crear un teatro con un aforo inferior...");

        try {
            t1 = new Teatro("Clase", Teatro.AFORO_MIN - 1);

        } catch (Exception ex) {
            System.out.printf("Error: %s", ex.getMessage());
        }

        // 3.2.- Intento de crear un teatro con un aforo superior (hay que gestionar la posible excepción)
        System.out.println("\n\nIntentando crear un teatro con un aforo superior...");

        try {
            t1 = new Teatro("Clase", Teatro.AFORO_MAX + 1);

        } catch (Exception ex) {
            System.out.printf("Error: %s", ex.getMessage());
        }

        // 3.3.- Intento de crear un teatro con un nombre de teatro vacío y aforo por defecto
        System.out.println("\n\nIntentando crear un teatro con un nombre vacío y aforo por defecto...");

        try {
            t1 = new Teatro("", Teatro.DEFAULT_AFORO);

        } catch (Exception ex) {
            System.out.printf("Error: %s", ex.getMessage());
        }

        // 3.4.- Creación de un primer teatro usando el constructor de dos parámetros
        System.out.println("\n\nCreando teatro con aforo válido con un constructor con dos parámetros...");

        try {
            t1 = new Teatro("Teatro Cervantes", 900);
            System.out.printf("Teatro 1 creado, estado: %s", t1);

        } catch (Exception ex) {
            System.out.printf("%s", ex.getMessage());
        }

        // 3.5.- Creación de un segundo teatro con un aforo por defecto usando el constructor de un parámetro        
        System.out.println("\n\nCreando teatro con aforo por defecto usando un constructor con un parámetro...");

        try {
            t2 = new Teatro("Teatro Apolo");
            System.out.printf("Teatro 2 creado, estado: %s", t2);

        } catch (Exception ex) {
            System.out.printf("%s", ex.getMessage());
        }

        // 3.6.- Creación de un tercer teatro usando el constructor sin parámetros 
        System.out.println("\n\nCreando teatro con valores por defecto usando un constructor sin parámetros...");

        try {
            t3 = new Teatro();
            System.out.printf("Teatro 3 creado, estado: %s", t3);
        } catch (Exception ex) {
            System.out.printf("%s", ex.getMessage());
        }

        //----------------------------------------------
        //       Procesamiento + Salida de Resultados
        //----------------------------------------------
        // Dado que se va a ir mostrando información de salida a la vez que 
        // se van realizando operaciones, podemos considerar en este caso
        // que el procesamiento y la salida de resultado van unidos y "mezclados"
        // 4.- Operaciones con teatros
        System.out.println("\n\nManipulación de teatros (métodos)");
        System.out.println("-----------------------------------");

        // 4.1.- Intento de terminar de representar una obra a un teatro que no tiene obra asignada (debemos capturar el error)
        System.out.println("Terminando de representar obra en el primer teatro...");

        try {
            t1.terminarObra();
        } catch (Exception ex) {
            System.out.printf("Error: %s", ex.getMessage());
        }

        //4.2.- Asignamos una obra al teatro1 y lo llenamos (debemos comprobar antes si podemos asignarla)
        System.out.println("\n\nAsignando una obra de teatro...");

        try {
            t1.asignarObra("La vida es sueño");
            System.out.printf("Se ha asignado la obra '%s' al teatro '%s'.", t1.getObra(), t1.getNombreTeatro());

            t1.llenarTeatro();
            System.out.printf("\nTeatro lleno. Se han vendido %d entradas.", t1.getEntradasVendidas());

        } catch (Exception ex) {
            System.out.printf("%s", ex.getMessage());
        }

        //4.3.- Devolvemos 50 entradas del teatro1 (puesto que acabamos de llenar el teatro, no es necesario comprobar si podemos devolver entradas)
        System.out.println("\n\nDevolviendo 50 entradas del primer teatro...");

        try {
            int entradasDevueltas = 50;
            t1.devolverEntradas(entradasDevueltas);
            System.out.printf("Se han devuelto %d entradas del teatro '%s'.", entradasDevueltas, t1.getNombreTeatro());
            System.out.printf("\nTotal de entradas vendidas del teatro '%s': %d.", t1.getNombreTeatro(), t1.getEntradasVendidas());

        } catch (Exception ex) {
            System.out.printf("%s", ex.getMessage());
        }

        //4.4.- Intentamos traspasar la representación de la obra del teatro1 al teatro2 (hay que gestionar la posible excepción)
        System.out.println("\n\nIntentando traspasar una obra de un teatro a otro...");

        try {
            t1.traspasarObra(t2);
        } catch (Exception ex) {
            System.out.printf("Error: %s", ex.getMessage());
        }

        //4.5.- Devolvemos otras 50 entradas del teatro1 (no es necesario comprobar si podemos devolver entradas)
        System.out.println("\n\nDevolviendo otras 50 entradas del primer teatro...");

        try {
            int entradasDevueltas = 50;
            t1.devolverEntradas(entradasDevueltas);
            System.out.printf("Se han devuelto otras %d entradas del teatro '%s'.", entradasDevueltas, t1.getNombreTeatro());
            System.out.printf("\nTotal de entradas vendidas del teatro '%s': %d.", t1.getNombreTeatro(), t1.getEntradasVendidas());

        } catch (Exception ex) {
            System.out.printf("%s", ex.getMessage());
        }

        //4.6.- Volvemos a intentar traspasar la obra del teatro1 al teatro2 (ahora no debe dar excepción)
        System.out.println("\n\nIntentando traspasar de nuevo una obra del primer teatro al segundo teatro...");

        try {
            t1.traspasarObra(t2);
            System.out.println("Traspaso realizado con éxito.");

        } catch (Exception ex) {
            System.out.printf("Error: %s", ex.getMessage());
        }

        //4.7.- Devolver una entrada del teatro2
        System.out.println("\nDevolviendo una entrada del segundo teatro...");

        try {
            t2.devolverEntrada();
            System.out.printf("Se ha devuelto una entrada del teatro '%s'.", t2.getNombreTeatro());

        } catch (Exception ex) {
            System.out.printf("%s", ex.getMessage());
        }

        //5.- Obtención de información del segundo teatro creado
        System.out.println("\n\nPrueba de los getters del segundo teatro creado:");
        System.out.println("----------------------------------------------------");

        LocalDateTime fechaRealizacion = LocalDateTime.now();
        System.out.printf("Fecha de realización de la prueba: %s", formatoFechaHora.format(fechaRealizacion));

        System.out.println("\n\nTeatro 2");
        System.out.printf("     Código del teatro: %s   Nombre del teatro: \"%s\"", t2.getCodigoTeatro(), t2.getNombreTeatro());
        System.out.printf("\n     Aforo: %d", t2.getAforo());
        System.out.println("\n     Estado: ");
        System.out.printf("       Se está representando la obra de teatro: \"%s\"", t2.getObra());
        System.out.printf("\n       Entradas vendidas: %d", t2.getEntradasVendidas());

        //----------------------------------------------
        //               Análisis Final
        //----------------------------------------------        
        // 6. Consulta de valores finales
        System.out.println("\n\n3.-CONSULTA FINAL DE VALORES GLOBALES");
        System.out.println("-------------------------------------");
        System.out.println();

        // 6.1. Número de teatros creados hasta el momento
        System.out.printf("Número de teatros creados hasta el momento: %d.", Teatro.getTeatrosTotales());

        // 6.2. Número de obras que se están represenando en este momento en todos los teatros
        System.out.printf("\nNúmero de obras que se están representando en este momento: %d.", Teatro.getObrasActivas());

        //6.3. Número de entradas vendidas en todos los teatros y para todas las obras que se han representado hasta el momento
        System.out.printf("\nNúmero de entradas vendidas hasta el momento: %d.", Teatro.getEntradasVendidasTotales());
        
        System.out.println("\n\nFin del programa.");
    }

}
