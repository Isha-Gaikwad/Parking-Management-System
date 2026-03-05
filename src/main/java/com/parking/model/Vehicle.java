package com.parking.model;

/**
 * Simple Vehicle class representing a car or bike entering the parking.
 * Contains basic properties like registration number and entry time.
 */
public class Vehicle {

    private String registrationNumber;
    private long entryTimeMillis;

    public Vehicle(String registrationNumber) {
        this.registrationNumber = registrationNumber;
        this.entryTimeMillis = System.currentTimeMillis();
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public long getEntryTimeMillis() {
        return entryTimeMillis;
    }

    public void setEntryTimeMillis(long entryTimeMillis) {
        this.entryTimeMillis = entryTimeMillis;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "registrationNumber='" + registrationNumber + '\'' +
                ", entryTimeMillis=" + entryTimeMillis +
                '}';
    }
}