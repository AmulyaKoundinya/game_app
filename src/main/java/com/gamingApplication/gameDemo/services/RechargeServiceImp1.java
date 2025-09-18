package com.gamingApplication.gameDemo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gamingApplication.gameDemo.CustomExceptions.ResourceNotFoundException;
import com.gamingApplication.gameDemo.model.Recharge;
import com.gamingApplication.gameDemo.repository.RechargeRepository;

@Service
public class RechargeServiceImp1 implements RechargeService {

    @Autowired
    private RechargeRepository repository;

    @Override
    public Recharge create(Recharge recharge) {
        if (recharge.getAmount() < 100 || recharge.getAmount() > 2000) {
            throw new IllegalArgumentException("Recharge amount must be between 100 and 2000");
        }
        return repository.save(recharge);
    }

    @Override
    public List<Recharge> findAll() {
        return repository.findAll();
    }

    @Override
    public Recharge findById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recharge not found with id: " + id));
    }

    @Override
    public void delete(String id) {
        Recharge existing = findById(id);
        repository.delete(existing);
    }
}

