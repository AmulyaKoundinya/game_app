package com.gamingApplication.gameDemo.services;

import java.util.List;

import com.gamingApplication.gameDemo.model.Transaction;

public interface TransactionService {
    Transaction create(Transaction transaction);
    List<Transaction> findAll();
    Transaction findById(String id);
    void delete(String id);
}

