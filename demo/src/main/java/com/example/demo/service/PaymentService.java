package com.example.demo.service;

import com.example.demo.model.dto.PaymentDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface PaymentService {

    PaymentDto find(int id);

    int create(double amount, LocalDate date);

    List<PaymentDto> findAll();

    void edit(int id, double amount, LocalDate date);
}
