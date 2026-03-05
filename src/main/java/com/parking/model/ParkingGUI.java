package com.parking;

import com.parking.service.ParkingService;

import javax.swing.*;
import java.awt.*;

public class ParkingGUI {

    private ParkingService service = new ParkingService();

    public ParkingGUI() {

        JFrame frame = new JFrame("Parking Management System");
        frame.setSize(500,400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JTextField inputField = new JTextField(12);

        JButton entryBtn = new JButton("Vehicle Entry");
        JButton exitBtn = new JButton("Vehicle Exit");
        JButton statusBtn = new JButton("Show Parking Status");

        JTextArea output = new JTextArea(15,40);
        output.setEditable(false);

        frame.add(new JLabel("Vehicle Number / Slot Number:"));
        frame.add(inputField);

        frame.add(entryBtn);
        frame.add(exitBtn);
        frame.add(statusBtn);

        frame.add(new JScrollPane(output));

        // ENTRY BUTTON
        entryBtn.addActionListener(e -> {

    String vehicle = inputField.getText().trim();

    if(vehicle.isEmpty()){
        output.setText("Enter vehicle number.");
        return;
    }

    service.vehicleEntry(vehicle);

    output.setText("Vehicle " + vehicle + " parked successfully.");

    inputField.setText("");
});

        // EXIT BUTTON
        exitBtn.addActionListener(e -> {

    String input = JOptionPane.showInputDialog(frame, "Enter Slot Number to Exit:");

    if (input == null || input.trim().isEmpty()) {
        output.setText("Please enter slot number.");
        return;
    }

    try {

        int slot = Integer.parseInt(input);

        String result = service.vehicleExit(slot);

        output.setText(result);

    } catch (Exception ex) {

        output.setText("Invalid slot number.");
    }
});


        // STATUS BUTTON
        statusBtn.addActionListener(e -> {

            String status = service.getParkingStatus();

            output.setText(service.getParkingStatus());
        });


        frame.setVisible(true);
    }

    public static void main(String[] args) {

        new ParkingGUI();
    }
}