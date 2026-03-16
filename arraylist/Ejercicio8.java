import java.util.ArrayList;
import java.util.Random;

public class Ejercicio8 {

    public static void main(String[] args) {

        ArrayList<Integer> lista = generarLista();

        int[] frecuencia = new int[21];

        for (int numero : lista) {
            frecuencia[numero]++;
        }

        int mayor = 0;
        int numeroMayor = 0;
        System.out.println("Lista generada: " + lista);

        System.out.println("\n" + "Numero | Frecuencia");

        for (int i = 1; i <= 20; i++) {
            System.out.println("   " + i + "   |    " + frecuencia[i]);

            if (frecuencia[i] > mayor) {
                mayor = frecuencia[i];
                numeroMayor = i;
            }
        }

        System.out.println("\n" + "El numero que mas se repite es: " + numeroMayor);
    }

    public static ArrayList<Integer> generarLista() {

        Random random = new Random();
        ArrayList<Integer> lista = new ArrayList<>();

        for (int i = 0; i < 100; i++) {
            lista.add(random.nextInt(20) + 1);
        }

        return lista;
    }
}
