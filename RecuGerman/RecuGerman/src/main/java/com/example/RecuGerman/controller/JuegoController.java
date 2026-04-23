package com.example.RecuGerman.controller;

import com.example.RecuGerman.dto.RegistroDTO;
import com.example.RecuGerman.model.*;
import com.example.RecuGerman.service.CasinoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/juego")
public class JuegoController {

    @Autowired private CasinoService service;

    @PostMapping("/iniciar")
    public Mesadejuego iniciar(@RequestBody RegistroDTO dto) {
        return service.iniciarPartida(dto.pId(), dto.monto());
    }

    @PostMapping("/tirar/{id}")
    public Tirito tirar(@PathVariable Long id) {
        return service.realizarTiro(id);
    }

    @PatchMapping("/finalizar/{id}")
    public Mesadejuego finalizar(@PathVariable Long id) {
        return service.finalizarPartidaManual(id);
    }

    @PatchMapping("/recargar")
    public Participante recargar(@RequestParam Long id, @RequestParam double monto) {
        return service.recargarSaldo(id, monto);
    }

    @GetMapping("/historial/{id}")
    public List<Mesadejuego> historial(@PathVariable Long id) {
        return service.obtenerHistorialPartidas(id);
    }
}