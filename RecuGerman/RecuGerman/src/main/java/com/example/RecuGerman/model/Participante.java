package com.example.RecuGerman.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Participante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String apodo;
    private Double creditoActual;
    private boolean habilitado = true;
}