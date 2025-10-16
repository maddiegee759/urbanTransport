package oop;

public class Driver {
    //attributes
    private String driverName;
    private int driverID;
    private boolean shiftAvailability;
    
    //constructor
    public Driver(String driverName, int driverID, boolean shiftAvailability) {
        this.driverName = driverName;
        this.driverID = driverID;
        this.shiftAvailability = shiftAvailability;
    }
    
    //getters and setters
    public String getDriverName() {    
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public int getDriverID() {
        return driverID;
    }

    public void setDriverID(int driverID) {
        this.driverID = driverID;
    }

    public boolean isShiftAvailability() {
        return shiftAvailability;
    }

    public void setShiftAvailability(boolean shiftAvailability) {    
        this.shiftAvailability = shiftAvailability;
    }

    //method
    public void assignVehicle(TransportVehicle vehicle) {
        if (shiftAvailability) {
            shiftAvailability = false;
            System.out.println("Driver " + driverName + " is assigned to vehicle " + vehicle.vehicleID);
        } else {
            System.out.println("Driver " + driverName + " is not available.");
        }
    }
}
