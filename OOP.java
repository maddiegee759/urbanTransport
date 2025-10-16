package oop;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Scanner;
public class OOP {
    public static void main(String[] args) throws UnsupportedEncodingException {
        //statement to fix £ not displaying
        System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
        
        //INSTANCES
        //stops
        Stop stop1 = new Stop("Scotstoun Terminus","55.982481, -3.381481","Bus stop");
        Stop stop2 = new Stop("Hillpark Steps","55.962795, -3.275485","Bus stop");
        Stop stop3 = new Stop("Telford Road", "55.960210, -3.256125","Bus stop");
        Stop stop4 = new Stop("Craigleith Road", "55.960227, -3.256148","Bus stop");
        Stop stop5 = new Stop("Drumsheugh Place", "55.951685, -3.211644","Bus/taxi");
        Stop stop6 = new Stop("West End", "55.948781, -3.211139", "Tram Stop");
        Stop stop7 = new Stop("Bankhead", "55.929035, -3.293400", "Bus/Tram Stop");
        Stop stop8 = new Stop("EDI Airport", "55.947933, -3.360391", "Tram Stop");
        
        
        
        //routes
        Route route1 = new Route("43o", Arrays.asList(stop1, stop2, stop3, stop4, stop5), 48);
        Route route2 = new Route("43r",Arrays.asList(stop5, stop4, stop3, stop2, stop1), 48);
        Route route3 = new Route("21o", Arrays.asList(stop2, stop7),32);
        Route route4 = new Route("21r",Arrays.asList(stop7, stop2), 32);
        Route route5 = new Route("TRAMo", Arrays.asList(stop6, stop7, stop8), 28); // ID - only 1 tram route (outbound)
        Route route6 = new Route("TRAMr", Arrays.asList(stop8, stop7, stop6), 28); // ID - only 1 tram route (return)
        Route route7 = new Route("TAXIPU1", Arrays.asList(stop5), 0); //PU1 - pick up 1
        
        //vehicles
        Bus bus1 = new Bus(5,true,100,25){
            //trackable interface override for BUS ONLY
            @Override
            public String getCoordinates() {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter coordinates");
                String coords = sc.nextLine();
                String location;
                    switch (coords) {
                        case "55.982481, -3.381481":
                            location = "Scotstoun Terminus";
                            break;
                        case "55.962795, -3.275485":
                            location = "Hillpark Steps";
                            break;
                        case "55.960210, -3.256125":
                            location = "Telford Road";
                            break;
                        case "55.960227, -3.256148":
                            location = "Craigleith Road";
                            break;
                        case "55.951685, -3.211644":
                            location = "Drumsheugh Place";
                            break;
                        case "55.929035, -3.293400":
                            location = "Bankhead";
                            break;
                        default:
                            location = "unknown location";
                    }
                    return "The bus is at " + location;

            }

        };
        
        Tram tram1 = new Tram(true,200,50) {
            //trackable interface override for TRAM ONLY
            @Override
            public String getCoordinates() {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter coordinates");
                String coords = sc.nextLine();
                String location;
                    switch (coords) {
                        case "55.948781, -3.211139":
                            location = "West End";
                            break;
                        case "55.929035, -3.293400":
                            location = "Bankhead";
                            break;
                        case "55.947933, -3.360391":
                            location = "EDI Airport";
                            break;
                        default:
                            location = "unknown location";
                    }
                    return "The tram is at " + location;

            }

        };
        
        Taxi taxi1 = new Taxi(false, 62894, 300, 6);
        
        //drivers
        Driver driver1 = new Driver("Maddie Gee", 1, true);
        Driver driver2 = new Driver("Megan Corsie", 2, false);
        
        //transport authority
        TransportAuthority authority = new TransportAuthority();
        authority.addVehicle(bus1);
        authority.addVehicle(tram1);
        authority.addVehicle(taxi1);
        authority.addRoute(route1);
        authority.addRoute(route2);
        authority.addRoute(route3);
        authority.addRoute(route4);
        authority.addRoute(route5);
        authority.addRoute(route6);
        authority.addRoute(route7);
        authority.assignDriverToVehicle(driver1, bus1);
        //initially unavailable
        authority.assignDriverToVehicle(driver2, tram1);
        //now available
        driver2.setShiftAvailability(true);
        authority.assignDriverToVehicle(driver2, tram1);
        
        

        //passengers
        Passenger passenger1 = new Passenger("Katrina", "Penman", false, true);
        Passenger passenger2 = new Passenger("Veronica", "Bravo", false, true);
        Passenger passenger3 = new Passenger("Jorge", "Correia", false, false);
        
      
        //white space for readability
        System.out.println();
        
        //tickets
        Ticket ticket1 = new Ticket(route1, passenger1, bus1);
        passenger1.purchaseTicket(ticket1);

        System.out.println(passenger1.getPassengerFirstName() +
                " purchased ticket for route " + route1.getRouteNum() +
                " with stops " + route1.getStops() +
                " costing £" + ticket1.getFare());

        Ticket ticket2 = new Ticket(route6, passenger2, tram1);
        passenger2.purchaseTicket(ticket2);

        System.out.println(passenger2.getPassengerFirstName() +
                " purchased ticket for route " + route6.getRouteNum() +
                " with stops " + route6.getStops() +
                " costing £" + ticket2.getFare());
        
        Ticket ticket3 = new Ticket(route7, passenger3, taxi1);
        passenger3.purchaseTicket(ticket3);

        System.out.println(passenger3.getPassengerFirstName() +
                " purchased ticket for route " + route7.getRouteNum() +
                " from " + route7.getStops() +
                " costing £" + ticket3.getFare());
        
        
        //white space for readability
        System.out.println();
        
        
        //assign route then start service
        bus1.assignRoute(route1);
        bus1.startService();
        
        tram1.assignRoute(route6);
        tram1.startService();
        
        
        //white space for readability
        System.out.println();
        
        System.out.print("For tracking bus " + bus1.getVehicleID() + ": ");
        System.out.print(bus1.getCoordinates());
        
        
        //end service
        bus1.endService();
        //driver not assigned to bus1
        authority.assignDriverToVehicle(null, bus1);
        //driver now available
        driver1.setShiftAvailability(true);
        
        tram1.endService();
        authority.assignDriverToVehicle(null, tram1);
        driver2.setShiftAvailability(true);
        }
}