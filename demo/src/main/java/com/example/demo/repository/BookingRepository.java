package com.example.demo.repository;

import com.example.demo.model.Booking;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository {

    Optional<Booking> findById(int id);
    Booking save(Booking booking);
    List<Booking> findAll();
    void deleteById(int id);
}
