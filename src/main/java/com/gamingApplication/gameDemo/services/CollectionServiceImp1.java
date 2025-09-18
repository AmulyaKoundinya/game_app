package com.gamingApplication.gameDemo.services;

import com.gamingApplication.gameDemo.CustomExceptions.ResourceNotFoundException;
import com.gamingApplication.gameDemo.model.Collections;
import com.gamingApplication.gameDemo.repository.CollectionsRepository;
import com.gamingApplication.gameDemo.services.CollectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CollectionServiceImp1 implements CollectionService {

    @Autowired
    private CollectionsRepository repository;

    @Override
    public Collections create(Collections collection) {
        return repository.save(collection);
    }

    @Override
    public List<Collections> findAll() {
        return repository.findAll();
    }

    @Override
    public Collections findById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Collection not found with id: " + id));
    }

    @Override
    public Collections update(String id, Collections collection) {
        Collections existing = findById(id);
        existing.setDate(collection.getDate());
        existing.setTotalAmount(collection.getTotalAmount());
        return repository.save(existing);
    }

    @Override
    public void delete(String id) {
        Collections existing = findById(id);
        repository.delete(existing);
    }
}
