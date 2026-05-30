package com.example.demo.service;

import com.example.demo.model.enums.BookingStatus;
import com.example.demo.model.dto.BookingDto;

import java.util.List;

public interface BookingService {

    BookingDto find(int id);

    int create(int userId, BookingStatus bookingStatus);

    List<BookingDto> findAll();

    void edit(int id, int userId, BookingStatus bookingStatus);

    void deleteById(int id);
}
