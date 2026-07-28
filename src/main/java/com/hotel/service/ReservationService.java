package com.hotel.service;

import com.hotel.dto.ReservationRequest;
import com.hotel.entity.Reservation;

import java.util.List;

public interface ReservationService {

    Reservation saveReservation(ReservationRequest request);

    List<Reservation> getAllReservations();

    Reservation getReservationById(Long id);

    Reservation updateReservation(Long id, Reservation reservation);

    void deleteReservation(Long id);
}