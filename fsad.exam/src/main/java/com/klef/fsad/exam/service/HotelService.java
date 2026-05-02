package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Hotel;
import com.klef.fsad.exam.repository.HotelRepository;

@Service
public class HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    public Hotel addHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    public Hotel updateHotel(int hotelid, Hotel newHotel) {
        Hotel hotel = hotelRepository.findById(hotelid).orElse(null);

        if (hotel != null) {
            hotel.setName(newHotel.getName());
            hotel.setDate(newHotel.getDate());
            hotel.setStatus(newHotel.getStatus());
            hotel.setLocation(newHotel.getLocation());
            hotel.setPrice(newHotel.getPrice());
            hotel.setRoomsAvailable(newHotel.getRoomsAvailable());
            hotel.setContactNumber(newHotel.getContactNumber());

            return hotelRepository.save(hotel);
        }

        return null;
    }
}