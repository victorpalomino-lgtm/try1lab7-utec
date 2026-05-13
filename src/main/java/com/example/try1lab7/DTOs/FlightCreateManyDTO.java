package com.example.try1lab7.DTOs;

import com.example.try1lab7.Entity.Flight;
import lombok.Data;
import java.util.List;

@Data
public class FlightCreateManyDTO {
    private List<Flight> inputs;
}