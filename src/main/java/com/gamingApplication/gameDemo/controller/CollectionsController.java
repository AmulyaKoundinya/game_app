package com.gamingApplication.gameDemo.controller;


import com.gamingApplication.gameDemo.model.Collections;
import com.gamingApplication.gameDemo.services.CollectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/collections")
public class CollectionsController {

    @Autowired
    private CollectionService service;

    // Create new collection
    @PostMapping
    public ResponseEntity<Collections> create(@RequestBody Collections collection) {
        Collections savedCollection = service.create(collection);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCollection);
    }

    // Get all collections
    @GetMapping
    public ResponseEntity<List<Collections>> findAll() {
        List<Collections> collections = service.findAll();
        return ResponseEntity.ok(collections);
    }

    // Get collection by ID
    @GetMapping("/{id}")
    public ResponseEntity<Collections> findById(@PathVariable String id) {
        Collections collection = service.findById(id);
        return ResponseEntity.ok(collection);
    }

    // Update collection by ID
    @PutMapping("/{id}")
    public ResponseEntity<Collections> update(@PathVariable String id, @RequestBody Collections collection) {
        Collections updated = service.update(id, collection);
        return ResponseEntity.ok(updated);
    }

    // Delete collection by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
