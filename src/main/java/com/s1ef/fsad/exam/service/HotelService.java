package com.s1ef.fsad.exam.service;

import com.s1ef.fsad.exam.model.Hotel;
import com.s1ef.fsad.exam.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    /**
     * Add a new Hotel (POST operation)
     * Hotel ID must be provided manually in the request body
     */
    public Hotel addHotel(Hotel hotel) {
        if (hotel.getHotelId() == null || hotel.getHotelId().isEmpty()) {
            throw new IllegalArgumentException("Hotel ID must be provided manually and cannot be null or empty.");
        }
        if (hotelRepository.existsById(hotel.getHotelId())) {
            throw new IllegalArgumentException("Hotel with ID " + hotel.getHotelId() + " already exists.");
        }
        return hotelRepository.save(hotel);
    }

    /**
     * Update an existing Hotel (PUT operation)
     * Finds the hotel by ID and updates all provided fields
     */
    public Hotel updateHotel(String hotelId, Hotel updatedHotel) {
        Optional<Hotel> existingHotelOpt = hotelRepository.findById(hotelId);

        if (existingHotelOpt.isEmpty()) {
            throw new IllegalArgumentException("Hotel with ID " + hotelId + " not found.");
        }

        Hotel existingHotel = existingHotelOpt.get();

        // Update fields from the request body
        if (updatedHotel.getName() != null) {
            existingHotel.setName(updatedHotel.getName());
        }
        if (updatedHotel.getDate() != null) {
            existingHotel.setDate(updatedHotel.getDate());
        }
        if (updatedHotel.getStatus() != null) {
            existingHotel.setStatus(updatedHotel.getStatus());
        }
        if (updatedHotel.getLocation() != null) {
            existingHotel.setLocation(updatedHotel.getLocation());
        }
        if (updatedHotel.getRating() != null) {
            existingHotel.setRating(updatedHotel.getRating());
        }
        if (updatedHotel.getContactNumber() != null) {
            existingHotel.setContactNumber(updatedHotel.getContactNumber());
        }

        return hotelRepository.save(existingHotel);
    }
}
