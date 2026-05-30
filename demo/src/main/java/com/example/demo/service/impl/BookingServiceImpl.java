package com.example.demo.service.impl;

import com.example.demo.model.Booking;
import com.example.demo.model.enums.BookingStatus;
import com.example.demo.model.User;
import com.example.demo.model.dto.BookingDto;
import com.example.demo.repository.BookingRepository;
import com.example.demo.service.BookingService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private final BookingRepository bookingRepository;

    @Autowired
    private final ModelMapper modelMapper;

    public BookingServiceImpl(BookingRepository bookingRepository, ModelMapper modelMapper) {
        this.bookingRepository = bookingRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public BookingDto find(int id) {
        Optional<Booking> booking = bookingRepository.findById(id);
        return modelMapper.map(booking, BookingDto.class);
    }

    @Override
    public int create(int userId, BookingStatus bookingStatus) {
        User user = new User();
        user.setId(userId);
        Booking booking = new Booking(user, bookingStatus);
        return bookingRepository.save(booking).getId();
    }

    @Override
    public List<BookingDto> findAll() {
        return bookingRepository.findAll().stream().map((booking) -> modelMapper.map(booking, BookingDto.class)).toList();
    }

    @Override
    public void edit(int id, int userId, BookingStatus bookingStatus) {
        User user = new User();
        user.setId(userId);

        var booking = bookingRepository.findById(id).orElseThrow(() -> new RuntimeException("Booking not found"));
        booking.setId(id);
        booking.setUser(user);
        booking.setBookingStatus(bookingStatus);
    }

    @Override
    public void deleteById(int id) {
        bookingRepository.deleteById(id);
    }
}

