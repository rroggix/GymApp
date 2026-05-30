package com.example.demo.repository.impl;

import com.example.demo.model.Booking;
import com.example.demo.repository.BaseRepository;
import com.example.demo.repository.BookingRepository;
import org.springframework.stereotype.Repository;

@Repository
public class BookingRepositoryImpl extends BaseRepository<Booking> implements BookingRepository {

    public BookingRepositoryImpl(){
        super(Booking.class);
    }
}
