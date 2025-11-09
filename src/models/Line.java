package models;

/**
 *  línea/ruta
 */
public class Line {
    private String lineId;
    private String shortName;
    private String description;

    public Line(String lineId, String shortName, String description) {
        this.lineId = lineId;
        this.shortName = shortName;
        this.description = description;
    }

    public String getLineId() {
        return lineId;
    }

    public void setLineId(String lineId) {
        this.lineId = lineId;
    }

    public String getShortName() {
        return shortName;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Line{" +
                "lineId='" + lineId + '\'' +
                ", shortName='" + shortName + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
