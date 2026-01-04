package org.example.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue("TANKER")
@Getter
@Setter
public class Tanker extends Vehicle {

    private boolean forFlammable;

}
