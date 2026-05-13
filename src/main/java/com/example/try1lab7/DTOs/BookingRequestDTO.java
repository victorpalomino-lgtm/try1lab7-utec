package com.example.try1lab7.DTOs;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookingRequestDTO {
    @NotNull(message = "El ID del vuelo es obligatorio")
    private Long flightId;
}
