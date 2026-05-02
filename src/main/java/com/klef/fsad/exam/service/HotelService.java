package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Hotel;
import com.klef.fsad.exam.repository.HotelRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public Hotel addHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    public Hotel updateHotel(Long hotelId, Hotel hotelDetails) {
        Hotel existingHotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new EntityNotFoundException("Hotel not found with id " + hotelId));

        existingHotel.setName(hotelDetails.getName());
        existingHotel.setDate(hotelDetails.getDate());
        existingHotel.setStatus(hotelDetails.getStatus());
        existingHotel.setAddress(hotelDetails.getAddress());
        return hotelRepository.save(existingHotel);
    }

    public Optional<Hotel> getHotel(Long hotelId) {
        return hotelRepository.findById(hotelId);
    }
}
