package com.example.demo.repository;

import com.example.demo.model.Membership;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MembershipRepository {

    Optional<Membership> findById(int Id);
    Membership save(Membership membership);
    List<Membership> findAll();
}
