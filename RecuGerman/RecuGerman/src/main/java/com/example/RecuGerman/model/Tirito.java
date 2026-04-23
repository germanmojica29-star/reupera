package com.example.RecuGerman.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Tirito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer dadoUno;
    private Integer dadoDos;
    private Integer sumaTotal;
    private boolean gano;

    @ManyToOne
    @JoinColumn(name = "id_mesa")
    private Mesadejuego mesa;
}