/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parkingsystemapp;
import java.util.ArrayList;

/**
 *
 * @author Smart Touch PC
 */
public class ParkingLot {
    private final int capacity;
    private final ArrayList<Vehicle> vehicles;

    public ParkingLot(int capacity) {
        this.capacity = capacity;
        vehicles = new ArrayList<>();
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicles.size() < capacity) {
            vehicles.add(vehicle);
            System.out.println(vehicle.getType() + " with plate " + vehicle.getPlateNumber() + " parked.");
        } else {
            System.out.println("Parking lot full!");
        }
    }

    public void removeVehicle(String plateNumber) {
        Vehicle found = null;
        for (Vehicle v : vehicles) {
            if (v.getPlateNumber().equalsIgnoreCase(plateNumber)) {
                found = v;
                break;
            }
        }
        if (found != null) {
            vehicles.remove(found);
            System.out.println("Removed vehicle with plate " + plateNumber);
        } else {
            System.out.println("Vehicle not found.");
        }
    }

    public void displaySlots() {
        System.out.println("\n--- Current Parking Slots ---");
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles parked.");
        } else {
            for (Vehicle v : vehicles) {
                System.out.println(v.getType() + " - " + v.getPlateNumber());
            }
        }
        System.out.println("Available slots: " + (capacity - vehicles.size()));
    }
}
