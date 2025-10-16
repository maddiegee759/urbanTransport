package oop;
import java.util.ArrayList;
import java.util.List;
public class Passenger {
    //attributes
    private String passengerFirstName;
    private String passengerLastName;
    private boolean senior;
    private boolean student;
    private List<Ticket> journeyHistory;
    
    //constructor
    public Passenger(String passengerFirstName, String passengerLastName, boolean senior, boolean student) {
        this.passengerFirstName = passengerFirstName;
        this.passengerLastName = passengerLastName;
        this.senior = senior;
        this.student = student;
        this.journeyHistory = new ArrayList<>();
    }
    
    //getters and setters
    public String getPassengerFirstName() {
        return passengerFirstName;
    }

    public void setPassengerFirstName(String passengerFirstName) {
        this.passengerFirstName = passengerFirstName;
    }

    public String getPassengerLastName() {
        return passengerLastName;
    }

    public void setPassengerLastName(String passengerLastName) {
        this.passengerLastName = passengerLastName;
    }

    public boolean isSenior() {
        return senior;
    }

    public void setSenior(boolean senior) {
        this.senior = senior;
    }

    public boolean isStudent() {
        return student;
    }

    public void setStudent(boolean student) {
        this.student = student;
    }

    public List<Ticket> getJourneyHistory() {
        return journeyHistory;
    }

    public void setJourneyHistory(List<Ticket> journeyHistory) {
        this.journeyHistory = journeyHistory;
    }

    
    //methods
    public void purchaseTicket(Ticket ticket) {
        journeyHistory.add(ticket);
    }
}
