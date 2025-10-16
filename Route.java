package oop;
import java.util.List;
public class Route {
    // attributes
    private String routeNum;
    private List<Stop> stops;
    private int estimatedTravelTime;
    
    //constructor

    public Route(String routeNum, List<Stop> stops, int estimatedTravelTime) {
        this.routeNum = routeNum;
        this.stops = stops;
        this.estimatedTravelTime = estimatedTravelTime;
    }
    
    @Override
    public String toString() {
        return "route " + routeNum + " with " + stops.size() + " stops";
    }

    
    //getters and setters
    public String getRouteNum() {
        return routeNum;
    }

    public void setRouteNum(String routeNum) {
        this.routeNum = routeNum;
    }

    public List<Stop> getStops() {
        return stops;
    }

    public void setStops(List<Stop> stops) {
        this.stops = stops;
    }

    public int getEstimatedTravelTime() {
        return estimatedTravelTime;
    }

    public void setEstimatedTravelTime(int estimatedTravelTime) {
        this.estimatedTravelTime = estimatedTravelTime;
    }
    
    
    
    
    // method
    public int calculateTravelTime(){
        return estimatedTravelTime;
    };

}