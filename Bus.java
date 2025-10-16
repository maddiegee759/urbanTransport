package oop;

public abstract class Bus extends TransportVehicle implements Trackable{
    // attributes
    private int numStops;
    private boolean express;
    protected Route assignedRoute;


    // constructor
    public Bus(int numStops, boolean express, int vehicleID, int capacity) {
        super(vehicleID, capacity);
        this.numStops = numStops;
        this.express = express;
        
    }

    public void assignRoute(Route route) {
        this.assignedRoute = route;
    }
    
    @Override
    public void startService() {
        this.status = "active";
        System.out.println("Bus " + vehicleID + " is running on " + this.assignedRoute);
    }
    
    
    @Override
    public void endService() {
        this.status = "inactive";
        System.out.println("Bus " + vehicleID + " is not running");
    }
    
    
}
