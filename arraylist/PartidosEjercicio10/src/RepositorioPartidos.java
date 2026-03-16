
import java.util.ArrayList;
import java.util.List;


public class RepositorioPartidos {
    
    public List<Partido> cargarPartidos() {
        List<Partido> partidos = new ArrayList<>();
        String[][] datos = {
            {"Celta Vigo","Almeria","2","2"},
            {"Villarreal","Mallorca","4","3"},
            {"Osasuna","Mallorca","3","2"},
            // ... resto de datos
        };

        for (String[] fila : datos) {
            partidos.add(new Partido(
                fila[0], fila[1],
                Integer.parseInt(fila[2]),
                Integer.parseInt(fila[3])
            ));
        }
        return partidos;
    }
    
    
}
