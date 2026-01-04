package org.example.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class TransportDto {
    public Long id;
    public String startPoint;
    public String endPoint;
    public LocalDate departureDate;
    public LocalDate arrivalDate;
    public String cargo;
    public double cargoWeight;
    public double price;
    public boolean paid;
}
