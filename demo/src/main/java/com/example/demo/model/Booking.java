package com.example.demo.model;

import com.example.demo.model.enums.BookingStatus;
import jakarta.persistence.*;


@Entity
@Table(name = "booking")
public class Booking {

    private int id;
    private User user;
    private BookingStatus bookingStatus;

    public Booking(int id, User user, BookingStatus bookingStatus) {
        this.id = id;
        this.user = user;
        this.bookingStatus = bookingStatus;
    }

    public Booking(User user, BookingStatus bookingStatus) {
        this.user = user;
        this.bookingStatus = bookingStatus;
    }

    public Booking(){}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userId", nullable = false)
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "bookingStatus", unique = true)
    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }
}
