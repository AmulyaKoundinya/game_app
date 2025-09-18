package com.gamingApplication.gameDemo.services;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gamingApplication.gameDemo.CustomExceptions.ResourceNotFoundException;
import com.gamingApplication.gameDemo.model.Transaction;
import com.gamingApplication.gameDemo.repository.TransactionRepository;

@Service
public class TransactionServiceImp1 implements TransactionService {

    @Autowired
    private TransactionRepository repository;

    @Override
    public Transaction create(Transaction transaction) {
        return repository.save(transaction);
    }

    @Override
    public List<Transaction> findAll() {
        return repository.findAll();
    }

    @Override
    public Transaction findById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found with id: " + id));
    }

    @Override
    public void delete(String id) {
        Transaction existing = findById(id);
        repository.delete(existing);
    }
}
