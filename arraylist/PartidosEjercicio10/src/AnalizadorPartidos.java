
import java.util.List;


public class AnalizadorPartidos {
     public void ejecutar() {
        RepositorioPartidos repositorio = new RepositorioPartidos();
        ServicioPartido servicio = new ServicioPartido();
        ImpresoraPartido impresora = new ImpresoraPartido();

        List<Partido> partidos = repositorio.cargarPartidos();

        impresora.imprimirPartidos("Todos los partidos", partidos);
        impresora.imprimirVictoriasVisitante(partidos);

        System.out.println("Victorias de Barcelona: " + servicio.contarVictoriasBarcelona(partidos));
        System.out.println("Victorias de equipos locales: " + servicio.contarVictoriasLocal(partidos));

        servicio.dejarSoloEmpates(partidos);
        impresora.imprimirPartidos("Partidos restantes (solo empates)", partidos);
    }
    
    
}
