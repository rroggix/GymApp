package com.example.demo.service.impl;

import com.example.demo.model.Payment;
import com.example.demo.model.dto.PaymentDto;
import com.example.demo.repository.PaymentRepository;
import com.example.demo.service.PaymentService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private final PaymentRepository paymentRepository;

    @Autowired
    private final ModelMapper modelMapper;

    public PaymentServiceImpl(PaymentRepository paymentRepository, ModelMapper modelMapper) {
        this.paymentRepository = paymentRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public PaymentDto find(int id) {
        Optional<Payment> payment = paymentRepository.findById(id);
        return modelMapper.map(payment, PaymentDto.class);
    }

    @Override
    public int create(double amount, LocalDate date) {
        Payment payment = new Payment(amount, date);
        return paymentRepository.save(payment).getId();
    }

    @Override
    public List<PaymentDto> findAll() {
        return paymentRepository.findAll().stream().map((payment) -> modelMapper.map(payment, PaymentDto.class)).toList();
    }

    @Override
    public void edit(int id, double amount, LocalDate date) {
        var payment = paymentRepository.findById(id).orElseThrow(() -> new RuntimeException("Payment not found"));
        payment.setId(id);
        payment.setAmount(amount);
        payment.setDate(date);
    }
}
