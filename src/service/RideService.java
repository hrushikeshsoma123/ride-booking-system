package service;

import model.*;
import strategy.*;

import java.time.LocalDateTime;
import java.util.*;

public class RideService {

    private Map<String, Ride> rides = new HashMap<>();

    private RideMatchingStrategy matchingStrategy;

    private FareStrategy fareStrategy;

    private DriverService driverService;

    public RideService(RideMatchingStrategy matchingStrategy, FareStrategy fareStrategy, DriverService driverService) {

        this.matchingStrategy = matchingStrategy;

        this.fareStrategy = fareStrategy;

        this.driverService = driverService;
    }

    public Ride requestRide(Rider rider, double distance) {

        List<Driver> drivers = driverService.getAvailableDrivers();

        if (drivers.isEmpty()) {

            throw new RuntimeException("No drivers available");
        }

        Driver driver = matchingStrategy.findDriver(rider, drivers);

        driver.setAvailable(false);

        Ride ride = new Ride(UUID.randomUUID().toString(), rider, driver, distance, RideStatus.ASSIGNED);

        rides.put(ride.getId(), ride);

        return ride;
    }

    public FareReceipt completeRide(String rideId) {

        Ride ride = rides.get(rideId);

        if (ride == null) {

            throw new RuntimeException("Ride not found");
        }

        ride.setStatus(RideStatus.COMPLETED);

        Driver driver = ride.getDriver();

        driver.setAvailable(true);

        driver.incrementCompletedRides();

        double fare = fareStrategy.calculateFare(ride);

        return new FareReceipt(ride.getId(), fare, LocalDateTime.now());
    }

    public Collection<Ride> getAllRides() {

        return rides.values();
    }
}