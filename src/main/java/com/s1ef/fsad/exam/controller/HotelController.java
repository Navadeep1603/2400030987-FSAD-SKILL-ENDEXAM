package com.s1ef.fsad.exam.controller;

import com.s1ef.fsad.exam.model.Hotel;
import com.s1ef.fsad.exam.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

    @Autowired
    private HotelService hotelService;

    /**
     * POST - Add a new Hotel
     * URL: POST http://localhost:8080/api/hotels
     * Body: JSON with hotelId (mandatory), name, date, status, location, rating, contactNumber
     */
    @PostMapping
    public ResponseEntity<?> addHotel(@RequestBody Hotel hotel) {
        try {
            Hotel savedHotel = hotelService.addHotel(hotel);
            return new ResponseEntity<>(savedHotel, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>("Error adding hotel: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * PUT - Update an existing Hotel
     * URL: PUT http://localhost:8080/api/hotels/{hotelId}
     * Body: JSON with fields to update (hotelId from path variable)
     */
    @PutMapping("/{hotelId}")
    public ResponseEntity<?> updateHotel(@PathVariable String hotelId,
                                          @RequestBody Hotel hotel) {
        try {
            Hotel updatedHotel = hotelService.updateHotel(hotelId, hotel);
            return new ResponseEntity<>(updatedHotel, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>("Error updating hotel: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
