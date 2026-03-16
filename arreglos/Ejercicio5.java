import java.util.Random;

public class Ejercicio5 {

    private static final int TAMANO = 20;

    public static void main(String[] args) {

        int[] numeros = generarArreglo(TAMANO);
        int[] numerosInvertidos = invertirNumeros(numeros);

        imprimirArreglo("Los numeros generados son:", numeros);
        imprimirArreglo("Los números invertidos son:", numerosInvertidos);
    }

    // Genera números aleatorios
    public static int[] generarArreglo(int tamano) {
        Random random = new Random();
        int[] arreglo = new int[tamano];

        for (int i = 0; i < tamano; i++) {
            arreglo[i] = random.nextInt(1000) + 1;
        }

        return arreglo;
    }

    public static int[] invertirNumeros(int[] arreglo) {
        int[] invertidos = new int[arreglo.length];

        for (int i = 0; i < arreglo.length; i++) {
            invertidos[i] = invertirNumero(arreglo[i]);
        }

        return invertidos;
    }

    public static int invertirNumero(int numero) {
        int invertido = 0;

        while (numero != 0) {
            int digito = numero % 10;
            invertido = invertido * 10 + digito;
            numero /= 10;
        }

        return invertido;
    }

    public static void imprimirArreglo(String mensaje, int[] arreglo) {
        System.out.println(mensaje);

        for (int numero : arreglo) {
            System.out.print(numero + " - ");
        }

        System.out.println("\n");
    }
}