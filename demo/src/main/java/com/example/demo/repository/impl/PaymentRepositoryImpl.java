package com.example.demo.repository.impl;

import com.example.demo.model.Payment;
import com.example.demo.repository.BaseRepository;
import com.example.demo.repository.PaymentRepository;
import org.springframework.stereotype.Repository;

@Repository
public class PaymentRepositoryImpl extends BaseRepository<Payment> implements PaymentRepository {

    public PaymentRepositoryImpl(){
        super(Payment.class);
    }
}
