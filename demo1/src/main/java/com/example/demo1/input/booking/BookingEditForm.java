package com.example.demo1.input.booking;

import org.apache.catalina.User;

public record BookingEditForm(
        int id,
        String user,
        String status
) {
}
