package com.example.RecuGerman.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Mesadejuego {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime inicio = LocalDateTime.now();
    private String estatus;
    private Double montoApuesta;

    @ManyToOne
    @JoinColumn(name = "participante_id")
    private Participante jugador;
}