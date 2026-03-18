package com.clubdeportivo2.servicioreservas.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.clubdeportivo2.servicioreservas.client.CanchaClient;

import com.clubdeportivo2.servicioreservas.model.Reserva;

import com.clubdeportivo2.servicioreservas.repository.ReservaRepository;
import feign.FeignException;
import java.util.List;

@Service
public class ReservaServicesImpl implements ReservaServices {

    private final ReservaRepository reservaRepository;
    private final CanchaClient canchaClient;

    @Autowired
    public ReservaServicesImpl(ReservaRepository reservaRepository, CanchaClient canchaClient) {
        this.reservaRepository = reservaRepository;
        this.canchaClient = canchaClient;
    }

    
    @Override
    public List<Reserva> listarReservas() {
        return reservaRepository.findAll();
    }

    
    @Override
    public Reserva crearReserva(Reserva reserva) {
        if (reserva.getCanchaId() == null) {
            throw new IllegalArgumentException("El campo canchaId es obligatorio.");
        }

        try {
            canchaClient.obtenerCanchaPorId(reserva.getCanchaId());
        } catch (FeignException.NotFound ex) {
            throw new IllegalArgumentException("La cancha con id " + reserva.getCanchaId() + " no existe.");
        }

        return reservaRepository.save(reserva);
    }

   

    @Override
    public List<Reserva> buscarReservasPorCancha(Long canchaId) {
        return reservaRepository.findByCanchaId(canchaId);
    }

    

}
