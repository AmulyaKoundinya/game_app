package com.gamingApplication.gameDemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gamingApplication.gameDemo.model.Collections;
import com.gamingApplication.gameDemo.repository.CollectionsRepository;

@RestController
@RequestMapping("/api/collections")
public class CollectionsController {

    @Autowired
    private CollectionsRepository collectionsRepository;

    @GetMapping
    public List<Collections> getAllCollections() {
        return collectionsRepository.findAll();
    }

    @PostMapping
    public Collections createCollection(@RequestBody Collections collections) {
        return collectionsRepository.save(collections);
    }

    @GetMapping("/{id}")
    public Collections getCollectionById(@PathVariable String id) {
        return collectionsRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Collections updateCollection(@PathVariable String id, @RequestBody Collections collections) {
        collections.setId(id);
        return collectionsRepository.save(collections);
    }

    @DeleteMapping("/{id}")
    public void deleteCollection(@PathVariable String id) {
        collectionsRepository.deleteById(id);
    }
}

