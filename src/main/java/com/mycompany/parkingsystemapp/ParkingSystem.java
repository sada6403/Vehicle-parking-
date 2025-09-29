/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parkingsystemapp;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author Smart Touch PC
 */
public class ParkingSystem {
    public ParkingSystem() {
   }

   public static void main(String[] var0) throws IOException {
      Scanner var1 = new Scanner(System.in);
      ParkingLot var2 = new ParkingLot(5);

      while(true) {
         System.out.println("\n--- Vehicle Parking System ---");
         System.out.println("1. Add Vehicle");
         System.out.println("2. Remove Vehicle");
         System.out.println("3. Display Slots");
         System.out.println("4. Exit");
         System.out.print("Choose option: ");
         int var3 = var1.nextInt();
         switch (var3) {
            case 1 -> {
                System.out.print("Enter vehicle type (car/bike/bus): ");
                String var4 = var1.next();
                System.out.print("Enter plate number: ");
                String var5 = var1.next();
                Object var6 = null;
                if (var4.equalsIgnoreCase("car")) {
                    var6 = new Car(var5);
                } else if (var4.equalsIgnoreCase("bike")) {
                    var6 = new Motorbike(var5);
                } else if (var4.equalsIgnoreCase("bus")) {
                    var6 = new Bus(var5);
                }
                
                if (var6 != null) {
                    var2.addVehicle((Vehicle)var6);
                }
              }
            case 2 -> {
                System.out.print("Enter plate number to remove: ");
                String var7 = var1.next();
                var2.removeVehicle(var7);
              }
            case 3 -> var2.displaySlots();
            case 4 -> {
                System.out.println("Exiting...");
                return;
              }
            default -> System.out.println("Invalid option.");
         }
      }
   }
}
