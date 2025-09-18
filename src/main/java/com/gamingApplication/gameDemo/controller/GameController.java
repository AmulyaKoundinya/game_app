package com.gamingApplication.gameDemo.controller;


import com.gamingApplication.gameDemo.model.Game;
import com.gamingApplication.gameDemo.services.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameController {

    @Autowired
    private GameService service;

    // Create game
    @PostMapping
    public ResponseEntity<Game> create(@RequestBody Game game) {
        return ResponseEntity.ok(service.create(game));
    }

    // Get all games
    @GetMapping
    public ResponseEntity<List<Game>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // Get game by ID
    @GetMapping("/{id}")
    public ResponseEntity<Game> findById(@PathVariable String id) {
        return ResponseEntity.ok(service.findById(id));
    }

    // ✅ Get game by name
    @GetMapping("/name/{name}")
    public ResponseEntity<Game> findByName(@PathVariable String name) {
        return ResponseEntity.ok(service.findByName(name));
    }

    // Update game
    @PutMapping("/{id}")
    public ResponseEntity<Game> update(@PathVariable String id, @RequestBody Game game) {
        return ResponseEntity.ok(service.update(id, game));
    }

    // Delete game
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
