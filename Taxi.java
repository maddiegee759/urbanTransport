package oop;

public class Taxi extends TransportVehicle{
    // attributes
    private boolean sharedVehicle;
    private int taxiNum;
    
    //constructor
    public Taxi(boolean sharedVehicle, int taxiNum, int vehicleID, int capacity) {
        super(vehicleID, capacity);
        this.sharedVehicle = sharedVehicle;
        this.taxiNum = taxiNum;
    }
    
    @Override
    public void startService() {
        this.status = "active";
        System.out.println("Taxi " + vehicleID + " is now available.");
    }

    //taxi does not need endService() because it only has 2 stops
    @Override
    public void endService() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
