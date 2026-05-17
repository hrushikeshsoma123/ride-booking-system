package strategy;

import model.Driver;
import model.Rider;

import java.util.List;

public class LeastActiveDriverStrategy implements RideMatchingStrategy {

    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) {

        Driver selected = null;
        int minRides = Integer.MAX_VALUE;

        for (Driver driver : drivers) {

            if (!driver.isAvailable()) {
                continue;
            }

            if (driver.getCompletedRides() < minRides) {
                minRides = driver.getCompletedRides();
                selected = driver;
            }
        }

        return selected;
    }
}
