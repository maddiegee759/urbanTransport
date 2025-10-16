package oop;

public abstract class Tram extends TransportVehicle implements Trackable {
    // attribute
    private boolean airport;
    protected Route assignedRoute;
    
    
    //contructor
    public Tram(boolean airport, int vehicleID, int capacity) {
        super(vehicleID, capacity);
        this.airport = airport;
    }
    
    public void assignRoute(Route route) {
        this.assignedRoute = route;
    }
    
    @Override
    public void startService() {
        this.status = "active";
        System.out.println("Tram " + vehicleID + " is running on " + this.assignedRoute);
    }
    
    @Override
    public void endService() {
        this.status = "inactive";
        System.out.println("Tram " + vehicleID + " is not running");
    }
}
