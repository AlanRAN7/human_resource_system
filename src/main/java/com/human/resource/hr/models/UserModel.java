package com.human.resource.hr.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;


@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class UserModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(unique = true)
    @NotBlank(message = "The username can't be empty")
    private String username;

    @NotBlank(message = "The password can't be empty")
    private String password;

    private String role;

}
