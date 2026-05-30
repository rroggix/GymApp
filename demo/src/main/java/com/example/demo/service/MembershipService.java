package com.example.demo.service;

import com.example.demo.model.Membership;
import com.example.demo.model.enums.MembershipStatus;
import com.example.demo.model.dto.MembershipDto;

import java.time.LocalDateTime;
import java.util.List;

public interface MembershipService {

    MembershipDto find(int id);

    int create(int userId, MembershipStatus membershipStatus, LocalDateTime startDate, LocalDateTime endTime, int paymentId);

    List<MembershipDto> findAll();

    void edit(int id, int userId, MembershipStatus membershipStatus, LocalDateTime startDate, LocalDateTime endTime, int paymentId);
}

