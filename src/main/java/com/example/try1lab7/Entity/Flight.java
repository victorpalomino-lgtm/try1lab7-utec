package com.example.try1lab7.Entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;


@Data
@Entity
@Table(name = "flights")
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El número de vuelo es obligatorio")

    @Pattern(regexp = "^[A-Z]{2,3}[0-9]{3}$", message = "El formato debe ser de 2-3 letras y 3 números (ej. AA448)")
    @Column(unique = true, nullable = false, length = 6)
    private String flightNumber;

    @NotBlank(message = "La aerolínea es obligatoria")
    @Column(nullable = false)
    private String airlineName;

    @JsonProperty("estDepartureTime")
    @Column(nullable = false)
    private LocalDateTime departureTime;

    @JsonProperty("estArrivalTime")
    @Column(nullable = false)
    private LocalDateTime arrivalTime;

    @Min(value = 0, message = "Los asientos disponibles no pueden ser negativos")
    @Column(nullable = false)
    private Integer availableSeats;
}