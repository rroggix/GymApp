package com.example.demo1.input.booking;

import org.apache.catalina.User;

public record BookingCreateForm(
        String user,
        String status
) {
}
