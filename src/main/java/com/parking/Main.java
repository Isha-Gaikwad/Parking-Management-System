package com.parking;

import com.parking.service.ParkingService;

import java.util.Scanner;

/**
 * Entry point for the console-based parking management application.
 */
public class Main {
    public static void main(String[] args) {
        ParkingService service = new ParkingService();
        service.loadState(); // restore any stored vehicles

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Vehicle entry\n2. Vehicle exit\n3. Display status\n4. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter registration number: ");
                    String reg = sc.next();
                    service.vehicleEntry(reg);
                    break;
                case 2:
                    System.out.print("Enter slot id to vacate: ");
                    int id = sc.nextInt();
                    service.vehicleExit(id);
                    break;
                case 3:
                    service.displayStatus();
                    break;
                case 4:
                    System.out.println("Goodbye");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}