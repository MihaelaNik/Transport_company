package org.example.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue("TRUCK")
@Getter
@Setter
public class Truck extends Vehicle {

    private double maxLoad;

}

