import model.*;
import service.*;
import strategy.*;

import java.util.Collection;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        RiderService riderService = new RiderService();

        DriverService driverService = new DriverService();

        RideMatchingStrategy strategy = new NearestDriverStrategy();

        FareStrategy fareStrategy = new DefaultFareStrategy();

        RideService rideService = new RideService(strategy, fareStrategy, driverService);

        while (true) {

            showMenu();

            try {

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        addRider(riderService);
                        break;

                    case 2:
                        addDriver(driverService);
                        break;

                    case 3:
                        showDrivers(driverService);
                        break;

                    case 4:
                        requestRide(riderService, rideService);
                        break;

                    case 5:
                        completeRide(rideService);
                        break;

                    case 6:
                        showRides(rideService);
                        break;

                    case 7:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid choice");
                }

            } catch (Exception ex) {

                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private static void showMenu() {

        System.out.println("\n===== RIDE BOOKING SYSTEM =====");

        System.out.println("1. Add Rider");
        System.out.println("2. Add Driver");
        System.out.println("3. View Available Drivers");
        System.out.println("4. Request Ride");
        System.out.println("5. Complete Ride");
        System.out.println("6. View All Rides");
        System.out.println("7. Exit");

        System.out.print("Enter Choice: ");
    }

    private static void addRider(RiderService riderService) {

        System.out.print("Enter Rider ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Rider Name: ");

        String name = scanner.nextLine();

        System.out.print("Enter Rider Location: ");

        String location = scanner.nextLine();

        Rider rider = new Rider(id, name, location);

        riderService.registerRider(rider);

        System.out.println("Rider added successfully");
    }

    private static void addDriver(DriverService driverService) {

        System.out.print("Enter Driver ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Driver Name: ");

        String name = scanner.nextLine();

        System.out.print("Enter Driver Location: ");

        String location = scanner.nextLine();

        Driver driver = new Driver(id, name, location, true, 0);

        driverService.registerDriver(driver);

        System.out.println("Driver added successfully");
    }

    private static void showDrivers(DriverService driverService) {

        List<Driver> drivers = driverService.getAvailableDrivers();

        System.out.println("\n===== AVAILABLE DRIVERS =====");

        if (drivers.isEmpty()) {

            System.out.println("No drivers available");

            return;
        }

        for (Driver driver : drivers) {

            System.out.println("ID: " + driver.getId() + " | Name: " + driver.getName() + " | Location: " + driver.getCurrentLocation());
        }
    }

    private static void requestRide(RiderService riderService, RideService rideService) {

        System.out.print("Enter Rider ID: ");

        String riderId = scanner.nextLine();

        Rider rider = riderService.getRiderById(riderId);

        if (rider == null) {

            System.out.println("Rider not found");

            return;
        }

        System.out.print("Enter Ride Distance: ");

        double distance = Double.parseDouble(scanner.nextLine());

        Ride ride = rideService.requestRide(rider, distance);

        System.out.println("\nRide Requested Successfully");

        System.out.println("Ride ID: " + ride.getId());

        System.out.println("Assigned Driver: " + ride.getDriver().getName());

        System.out.println("Ride Status: " + ride.getStatus());
    }

    private static void completeRide(RideService rideService) {

        System.out.print("Enter Ride ID: ");

        String rideId = scanner.nextLine();

        FareReceipt receipt = rideService.completeRide(rideId);

        System.out.println("\nRide Completed Successfully");

        System.out.println("Total Fare: " + receipt.getAmount());
    }

    private static void showRides(RideService rideService) {

        Collection<Ride> rides = rideService.getAllRides();

        System.out.println("\n===== ALL RIDES =====");

        if (rides.isEmpty()) {

            System.out.println("No rides found");

            return;
        }

        for (Ride ride : rides) {

            System.out.println("Ride ID: " + ride.getId());

            System.out.println("Rider: " + ride.getRider().getName());

            System.out.println("Driver: " + ride.getDriver().getName());

            System.out.println("Distance: " + ride.getDistance());

            System.out.println("Status: " + ride.getStatus());

            System.out.println("------------------------------------------------");
        }
    }
}