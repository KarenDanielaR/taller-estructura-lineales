import java.util.Random;
import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de números: ");
        int cantidad = teclado.nextInt();
        teclado.close();

        int[] numeros = generarNumeros(cantidad);
        long[] factoriales = almacenarFactorial(numeros);

        imprimirArreglo(numeros);
        imprimirArregloFactorial(factoriales);
    }

    public static int[] generarNumeros(int cantidad) {

        Random random = new Random();
        int[] arreglo = new int[cantidad];

        for (int i = 0; i < cantidad; i++) {
            arreglo[i] = random.nextInt(10) + 1;
        }

        return arreglo;
    }

    public static long[] almacenarFactorial(int[] numeros) {

        long[] factoriales = new long[numeros.length];

        for (int i = 0; i < numeros.length; i++) {
            factoriales[i] = calcularFactorial(numeros[i]);
        }

        return factoriales;
    }

    public static long calcularFactorial(int num) {

        long factorial = 1;

        for (int i = 1; i <= num; i++) {
            factorial *= i;
        }

        return factorial;
    }

    public static void imprimirArreglo(int[] arreglo) {

        System.out.println("\n" + "Los numeros generados son: " + ":");

        for (int num : arreglo) {
            System.out.print(num + " ");
        }

        System.out.println();
    }

    public static void imprimirArregloFactorial(long[] arreglo) {

        System.out.println("\n" + "Los factoriales de esos numero son: " + ":");

        for (long num : arreglo) {
            System.out.print(num + " ");
        }

        System.out.println();
    }
}
