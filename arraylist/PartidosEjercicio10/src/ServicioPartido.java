
import java.util.Iterator;
import java.util.List;


public class ServicioPartido {
    
    public long contarVictoriasVisitante(List<Partido> partidos) {
        return partidos.stream().filter(Partido::esVictoriaVisitante).count();
    }

    public long contarVictoriasBarcelona(List<Partido> partidos) {
        return partidos.stream()
                .filter(p -> (p.getEquipoLocal().equals("Barcelona") && p.esVictoriaLocal())
                          || (p.getEquipoVisitante().equals("Barcelona") && p.esVictoriaVisitante()))
                .count();
    }

    public long contarVictoriasLocal(List<Partido> partidos) {
        return partidos.stream().filter(Partido::esVictoriaLocal).count();
    }

    public void dejarSoloEmpates(List<Partido> partidos) {
        Iterator<Partido> iterator = partidos.iterator();
        while (iterator.hasNext()) {
            if (!iterator.next().esEmpate()) {
                iterator.remove();
            }
        }
    
    }
}