package com.example.demo.model.dto;

import com.example.demo.model.enums.MembershipStatus;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDateTime;

public class MembershipDto {
    private int id;
    private int userId;
    private MembershipStatus membershipStatus;
    private LocalDateTime startDate;
    private LocalDateTime endTime;
    private int paymentId;

    public MembershipDto(int id, int userId, MembershipStatus membershipStatus, LocalDateTime startDate, LocalDateTime endTime, int paymentId) {
        this.id = id;
        this.userId = userId;
        this.membershipStatus = membershipStatus;
        this.startDate = startDate;
        this.endTime = endTime;
        this.paymentId = paymentId;
    }

    @NotNull
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @NotNull
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    @NotNull
    public MembershipStatus getMembershipStatus() {
        return membershipStatus;
    }

    public void setMembershipStatus(MembershipStatus membershipStatus) {
        this.membershipStatus = membershipStatus;
    }

    @NotNull
    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    @NotNull
    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    @NotNull
    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }
}
