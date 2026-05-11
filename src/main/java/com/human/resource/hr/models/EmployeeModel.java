package com.human.resource.hr.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeModel {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @NotBlank(message = "Name is required")
    private String nombre;
    @NotBlank(message = "LastName is required")
    private String apellido;

    @Column(unique = true)
    @NotBlank(message = "Email is required")
    private String correo;

    @NotBlank(message = "Salary is required")
    private Double salario;

    @NotBlank(message = "Workstation is required")
    private String puesto;

    @NotBlank(message = "Entry Date is required")
    private LocalDate fecha_ingreso;

}
