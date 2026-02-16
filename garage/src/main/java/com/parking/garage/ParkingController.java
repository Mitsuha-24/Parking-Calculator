package com.parking.garage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class ParkingController {

    // 1. Link to your logic class
    private final ParkingCalculator calculator = new ParkingCalculator();

    // 2. Link to your Database Assistant
    @Autowired
    private TicketRepository repository;

    /**
     * This endpoint calculates the price, saves a ticket to the DB,
     * and returns a success message.
     * URL: http://localhost:8080/calculate?type=Car&mins=60
     */
    @GetMapping("/calculate")
    public String getParkingPrice(@RequestParam String type, @RequestParam int mins) {
        try {
            // Use logic to get price
            double price = calculator.calculatePrice(type, mins);

            // Create a Ticket object and save it
            ParkingTicket ticket = new ParkingTicket(type, mins, price);
            repository.save(ticket);

            return "Ticket Saved! Total: $" + price;
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    /**
     * This endpoint is used by the Frontend to fill the table.
     * It returns a JSON list of all tickets in the database.
     * URL: http://localhost:8080/tickets
     */
    @GetMapping("/tickets")
    public List<ParkingTicket> getAllTickets() {
        return repository.findAll();
    }

    /**
     * Optional: Clear history
     * URL: http://localhost:8080/clear
     */
    @GetMapping("/clear")
    public String clearHistory() {
        repository.deleteAll();
        return "All history cleared!";
    }
}