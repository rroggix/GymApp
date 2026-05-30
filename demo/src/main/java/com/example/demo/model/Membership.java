package com.example.demo.model;

import com.example.demo.model.enums.MembershipStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "membership")
public class Membership {

    private int id;
    private User user;
    private MembershipStatus membershipStatus;
    private LocalDateTime startDate;
    private LocalDateTime endTime;
    private Payment payment;

    public Membership(int id, User user, MembershipStatus membershipStatus, LocalDateTime startDate, LocalDateTime endTime, Payment payment) {
        this.id = id;
        this.user = user;
        this.membershipStatus = membershipStatus;
        this.startDate = startDate;
        this.endTime = endTime;
        this.payment = payment;
    }

    public Membership(User user, MembershipStatus membershipStatus, LocalDateTime startDate, LocalDateTime endTime, Payment payment) {
        this.user = user;
        this.membershipStatus = membershipStatus;
        this.startDate = startDate;
        this.endTime = endTime;
        this.payment = payment;
    }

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
    @Column(name = "membershipStatus", unique = true)
    public MembershipStatus getMembershipStatus() {
        return membershipStatus;
    }

    public void setMembershipStatus(MembershipStatus membershipStatus) {
        this.membershipStatus = membershipStatus;
    }

    @Column(name = "startDate", nullable = false)
    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    @Column(name = "endTime", nullable = false)
    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payment", nullable = false)
    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }
}
