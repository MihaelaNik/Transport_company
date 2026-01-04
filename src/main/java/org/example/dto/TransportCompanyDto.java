package org.example.dto;


import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class TransportCompanyDto {

    private long id;
    private String name;
    private BigDecimal initialCapital;
    private LocalDate foundationDate;

}
