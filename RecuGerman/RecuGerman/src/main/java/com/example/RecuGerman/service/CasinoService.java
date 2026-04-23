package com.example.RecuGerman.service;

import com.example.RecuGerman.model.*;
import com.example.RecuGerman.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CasinoService {

    @Autowired private ParticipanteRepository pRepo;
    @Autowired private MesaRepository mRepo;
    @Autowired private TiritoRepository tRepo;


    @Transactional
    public Mesadejuego iniciarPartida(Long jugadorId, double apuesta) {
        Participante p = pRepo.findById(jugadorId).orElseThrow();
        if (!p.isHabilitado() || p.getCreditoActual() < apuesta) {
            throw new RuntimeException("Jugador inactivo o saldo insuficiente");
        }
        p.setCreditoActual(p.getCreditoActual() - apuesta);
        pRepo.save(p);

        Mesadejuego mesa = new Mesadejuego();
        mesa.setJugador(p);
        mesa.setMontoApuesta(apuesta);
        mesa.setEstatus("EN_JUEGO");
        return mRepo.save(mesa);
    }


    @Transactional
    public Tirito realizarTiro(Long partidaId) {
        Mesadejuego mesa = mRepo.findById(partidaId).orElseThrow();

        int d1 = (int) (Math.random() * 6) + 1;
        int d2 = (int) (Math.random() * 6) + 1;
        int suma = d1 + d2;

        Tirito tiro = new Tirito();
        tiro.setDadoUno(d1);
        tiro.setDadoDos(d2);
        tiro.setSumaTotal(suma);
        tiro.setMesa(mesa);

        if (suma == 7 || suma == 11) {
            tiro.setGano(true);
            mesa.setEstatus("FINALIZADA");
            Participante p = mesa.getJugador();
            p.setCreditoActual(p.getCreditoActual() + (mesa.getMontoApuesta() * 2));
            pRepo.save(p);
        } else if (suma == 2 || suma == 3 || suma == 12) {
            tiro.setGano(false);
            mesa.setEstatus("FINALIZADA");
        } else {
            tiro.setGano(false);
        }

        mRepo.save(mesa);
        return tRepo.save(tiro);
    }

    public Mesadejuego finalizarPartidaManual(Long partidaId) {
        Mesadejuego mesa = mRepo.findById(partidaId).orElseThrow();
        mesa.setEstatus("FINALIZADA");
        return mRepo.save(mesa);
    }


    public Participante recargarSaldo(Long jugadorId, double monto) {
        Participante p = pRepo.findById(jugadorId).orElseThrow();
        p.setCreditoActual(p.getCreditoActual() + monto);
        return pRepo.save(p);
    }

    public List<Mesadejuego> obtenerHistorialPartidas(Long jugadorId) {
        return mRepo.findAll().stream()
                .filter(m -> m.getJugador().getId().equals(jugadorId))
                .collect(Collectors.toList());
    }
}