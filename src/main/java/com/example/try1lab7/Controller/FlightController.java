package com.example.try1lab7.Controller;

import com.example.try1lab7.DTOs.FlightCreateManyDTO;
import com.example.try1lab7.DTOs.NewIdDTO;
import com.example.try1lab7.Entity.Flight;
import com.example.try1lab7.Service.FlightService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @PostMapping("/create")
    public ResponseEntity<NewIdDTO> createFlight(@Valid @RequestBody Flight flight) {
        Flight newFlight = flightService.createFlight(flight);
        return new ResponseEntity<>(new NewIdDTO(String.valueOf(newFlight.getId())), HttpStatus.CREATED);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Flight>> searchFlights(
            @RequestParam(required = false) String flightNumber,
            @RequestParam(required = false) String airlineName,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        return ResponseEntity.ok(flightService.searchFlights(flightNumber, airlineName, startDate, endDate));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Flight> getFlight(@PathVariable Long id) {
        return ResponseEntity.ok(flightService.getFlightById(id));
    }

    @PostMapping("/create-many")
    public ResponseEntity<List<Flight>> createManyFlights(@RequestBody FlightCreateManyDTO request) {
        List<Flight> savedFlights = flightService.createMany(request.getInputs());
        return new ResponseEntity<>(savedFlights, HttpStatus.CREATED);
    }
}