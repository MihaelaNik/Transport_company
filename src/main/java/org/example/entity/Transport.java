package org.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "transports")
@Getter
@Setter
public class Transport extends BaseEntity{

    private String startPoint;
    private String endPoint;

    private LocalDate departureDate;
    private LocalDate arrivalDate;

    private String cargo;
    private double cargoWeight;

    private double price;
    private boolean paid;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @ManyToOne
    @JoinColumn(name = "driver_id")
    private Employee driver;

    @ManyToOne
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private TransportCompany company;
}
