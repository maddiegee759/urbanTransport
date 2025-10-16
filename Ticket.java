package oop;

public class Ticket {
    //attributes
    private Route route;
    private Passenger passenger;
    private TransportVehicle vehicle;
    private double fare;
    
    //constructor
    public Ticket(Route route, Passenger passenger, TransportVehicle vehicle) {
        this.route = route;
        this.passenger = passenger;
        this.vehicle = vehicle;
        this.fare = calculateFare();
    }
    
    
    
    //getters and setters
    public Route getRoute() {
            return route;
    }

    public void setRoute(Route route) {
        this.route = route;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {    
        this.fare = fare;
    }

    //method
    public double calculateFare() {
        //bus/tram or taxi
        //if bus or tram
        // if student or senior it is 55p, else £2.25
        if (vehicle instanceof Bus ||vehicle instanceof Tram ){
            if (passenger.isSenior() || passenger.isStudent()){
                fare = 0.55;
            }
            else{
                fare = 2.35;
            }
        }
        //if taxi
        //no discount
        else {
            fare = 20.25;
        }
        //exception handling
        if (fare < 0) {
        throw new IllegalArgumentException("Fare cannot be negative");
        }
        return fare;
 
    }
        
}
