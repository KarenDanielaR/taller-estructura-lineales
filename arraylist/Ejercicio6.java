import java.util.ArrayList;
import java.util.Random;

public class Ejercicio6 {

    public static void main(String[] args) {

        ArrayList<Integer> numeros = generarNumeros();
        imprimirResultados(numeros);

    }

    public static ArrayList<Integer> generarNumeros() {

        Random random = new Random();
        ArrayList<Integer> lista = new ArrayList<>();

        int numero;

        do {
            numero = random.nextInt(21) - 10;
            lista.add(numero);
        } while (numero != 10);

        return lista;
    }

    public static void imprimirResultados(ArrayList<Integer> lista) {

        int suma = 0;

        for (int numero : lista) {
            suma += numero;
        }

        double media = (double) suma / lista.size();

        System.out.println("Los numeros generados son: " + lista);
        System.out.println("La suma es: " + suma);
        System.out.println("La media es: " + media);
    }
}
