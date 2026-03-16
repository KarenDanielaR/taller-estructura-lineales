import java.util.Scanner;

public class Matrices {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero(teclado, "Seleccione una opción:");

            switch (opcion) {
                case 11 -> ejercicio11(teclado);
                case 12 -> ejercicio12(teclado);
                case 13 -> ejercicio13(teclado);
                case 14 -> ejercicio14(teclado);
                case 15 -> ejercicio15(teclado);
                case 0 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción inválida, intente de nuevo.");
            }

            System.out.println();

        } while (opcion != 0);

        teclado.close();
    }

    private static void mostrarMenu() {
        System.out.println("=== MENÚ DE MATRICES ===");
        System.out.println("11. Buscar un número en matriz");
        System.out.println("12. Suma diagonal opuesta");
        System.out.println("13. Verificar simetría e imprimir esquinas");
        System.out.println("14. Transpuesta de la matriz");
        System.out.println("15. Intercambiar primera y segunda fila");
        System.out.println("0. Salir");
    }

    private static void ejercicio11(Scanner sc) {
        System.out.println("\n--- Ejercicio 11: Buscar número en matriz ---");
        int filas = leerEntero(sc, "Ingrese número de filas:");
        int columnas = leerEntero(sc, "Ingrese número de columnas:");

        int[][] matriz = MatricesOperaciones.generarMatrizAleatoria(filas, columnas, 0, 100);
        System.out.println("\nMatriz generada:");
        MatricesOperaciones.imprimirMatriz(matriz);

        int numero = leerEntero(sc, "Ingrese el número a buscar:");
        MatricesOperaciones.buscarNumero(matriz, numero);
    }

    private static void ejercicio12(Scanner sc) {
        System.out.println("\n--- Ejercicio 12: Suma diagonal opuesta ---");
        int n = leerEntero(sc, "Ingrese tamaño de la matriz cuadrada (n x n):");
        int[][] matriz = MatricesOperaciones.generarMatrizAleatoria(n, n, -50, 50);
        System.out.println("\nMatriz generada:");
        MatricesOperaciones.imprimirMatriz(matriz);

        int suma = MatricesOperaciones.sumarDiagonalOpuesta(matriz);
        System.out.println("Sumatoria de la diagonal opuesta: " + suma);
    }

    private static void ejercicio13(Scanner sc) {
        System.out.println("\n--- Ejercicio 13: Simetría y esquinas ---");
        int n = leerEntero(sc, "Ingrese tamaño de la matriz cuadrada (n x n):");
        int[][] matriz = MatricesOperaciones.generarMatrizAleatoria(n, n, 0, 50);
        System.out.println("\nMatriz generada:");
        MatricesOperaciones.imprimirMatriz(matriz);

        boolean simetrica = MatricesOperaciones.esSimetrica(matriz);
        System.out.println("¿La matriz es simétrica? " + simetrica);
        MatricesOperaciones.imprimirEsquinas(matriz);
    }

    private static void ejercicio14(Scanner sc) {
        System.out.println("\n--- Ejercicio 14: Transpuesta ---");
        int filas = leerEntero(sc, "Ingrese número de filas:");
        int columnas = leerEntero(sc, "Ingrese número de columnas:");

        int[][] matriz = MatricesOperaciones.generarMatrizAleatoria(filas, columnas, 0, 50);
        System.out.println("\nMatriz original:");
        MatricesOperaciones.imprimirMatriz(matriz);

        int[][] transpuesta = MatricesOperaciones.transpuesta(matriz);
        System.out.println("\nMatriz transpuesta:");
        MatricesOperaciones.imprimirMatriz(transpuesta);
    }

    private static void ejercicio15(Scanner sc) {
        System.out.println("\n--- Ejercicio 15: Intercambiar primera y segunda fila ---");
        int filas = leerEntero(sc, "Ingrese número de filas:");
        int columnas = leerEntero(sc, "Ingrese número de columnas:");

        int[][] matriz = MatricesOperaciones.generarMatrizAleatoria(filas, columnas, 0, 50);
        System.out.println("\nMatriz original:");
        MatricesOperaciones.imprimirMatriz(matriz);

        if (filas >= 2) {
            MatricesOperaciones.intercambiarFilas(matriz, 0, 1);
            System.out.println("\nMatriz después de intercambiar filas 1 y 2:");
            MatricesOperaciones.imprimirMatriz(matriz);
        } else {
            System.out.println("No se puede intercambiar filas: la matriz tiene menos de 2 filas.");
        }
    }

    private static int leerEntero(Scanner sc, String mensaje) {
        System.out.println(mensaje);
        while (!sc.hasNextInt()) {
            System.out.println("Por favor, ingrese un número válido.");
            sc.next();
        }
        return sc.nextInt();
    }
}
