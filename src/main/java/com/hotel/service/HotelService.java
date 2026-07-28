package com.hotel.service;

import com.hotel.entity.Hotel;
import java.util.List;

public interface HotelService {

    Hotel saveHotel(Hotel hotel);

    List<Hotel> getAllHotels();

    Hotel getHotelById(Long id);

    Hotel updateHotel(Long id, Hotel hotel);

    void deleteHotel(Long id);
}