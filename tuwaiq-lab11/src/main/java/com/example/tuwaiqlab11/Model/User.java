package com.example.tuwaiqlab11.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;
    @Column(nullable = false,columnDefinition = "VARCHAR(30)")
    @NotEmpty(message = "Username must not be empty")
    @Size(min = 3, message = "Username must be more than 2 characters")
    @Pattern(regexp = "^[a-zA-Z]+$", message = "Name must contain only characters (no numbers).")
    private String username;
    @Column(nullable = false)
    @NotEmpty(message = "Password must not be empty")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
    @Column(nullable = false, unique = true)
    @NotEmpty(message = "Email must not be empty")
    @Email(message = "Email must be valid format")
    private String email;
    @Column(nullable = false)
    @NotNull(message = "Registration date cannot be null")
    private LocalDate registrationDate;
}