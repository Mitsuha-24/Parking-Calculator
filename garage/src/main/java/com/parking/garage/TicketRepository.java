package com.parking.garage;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Add this to help Spring find it
public interface TicketRepository extends JpaRepository<ParkingTicket, Long> {
}