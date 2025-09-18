package com.gamingApplication.gameDemo.services;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gamingApplication.gameDemo.CustomExceptions.ResourceNotFoundException;
import com.gamingApplication.gameDemo.model.Member;
import com.gamingApplication.gameDemo.repository.MemberRepository;

@Service
public class MemberServiceImp1 implements MemberService {

    @Autowired
    private MemberRepository repository;

    @Override
    public Member create(Member member) {
        return repository.save(member);
    }

    @Override
    public List<Member> findAll() {
        return repository.findAll();
    }

    @Override
    public Member findById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with id: " + id));
    }

    @Override
    public Member update(String id, Member member) {
        Member existing = findById(id);
        existing.setName(member.getName());
        existing.setPhone(member.getPhone());
        existing.setBalance(member.getBalance());
        return repository.save(existing);
    }

    @Override
    public void delete(String id) {
        Member existing = findById(id);
        repository.delete(existing);
    }
}

