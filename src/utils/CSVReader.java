package utils;

import models.Line;
import models.LineStop;
import models.Stop;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Utilidad para leer los archivos CSV del sistema SITM-MIO
 */
public class CSVReader {

    /**
     * Lee el archivo lines-241.csv y retorna una lista de líneas
     */
    public static List<Line> readLines(String filePath) throws IOException {
        List<Line> lines = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String headerLine = br.readLine(); // Saltar encabezado
            String line;
            
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length >= 3) {
                    String lineId = values[0].trim();
                    String shortName = values[1].trim();
                    String description = values[2].trim();
                    lines.add(new Line(lineId, shortName, description));
                }
            }
        }
        
        return lines;
    }

    /**
     * Lee el archivo stops-241.csv y retorna una lista de paradas
     */
    public static List<Stop> readStops(String filePath) throws IOException {
        List<Stop> stops = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String headerLine = br.readLine(); // Saltar encabezado
            String line;
            
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length >= 4) {
                    String stopId = values[0].trim();
                    String shortName = values[1].trim();
                    double longitude = Double.parseDouble(values[2].trim());
                    double latitude = Double.parseDouble(values[3].trim());
                    stops.add(new Stop(stopId, shortName, longitude, latitude));
                }
            }
        }
        
        return stops;
    }

    /**
     * Lee el archivo linestops-241.csv y retorna una lista de relaciones línea-parada
     */
    public static List<LineStop> readLineStops(String filePath) throws IOException {
        List<LineStop> lineStops = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String headerLine = br.readLine(); // Saltar encabezado
            String line;
            
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length >= 4) {
                    String lineId = values[0].trim();
                    String stopId = values[1].trim();
                    int stopSequence = Integer.parseInt(values[2].trim());
                    int orientation = Integer.parseInt(values[3].trim());
                    lineStops.add(new LineStop(lineId, stopId, stopSequence, orientation));
                }
            }
        }
        
        return lineStops;
    }
}
