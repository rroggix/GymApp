package com.example.demo.model.dto;

import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDate;

public class PaymentDto {

    private int id;
    private double amount;
    private LocalDate date;

    public PaymentDto(int id, double amount, LocalDate date) {
        this.id = id;
        this.amount = amount;
        this.date = date;
    }

    @NotNull
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @NotNull
    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @NotNull
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
