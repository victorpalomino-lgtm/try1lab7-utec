package com.example.try1lab7.Service;

import com.example.try1lab7.DTOs.BookingRequestDTO;
import com.example.try1lab7.DTOs.BookingResponseDTO;
import com.example.try1lab7.Entity.Booking;
import com.example.try1lab7.Entity.Flight;
import com.example.try1lab7.Entity.User;
import com.example.try1lab7.Exception.BadRequestException;
import com.example.try1lab7.Exception.ResourceNotFoundException;
import com.example.try1lab7.Repository.BookingRepository;
import com.example.try1lab7.Repository.FlightRepository;
import com.example.try1lab7.Repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;


import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final UserRepository userRepository;

    public BookingService(BookingRepository bookingRepository, FlightRepository flightRepository, UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.flightRepository = flightRepository;
        this.userRepository = userRepository;
    }

    public BookingResponseDTO bookFlight(BookingRequestDTO request) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        Flight flight = flightRepository.findById(request.getFlightId())
                .orElseThrow(() -> new ResourceNotFoundException("Vuelo no encontrado"));

        if (flight.getAvailableSeats() <= 0) {
            throw new BadRequestException("El vuelo no tiene asientos disponibles");
        }

        if (flight.getDepartureTime().isBefore(LocalDateTime.now())) {
            throw new BadRequestException("No se pueden reservar vuelos pasados o en tránsito");
        }

        List<Booking> conflicts = bookingRepository.findConflictingBookings(
                user.getId(), flight.getDepartureTime(), flight.getArrivalTime());
        if (!conflicts.isEmpty()) {
            throw new BadRequestException("Tienes otra reserva que entra en conflicto con este horario");
        }

        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        flightRepository.save(flight);

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setFlight(flight);

        booking.setBookingDate(LocalDateTime.now());

        Booking savedBooking = bookingRepository.save(booking);

        generateEmailFile(savedBooking);

        return mapToResponseDTO(savedBooking);
    }

    public BookingResponseDTO getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reserva no encontrada"));
        return mapToResponseDTO(booking);
    }

    private void generateEmailFile(Booking booking) {
        String filename = "flight_booking_email_" + booking.getId() + ".txt";


        DateTimeFormatter nanoFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSSSS");

        DateTimeFormatter simpleFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

        String content = String.format(
                "Hello %s %s,\n" +
                        "Your booking is confirmed.\n" +
                        "bookingDate: %s\n" +
                        "customerFirstName: %s\n" +
                        "customerLastName: %s\n" +
                        "flightNumber: %s\n" +
                        "estDepartureTime: %s\n" +
                        "estArrivalTime: %s\n" +
                        "Bon Voyage!",
                booking.getUser().getFirstName(),
                booking.getUser().getLastName(),
                booking.getBookingDate().format(nanoFormatter),
                booking.getUser().getFirstName(),
                booking.getUser().getLastName(),
                booking.getFlight().getFlightNumber(),
                booking.getFlight().getDepartureTime().format(simpleFormatter),
                booking.getFlight().getArrivalTime().format(simpleFormatter)
        );

        try {
            Files.writeString(Paths.get(filename), content);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private BookingResponseDTO mapToResponseDTO(Booking booking) {
        BookingResponseDTO dto = new BookingResponseDTO();
        dto.setId(String.valueOf(booking.getId()));
        dto.setBookingDate(booking.getBookingDate());
        dto.setFlightId(String.valueOf(booking.getFlight().getId()));
        dto.setFlightNumber(booking.getFlight().getFlightNumber());
        dto.setCustomerId(String.valueOf(booking.getUser().getId()));
        dto.setCustomerFirstName(booking.getUser().getFirstName());
        dto.setCustomerLastName(booking.getUser().getLastName());
        dto.setEstDepartureTime(booking.getFlight().getDepartureTime());
        dto.setEstArrivalTime(booking.getFlight().getArrivalTime());
        return dto;
    }
}