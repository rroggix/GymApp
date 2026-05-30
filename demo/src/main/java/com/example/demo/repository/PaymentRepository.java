package com.example.demo.repository;

import com.example.demo.model.Payment;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository {

    Optional<Payment> findById(int id);
    Payment save(Payment payment);
    List<Payment> findAll();
}
