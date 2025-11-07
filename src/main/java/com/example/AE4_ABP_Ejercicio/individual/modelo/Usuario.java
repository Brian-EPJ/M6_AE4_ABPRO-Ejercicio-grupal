package com.example.AE4_ABP_Ejercicio.individual.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Usuario {

    @Id
    private String username;
    private String password;
    private String role;
    private boolean enabled = true;
}
