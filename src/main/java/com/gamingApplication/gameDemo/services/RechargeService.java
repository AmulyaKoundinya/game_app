package com.gamingApplication.gameDemo.services;

import java.util.List;

import com.gamingApplication.gameDemo.model.Recharge;

public interface RechargeService {
    Recharge create(Recharge recharge);
    List<Recharge> findAll();
    Recharge findById(String id);
    void delete(String id);
}

