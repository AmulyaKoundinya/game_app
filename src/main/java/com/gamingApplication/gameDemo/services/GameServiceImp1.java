package com.gamingApplication.gameDemo.services;

import com.gamingApplication.gameDemo.model.Game;
import com.gamingApplication.gameDemo.repository.GameRepository;
import com.gamingApplication.gameDemo.CustomExceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameServiceImp1 implements GameService {

    @Autowired
    private GameRepository repository;

    @Override
    public Game create(Game game) {
        return repository.save(game);
    }

    @Override
    public List<Game> findAll() {
        return repository.findAll();
    }

    @Override
    public Game findById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Game not found with id: " + id));
    }

    @Override
    public Game findByName(String name) {
        return repository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Game not found with name: " + name));
    }

    @Override
    public Game update(String id, Game game) {
        Game existing = findById(id);
        existing.setName(game.getName());
        existing.setPrice(game.getPrice());
        existing.setDescription(game.getDescription());
        existing.setDuration(game.getDuration());
        existing.setStatus(game.getStatus());
        return repository.save(existing);
    }

    @Override
    public void delete(String id) {
        Game existing = findById(id);
        repository.delete(existing);
    }
}


