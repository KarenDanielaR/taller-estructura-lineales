import java.util.Random;

public class MatricesOperaciones {

    // Generar matriz aleatoria entre min y max
    public static int[][] generarMatrizAleatoria(int filas, int columnas, int min, int max) {
        Random rnd = new Random();
        int[][] matriz = new int[filas][columnas];
        for (int i = 0; i < filas; i++)
            for (int j = 0; j < columnas; j++)
                matriz[i][j] = rnd.nextInt(max - min + 1) + min;
        return matriz;
    }

    // Imprimir matriz
    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int elem : fila) System.out.print(elem + "\t");
            System.out.println();
        }
    }

    // Buscar primera ocurrencia de un número
    public static void buscarNumero(int[][] matriz, int numero) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                if (matriz[i][j] == numero) {
                    System.out.println("Número encontrado en fila " + i + ", columna " + j);
                    return;
                }
            }
        }
        System.out.println("Número no encontrado en la matriz.");
    }

    // Suma de la diagonal opuesta
    public static int sumarDiagonalOpuesta(int[][] matriz) {
        int suma = 0;
        int n = matriz.length;
        for (int i = 0; i < n; i++) {
            suma += matriz[i][n - 1 - i];
        }
        return suma;
    }

    // Verificar simetría de una matriz cuadrada
    public static boolean esSimetrica(int[][] matriz) {
        int n = matriz.length;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                if (matriz[i][j] != matriz[j][i]) return false;
        return true;
    }

    // Imprimir las esquinas de la matriz
    public static void imprimirEsquinas(int[][] matriz) {
        int filas = matriz.length;
        int columnas = matriz[0].length;
        System.out.println("Esquinas de la matriz:");
        System.out.println("[" + matriz[0][0] + "] [" + matriz[0][columnas - 1] + "]");
        System.out.println("[" + matriz[filas - 1][0] + "] [" + matriz[filas - 1][columnas - 1] + "]");
    }

    // Transpuesta de la matriz
    public static int[][] transpuesta(int[][] matriz) {
        int filas = matriz.length;
        int columnas = matriz[0].length;
        int[][] trans = new int[columnas][filas];
        for (int i = 0; i < filas; i++)
            for (int j = 0; j < columnas; j++)
                trans[j][i] = matriz[i][j];
        return trans;
    }

    // Intercambiar dos filas
    public static void intercambiarFilas(int[][] matriz, int fila1, int fila2) {
        int[] temp = matriz[fila1];
        matriz[fila1] = matriz[fila2];
        matriz[fila2] = temp;
    }
}
