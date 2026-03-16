
import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio7 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        ArrayList<Integer> pares = generarPares();

        System.out.println("Lista inicial:");
        System.out.println(pares);

        System.out.print("Ingrese un numero: ");
        int numero = teclado.nextInt();

        insertarOrdenado(pares, numero);

        System.out.println("Lista con numero insertado:");
        System.out.println(pares);

        System.out.print("Numero a borrar: ");
        int borrar = teclado.nextInt();
        teclado.close();
        
        pares.remove(Integer.valueOf(borrar));

        System.out.println("Lista despues de borrar:");
        System.out.println(pares);
    }

    public static ArrayList<Integer> generarPares() {

        ArrayList<Integer> lista = new ArrayList<>();

        for (int i = 0; i < 20; i++) {
            lista.add(i * 2);
        }

        return lista;
    }

    public static void insertarOrdenado(ArrayList<Integer> lista, int numero) {

        int i = 0;

        while (i < lista.size() && lista.get(i) < numero) {
            i++;
        }

        lista.add(i, numero);
    }
}
