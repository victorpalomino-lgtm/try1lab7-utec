package com.example.try1lab7.Service;

import com.example.try1lab7.Entity.Flight;
import com.example.try1lab7.Exception.ResourceNotFoundException;
import com.example.try1lab7.Repository.FlightRepository;
import com.example.try1lab7.Exception.BadRequestException;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
@Service
public class FlightService {

    private final FlightRepository flightRepository;


    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }


    public Flight createFlight(Flight flight) {
        if (flight.getAvailableSeats() == null || flight.getAvailableSeats() <= 0) {
            throw new BadRequestException("Los asientos disponibles deben ser mayores a 0 al crear un vuelo");
        }


        if (flightRepository.existsByFlightNumber(flight.getFlightNumber())) {
            throw new BadRequestException("El número de vuelo ya existe en el sistema");
        }

        if (flight.getDepartureTime().isAfter(flight.getArrivalTime()) ||
                flight.getDepartureTime().isEqual(flight.getArrivalTime())) {
            // Usamos la excepción que creamos antes para lanzar un Error 400
            throw new BadRequestException("La hora de salida debe ser anterior a la de llegada");
        }


        if (flightRepository.existsByFlightNumber(flight.getFlightNumber())) {
            throw new BadRequestException("El número de vuelo ya existe en el sistema");
        }

        return flightRepository.save(flight);
    }
    public List<Flight> searchFlights(String flightNumber, String airlineName, LocalDateTime start, LocalDateTime end) {
        if (flightNumber != null && !flightNumber.isBlank()) {
            return flightRepository.findByFlightNumberContainingIgnoreCase(flightNumber);
        } else if (airlineName != null && !airlineName.isBlank()) {
            return flightRepository.findByAirlineNameContainingIgnoreCase(airlineName);
        } else if (start != null && end != null) {
            return flightRepository.findByDepartureTimeBetween(start, end);
        }
        return flightRepository.findAll();
    }
    public Flight getFlightById(Long id) {
        return flightRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vuelo no encontrado"));
    }
    public List<Flight> createMany(List<Flight> flights) {
        return flightRepository.saveAll(flights);
    }
}