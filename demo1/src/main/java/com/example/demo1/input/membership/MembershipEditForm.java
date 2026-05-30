package com.example.demo1.input.membership;

import java.time.LocalDateTime;

public record MembershipEditForm (
        int id,
        String user,
        String membershipStatus,
        LocalDateTime startDate,
        LocalDateTime endDate,
        String payment
){
}
