package com.parking.garage;

import jakarta.persistence.*;

@Entity // This tells the DB to create a table for this
public class ParkingTicket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String vehicleType;
    private int minutes;
    private double price;

    // Standard Constructor
    public ParkingTicket() {}

    public ParkingTicket(String vehicleType, int minutes, double price) {
        this.vehicleType = vehicleType;
        this.minutes = minutes;
        this.price = price;
    }
    
    // Getters
    public Long getId() { return id; }
    public String getVehicleType() { return vehicleType; }
    public double getPrice() { return price; }
}