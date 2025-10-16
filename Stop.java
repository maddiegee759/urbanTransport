package oop;

public class Stop {
    //attributes
    private String locationName;
    private String coordinates;
    private String stopType;
    
    //constructor
    public Stop(String locationName, String coordinates, String stopType) {
        this.locationName = locationName;
        this.coordinates = coordinates;
        this.stopType = stopType;
    }
    
    @Override
    public String toString() {
    return locationName;
    }

    //getters and setters
    public String getLocationName() {
        return locationName;
    }

    public void setLocationName(String locationName) {
        this.locationName = locationName;
    }

    public String getCoordinates() {
        return coordinates;
    }

    public void setCoordinates(String coordinates) {
        this.coordinates = coordinates;
    }

    public String getStopType() {
        return stopType;
    }

    public void setStopType(String stopType) {
        this.stopType = stopType;
    }


    
}
