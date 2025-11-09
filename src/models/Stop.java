package models;

import java.util.Objects;

/**
 *  parada 
 */
public class Stop {
    private String stopId;
    private String shortName;
    private double decimalLongitude;
    private double decimalLatitude;

    public Stop(String stopId, String shortName, double decimalLongitude, double decimalLatitude) {
        this.stopId = stopId;
        this.shortName = shortName;
        this.decimalLongitude = decimalLongitude;
        this.decimalLatitude = decimalLatitude;
    }

    public String getStopId() {
        return stopId;
    }

    public void setStopId(String stopId) {
        this.stopId = stopId;
    }

    public String getShortName() {
        return shortName;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }

    public double getDecimalLongitude() {
        return decimalLongitude;
    }

    public void setDecimalLongitude(double decimalLongitude) {
        this.decimalLongitude = decimalLongitude;
    }

    public double getDecimalLatitude() {
        return decimalLatitude;
    }

    public void setDecimalLatitude(double decimalLatitude) {
        this.decimalLatitude = decimalLatitude;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Stop stop = (Stop) o;
        return Objects.equals(stopId, stop.stopId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(stopId);
    }

    @Override
    public String toString() {
        return shortName + " (" + stopId + ")";
    }
}
