package com.example.demo.service.impl;

import com.example.demo.model.Membership;
import com.example.demo.model.enums.BookingStatus;
import com.example.demo.model.enums.MembershipStatus;
import com.example.demo.model.Payment;
import com.example.demo.model.User;
import com.example.demo.model.dto.MembershipDto;
import com.example.demo.repository.MembershipRepository;
import com.example.demo.service.MembershipService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MembershipServiceImpl implements MembershipService {

    @Autowired
    private final MembershipRepository membershipRepository;

    @Autowired
    private final ModelMapper modelMapper;

    public MembershipServiceImpl(MembershipRepository membershipRepository, ModelMapper modelMapper) {
        this.membershipRepository = membershipRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public MembershipDto find(int id) {
        Optional<Membership> membership = membershipRepository.findById(id);
        return modelMapper.map(membership, MembershipDto.class);
    }

    @Override
    public int create(int userId, MembershipStatus membershipStatus, LocalDateTime startDate, LocalDateTime endTime, int paymentId) {
        User user = new User();
        user.setId(userId);
        Payment payment = new Payment();
        payment.setId(paymentId);
        Membership membership = new Membership(user, membershipStatus, startDate, endTime, payment);
        return membershipRepository.save(membership).getId();
    }

    @Override
    public List<MembershipDto> findAll() {
        return membershipRepository.findAll().stream().map((membership) -> modelMapper.map(membership, MembershipDto.class)).toList();
    }

    @Override
    public void edit(int id, int userId, MembershipStatus membershipStatus, LocalDateTime startDate, LocalDateTime endTime, int paymentId) {
        Payment payment = new Payment();
        payment.setId(id);

        User user = new User();
        user.setId(userId);

        var membership = membershipRepository.findById(id).orElseThrow(()-> new RuntimeException("Membership not found"));
        membership.setId(id);
        membership.setUser(user);
        membership.setMembershipStatus(membershipStatus);
        membership.setStartDate(startDate);
        membership.setEndTime(endTime);
        membership.setPayment(payment);
    }
}
