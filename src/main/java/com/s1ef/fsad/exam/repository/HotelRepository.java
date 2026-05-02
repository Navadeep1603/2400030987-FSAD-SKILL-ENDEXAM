package com.s1ef.fsad.exam.repository;

import com.s1ef.fsad.exam.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, String> {
    // JpaRepository provides all CRUD operations out of the box
    // ID type is String because hotelId is manually provided as a String
}
