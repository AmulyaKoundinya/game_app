package com.gamingApplication.gameDemo.services;

import java.util.List;

import com.gamingApplication.gameDemo.model.Member;

public interface MemberService {
    Member create(Member member);
    List<Member> findAll();
    Member findById(String id);
    Member update(String id, Member member);
    void delete(String id);
}

