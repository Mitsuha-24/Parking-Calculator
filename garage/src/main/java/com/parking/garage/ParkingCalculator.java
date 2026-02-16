package com.parking.garage;
public class ParkingCalculator {

    public double calculatePrice(String vehicleType, int minutes) {
        //rule 0: If vheical type or time is null or empty then throw an error
        if(vehicleType == null || vehicleType.trim().isEmpty()){
            throw new IllegalArgumentException("Vehicle type cannot be null or empty");
        }
        // Rule 1: Invalid case (must be first!)
        if (minutes < 0) {
            throw new IllegalArgumentException("Minutes cannot be negative or less than zero");
        }
        
        // Rule 2: First 15 minutes are free
        if (minutes <= 15) {
            return 0.0;
        }
        // Rule 3:if the mins excedds 1440 (24 hours) then cap it to 1440
        if( minutes > 1440){
            throw new IllegalArgumentException("You are excedding daliy limit for parking");
        }
        // Rule 4: Determine rate based on vehicle type (Case-Insensitive)
        double rate;
        if (vehicleType.equalsIgnoreCase("Truck")) {
            rate = 5.0;
        } else if(vehicleType.equalsIgnoreCase("Car")) {
            rate = 3.0; // Default rate for Cars or others
        }
        else if(vehicleType.equalsIgnoreCase("Bike")){
            rate = 2.0;
        }
        else if(vehicleType.equalsIgnoreCase("LMV")){
            rate = 4.0;
        }
        else {
            throw new IllegalArgumentException("Unknown Vehicle Type");
        }

        // Rule 5: Round up to the nearest hour
        double hours = Math.ceil(minutes / 60.0);
        double total = hours * rate;

        // Rule 6: Maximum Daily Cap
        if (total > 20.0) {
            return 20.0;
        }

        return total;
    }
}

