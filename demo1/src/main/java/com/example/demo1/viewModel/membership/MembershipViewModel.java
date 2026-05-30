package com.example.demo1.viewModel.membership;

import java.time.LocalDateTime;

public record MembershipViewModel(
        int id,
        String user,
        String membershipStatus,
        LocalDateTime startDate,
        LocalDateTime endDate,
        String payment
) {
}
