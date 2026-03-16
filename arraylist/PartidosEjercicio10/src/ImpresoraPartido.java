
import java.util.List;

public class ImpresoraPartido {

    public void imprimirPartidos(String etiqueta, List<Partido> partidos) {
        System.out.println("--//- " + etiqueta + " --//-");
        partidos.forEach(System.out::println);
        System.out.println("Total de partidos: " + partidos.size());
        System.out.println();
    }

    public void imprimirVictoriasVisitante(List<Partido> partidos) {
        System.out.println("--- Partidos ganados por visitantes ---");
        partidos.stream()
                .filter(Partido::esVictoriaVisitante)
                .forEach(System.out::println);
        System.out.println();
    }

}