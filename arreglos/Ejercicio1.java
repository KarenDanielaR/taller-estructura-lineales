
public class Ejercicio1 {

    public static void main(String[] args) {

        int[] primos = {2,3,5,7,11,13,17,19,23,29};

        imprimir(primos);
    }


    public static void imprimir(int[] arreglo){

        System.out.println("Arreglo de los primeros 10 numeros primos:");

        for(int i = 0; i < arreglo.length; i++){

            System.out.println("Posicion: " + i + "  Numero: " + arreglo[i]);


        }

    }
}
