package com.example.try1lab7.Repository;
import com.example.try1lab7.Entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;


public interface FlightRepository extends JpaRepository<Flight, Long> {

    List<Flight> findByFlightNumberContainingIgnoreCase(String flightNumber);

    List<Flight> findByAirlineNameContainingIgnoreCase(String airlineName);

    List<Flight> findByDepartureTimeBetween(LocalDateTime start, LocalDateTime end);

    boolean existsByFlightNumber(String flightNumber);
}
