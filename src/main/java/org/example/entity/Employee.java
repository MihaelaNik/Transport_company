package org.example.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "employees")
@Getter
@Setter
public class Employee extends BaseEntity {

    @Column(nullable = false)
    private String name;

    private double salary;

    @Enumerated(EnumType.STRING)
    private Qualification qualification;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private TransportCompany company;


}