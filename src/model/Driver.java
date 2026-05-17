package model;

public class Driver {

    private String id;
    private String name;
    private String currentLocation;
    private boolean available;
    private int completedRides;

    public Driver(String id, String name, String currentLocation, boolean available, int completedRides) {

        this.id = id;
        this.name = name;
        this.currentLocation = currentLocation;
        this.available = available;
        this.completedRides = completedRides;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public int getCompletedRides() {
        return completedRides;
    }

    public void incrementCompletedRides() {
        completedRides++;
    }
}