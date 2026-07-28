package com.hotel.service;

import com.hotel.dto.ReservationRequest;
import com.hotel.entity.Hotel;
import com.hotel.entity.Reservation;
import com.hotel.entity.Room;
import com.hotel.repository.HotelRepository;
import com.hotel.repository.ReservationRepository;
import com.hotel.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationServiceImpl implements ReservationService {

    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    @Override
    public Reservation saveReservation(ReservationRequest request) {

        Hotel hotel = hotelRepository.findById(request.getHotelId())
                .orElseThrow(() -> new RuntimeException("Hotel not found"));

        Room room = roomRepository.findById(request.getRoomId())
                .orElseThrow(() -> new RuntimeException("Room not found"));

        Reservation reservation = new Reservation();

        reservation.setGuestName(request.getGuestName());
        reservation.setCheckInDate(request.getCheckInDate());
        reservation.setCheckOutDate(request.getCheckOutDate());
        reservation.setHotel(hotel);
        reservation.setRoom(room);

        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id).orElse(null);
    }

    @Override
    public Reservation updateReservation(Long id, Reservation reservation) {

        Reservation existingReservation =
                reservationRepository.findById(id).orElse(null);

        if (existingReservation != null) {
            existingReservation.setGuestName(reservation.getGuestName());
            existingReservation.setCheckInDate(reservation.getCheckInDate());
            existingReservation.setCheckOutDate(reservation.getCheckOutDate());
            existingReservation.setHotel(reservation.getHotel());
            existingReservation.setRoom(reservation.getRoom());

            return reservationRepository.save(existingReservation);
        }

        return null;
    }

    @Override
    public void deleteReservation(Long id) {
        reservationRepository.deleteById(id);
    }
}