package models;

/**
 *  relación entre una línea y una parada
 */
public class LineStop {
    private String lineId;
    private String stopId;
    private int stopSequence;
    private int orientation; 

    public LineStop(String lineId, String stopId, int stopSequence, int orientation) {
        this.lineId = lineId;
        this.stopId = stopId;
        this.stopSequence = stopSequence;
        this.orientation = orientation;
    }

    public String getLineId() {
        return lineId;
    }

    public void setLineId(String lineId) {
        this.lineId = lineId;
    }

    public String getStopId() {
        return stopId;
    }

    public void setStopId(String stopId) {
        this.stopId = stopId;
    }

    public int getStopSequence() {
        return stopSequence;
    }

    public void setStopSequence(int stopSequence) {
        this.stopSequence = stopSequence;
    }

    public int getOrientation() {
        return orientation;
    }

    public void setOrientation(int orientation) {
        this.orientation = orientation;
    }

    @Override
    public String toString() {
        return "LineStop{" +
                "lineId='" + lineId + '\'' +
                ", stopId='" + stopId + '\'' +
                ", stopSequence=" + stopSequence +
                ", orientation=" + orientation +
                '}';
    }
}
