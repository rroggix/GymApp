package com.example.demo.model.dto;

import com.example.demo.model.enums.BookingStatus;
import org.antlr.v4.runtime.misc.NotNull;

public class BookingDto {

    private int id;
    private int userId;
    private BookingStatus bookingStatus;

    public BookingDto(int id, int userId, BookingStatus bookingStatus) {
        this.id = id;
        this.userId = userId;
        this.bookingStatus = bookingStatus;
    }

    @NotNull
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @NotNull
    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    @NotNull
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
