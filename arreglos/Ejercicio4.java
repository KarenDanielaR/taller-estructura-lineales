import java.util.Random;

public class Ejercicio4 {

    private static final int TAMANO = 25;
    private static final int MIN = -50;
    private static final int MAX = 50;

    public static void main(String[] args) {

        int[] numeros = generarNumerosAleatorios(TAMANO, MIN, MAX);

        int numeroMenor = encontrarMenor(numeros);
        int numeroMayor = encontrarMayor(numeros);

        imprimirArreglo(numeros);
        imprimirResultados(numeroMenor, numeroMayor);
    }

    public static int[] generarNumerosAleatorios(int cantidad, int minimo, int maximo) {
        Random random = new Random();
        int[] arreglo = new int[cantidad];

        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = random.nextInt((maximo - minimo) + 1) + minimo;
        }

        return arreglo;
    }

    public static int encontrarMenor(int[] arreglo) {
        int menor = arreglo[0];

        for (int numero : arreglo) {
            if (numero < menor) {
                menor = numero;
            }
        }

        return menor;
    }

    public static int encontrarMayor(int[] arreglo) {
        int mayor = arreglo[0];

        for (int numero : arreglo) {
            if (numero > mayor) {
                mayor = numero;
            }
        }

        return mayor;
    }

    public static void imprimirArreglo(int[] arreglo) {
        System.out.println("Los números generados son: ");

        for (int numero : arreglo) {
            System.out.print("[" + numero + "]");
        }

        System.out.println();
    }

    public static void imprimirResultados(int menor, int mayor) {
        System.out.println("El número menor es: " + menor);
        System.out.println("El número mayor es: " + mayor);
    }
}
