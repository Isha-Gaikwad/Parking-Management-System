package com.parking.model;

/**
 * Represents a parking slot in the lot. Tracks whether it's occupied
 * and which vehicle is using it.
 */
public class ParkingSlot {
    private int slotId;
    private boolean occupied;
    private Vehicle vehicle;

    public ParkingSlot(int slotId) {
        this.slotId = slotId;
        this.occupied = false;
        this.vehicle = null;
    }

    public int getSlotId() {
        return slotId;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void parkVehicle(Vehicle v) {
        this.vehicle = v;
        this.occupied = true;
    }

    public void removeVehicle() {
        this.vehicle = null;
        this.occupied = false;
    }

    @Override
    public String toString() {
        return "Slot " + slotId + " [" + (occupied ? "occupied" : "empty") + "]";
    }
}