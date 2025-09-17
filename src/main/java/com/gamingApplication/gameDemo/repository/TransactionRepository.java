package com.gamingApplication.gameDemo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.gamingApplication.gameDemo.model.Transaction;

public interface TransactionRepository extends MongoRepository<Transaction, String> {
}
