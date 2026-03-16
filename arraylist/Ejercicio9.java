import java.util.ArrayList;
import java.util.Comparator;
import java.util.Random;

public class Ejercicio9 {

    public static void main(String[] args) {

        ArrayList<Integer> lista = generarLista();

        System.out.println("Lista original:");
        System.out.println(lista);

        lista.sort(Comparator.naturalOrder());
        System.out.println("\nOrden ascendente:");
        System.out.println(lista);

        lista.sort(Comparator.reverseOrder());
        System.out.println("\nOrden descendente:");
        System.out.println(lista);

        ArrayList<Integer> pares = new ArrayList<>();
        ArrayList<Integer> impares = new ArrayList<>();

        for (int n : lista) {

            if (n % 2 == 0) {
                pares.add(n);
            } else {
                impares.add(n);
            }
        }

        System.out.println("\n" + "Pares: " + pares);
        System.out.println("\n" + "Impares: " + impares);
    }

    public static ArrayList<Integer> generarLista() {

        Random random = new Random();
        ArrayList<Integer> lista = new ArrayList<>();

        for (int i = 0; i < 20; i++) {
            lista.add(random.nextInt(100) + 1);
        }

        return lista;
    }
}
