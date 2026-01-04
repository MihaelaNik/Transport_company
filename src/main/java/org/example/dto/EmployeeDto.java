package org.example.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.example.entity.Qualification;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class EmployeeDto {

    public long id;
    public String name;
    public double salary;
    public Qualification qualification;
}
