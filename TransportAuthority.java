package oop;

import java.util.ArrayList;
import java.util.List;

public class TransportAuthority {
    private List<TransportVehicle> vehicles;
    private List<Driver> drivers;
    private List<Route> routes;

    public TransportAuthority() {
        vehicles = new ArrayList<>();
        drivers = new ArrayList<>();
        routes = new ArrayList<>();
    }

    public void addVehicle(TransportVehicle v) {
        vehicles.add(v);
    }

    public void assignDriverToVehicle(Driver d, TransportVehicle v) {
        d.assignVehicle(v);
    }

    public void addRoute(Route route) {
        routes.add(route);
    }
}
