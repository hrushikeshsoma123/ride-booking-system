package strategy;

import model.Driver;
import model.Rider;

import java.util.Arrays;
import java.util.List;

public class NearestDriverStrategy implements RideMatchingStrategy {

    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) {

        if (drivers.isEmpty()) {
            return null;
        }

        for (Driver driver : drivers) {

            if (driver.getCurrentLocation().toLowerCase().contains(extractCity(rider.getLocation()).toLowerCase())) {

                return driver;
            }
        }

        return drivers.get(0);
    }

    private String extractCity(String address) {

        String[] parts = address.split(",");
        System.out.println(Arrays.toString(parts));

        return parts[parts.length - 1].trim();
    }
}