package com.hotel.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ReservationRequest {

    private String guestName;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    private Long hotelId;
    private Long roomId;
}