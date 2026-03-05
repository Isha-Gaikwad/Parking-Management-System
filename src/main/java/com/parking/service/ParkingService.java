package com.parking.service;

import com.parking.model.ParkingSlot;
import com.parking.model.Vehicle;
import com.parking.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ParkingService {

    private List<ParkingSlot> slots;
    private static final int TOTAL_SLOTS = 10;
    private Connection connection;

    public ParkingService() {

        slots = new ArrayList<>();

        for (int i = 1; i <= TOTAL_SLOTS; i++) {
            slots.add(new ParkingSlot(i));
        }

        connection = DBConnection.getConnection();

        createTablesIfNeeded();
    }

    private void createTablesIfNeeded() {

        try (Statement stmt = connection.createStatement()) {

            String create = "CREATE TABLE IF NOT EXISTS parking (" +
                    "slot_id INT PRIMARY KEY," +
                    "reg_number VARCHAR(20)," +
                    "entry_time BIGINT)";

            stmt.execute(create);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void vehicleEntry(String regNumber) {

        for (ParkingSlot slot : slots) {

            if (!slot.isOccupied()) {

                Vehicle v = new Vehicle(regNumber);

                slot.parkVehicle(v);

                saveToDatabase(slot);

                System.out.println("Vehicle parked in slot " + slot.getSlotId());

                return;
            }
        }

        System.out.println("Parking full");
    }

    private void saveToDatabase(ParkingSlot slot) {

        String insert = "REPLACE INTO parking(slot_id, reg_number, entry_time) VALUES (?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(insert)) {

            ps.setInt(1, slot.getSlotId());
            ps.setString(2, slot.getVehicle().getRegistrationNumber());
            ps.setLong(3, slot.getVehicle().getEntryTimeMillis());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public String vehicleExit(int slotId) {

        if (slotId < 1 || slotId > TOTAL_SLOTS) {
            return "Invalid slot number";
        }

        ParkingSlot slot = slots.get(slotId - 1);

        if (!slot.isOccupied()) {
            return "Slot already empty";
        }

        long stayMillis = System.currentTimeMillis() - slot.getVehicle().getEntryTimeMillis();

        double hours = stayMillis / 1000.0 / 60.0 / 60.0;

        double fee = Math.ceil(hours) * 10;

        String result =
                "Vehicle exited from slot " + slotId +
                "\nParking duration: " + Math.ceil(hours) + " hours" +
                "\nParking fee: ₹" + fee;

        slot.removeVehicle();

        removeFromDatabase(slotId);

        return result;
    }

    private void removeFromDatabase(int slotId) {

        String delete = "DELETE FROM parking WHERE slot_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(delete)) {

            ps.setInt(1, slotId);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // GUI आणि Console साठी parking status
    public String getParkingStatus() {

        StringBuilder sb = new StringBuilder();

        sb.append("Parking Slots\n");
        sb.append("--------------------\n");

        for (ParkingSlot slot : slots) {

            if (slot.isOccupied()) {

                sb.append("Slot ")
                        .append(slot.getSlotId())
                        .append(" → ")
                        .append(slot.getVehicle().getRegistrationNumber())
                        .append("\n");

            } else {

                sb.append("Slot ")
                        .append(slot.getSlotId())
                        .append(" → Empty\n");
            }
        }

        return sb.toString();
    }

    // console display
    public void displayStatus() {
        System.out.println(getParkingStatus());
    }

    public void loadState() {

        String query = "SELECT slot_id, reg_number, entry_time FROM parking";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {

                int id = rs.getInt("slot_id");
                String reg = rs.getString("reg_number");
                long time = rs.getLong("entry_time");

                ParkingSlot slot = slots.get(id - 1);

                slot.parkVehicle(new Vehicle(reg));

                slot.getVehicle().setEntryTimeMillis(time);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}