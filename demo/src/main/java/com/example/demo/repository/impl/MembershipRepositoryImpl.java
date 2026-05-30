package com.example.demo.repository.impl;

import com.example.demo.model.Membership;
import com.example.demo.repository.BaseRepository;
import com.example.demo.repository.MembershipRepository;
import org.springframework.stereotype.Repository;

@Repository
public class MembershipRepositoryImpl extends BaseRepository<Membership> implements MembershipRepository {

    public MembershipRepositoryImpl() {
        super(Membership.class);
    }
}
