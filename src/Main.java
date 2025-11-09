import models.Line;
import models.LineStop;
import models.Stop;
import utils.CSVReader;

import java.io.IOException;
import java.util.List;

/**
 * Principal 
 */
public class Main {
    public static void main(String[] args) {
        try {
            // Rutas 
            String linesFile = "Data/lines-241.csv";
            String stopsFile = "Data/stops-241.csv";
            String lineStopsFile = "Data/linestops-241.csv";

            // Leer
            
            List<Line> lines = CSVReader.readLines(linesFile);
            List<Stop> stops = CSVReader.readStops(stopsFile);
            List<LineStop> lineStops = CSVReader.readLineStops(lineStopsFile);

            // Mostrar 
            
            System.out.println("   - Líneas: " + lines.size());
            System.out.println("   - Paradas: " + stops.size());
            System.out.println("   - Relaciones línea-parada: " + lineStops.size());

            // TODO: Construir grafos de ida y regreso para cada ruta
            // TODO: Imprimir las conexiones entre paradas

        } catch (IOException e) {
            System.err.println(" Error al leer los archivos CSV: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
