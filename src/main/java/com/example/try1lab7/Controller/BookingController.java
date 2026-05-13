package com.example.try1lab7.Controller;

import com.example.try1lab7.DTOs.BookingRequestDTO;
import com.example.try1lab7.DTOs.BookingResponseDTO;
import com.example.try1lab7.DTOs.NewIdDTO;
import com.example.try1lab7.Service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/flights/book")
    public ResponseEntity<NewIdDTO> bookFlight(@Valid @RequestBody BookingRequestDTO request) {
        BookingResponseDTO booking = bookingService.bookFlight(request);
        return new ResponseEntity<>(new NewIdDTO(booking.getId()), HttpStatus.OK);
    }

    @GetMapping("/flights/book/{id}")
    public ResponseEntity<BookingResponseDTO> getBooking(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }
}