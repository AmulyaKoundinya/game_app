package com.gamingApplication.gameDemo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.gamingApplication.gameDemo.model.Recharge;

public interface RechargeRepository extends MongoRepository<Recharge, String> {
}

