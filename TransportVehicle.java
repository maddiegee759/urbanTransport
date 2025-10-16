package oop;
public abstract class TransportVehicle {
    // attributes
    protected int vehicleID;
    protected int capacity;
    protected String status; 
    protected Route assignedRoute;
    protected Driver assignedDriverID;

    public TransportVehicle(int vehicleID, int capacity) {
        this.vehicleID = vehicleID;
        this.capacity = capacity;
        this.status = "inactive";
    }

    public abstract void startService();
    public abstract void endService();

    public void assignRoute(Route route) {
        this.assignedRoute = route;
    }
    
    public void assignDriver(Driver driverID) {
        this.assignedDriverID = driverID;
    }

    
    // getters and setters
    public int getVehicleID() {
        return vehicleID;
    }

    public void setVehicleID(int vehicleID) {
        this.vehicleID = vehicleID;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Route getAssignedRoute() {
        return assignedRoute;
    }

    public void setAssignedRoute(Route assignedRoute) {
        this.assignedRoute = assignedRoute;
    }

    public Driver getAssignedDriverID() {
        return assignedDriverID;
    }

    public void setAssignedDriverID(Driver assignedDriverID) {
        this.assignedDriverID = assignedDriverID;
    }
    
    
    
    
    
}
