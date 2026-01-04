package org.example.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue("BUS")
@Getter
@Setter
public class Bus extends Vehicle {

    private int seats;


}
