/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parkingsystemapp;

/**
 *
 * @author Smart Touch PC
 */
public class Motorbike extends Vehicle {
    public Motorbike(String plateNumber) {
        super(plateNumber);
    }

    @Override
    public String getType() {
        return "Motorbike";
    }
}
