
public class Ejercicio2 {

    public static void main(String[] args) {
        int[] pares = generarPares(100);

        System.out.println("Arreglo en una sola linea:");
        imprimirUnaLinea(pares);

        System.out.println("\n\nArreglo en 10 lineas:");
        imprimirDiezLineas(pares);
    }

    public static int[] generarPares(int n) {
        int[] arreglo = new int[n];
        int numero = 2;

        for (int i = 0; i < n; i++) {
            arreglo[i] = numero;
            numero += 2;
        }

        return arreglo;
    }

    public static void imprimirUnaLinea(int[] arreglo) {
        for (int num : arreglo) {
            System.out.print(num + " - ");
        }
    }

    public static void imprimirDiezLineas(int[] arreglo) {
        int contador = 0;
        int linea = 1;

        System.out.println("Linea " + linea + ":");

        for (int num : arreglo) {
            System.out.print(num + " - ");
            contador++;

            if (contador % 10 == 0 && contador < arreglo.length) {
                linea++;
                System.out.println();
                System.out.println("Linea " + linea + ":");
            }
        }
    }
}
