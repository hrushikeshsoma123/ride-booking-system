package service;

import model.Driver;

import java.util.*;
import java.util.stream.Collectors;

public class DriverService {

    private Map<String, Driver> drivers = new HashMap<>();

    public void registerDriver(Driver driver) {

        drivers.put(driver.getId(), driver);
    }

    public List<Driver> getAvailableDrivers() {

        return drivers.values().stream().filter(Driver::isAvailable).collect(Collectors.toList());
    }
}