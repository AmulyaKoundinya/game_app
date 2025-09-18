package com.gamingApplication.gameDemo.services;

import com.gamingApplication.gameDemo.model.Game;
import java.util.List;

public interface GameService {
    Game create(Game game);
    List<Game> findAll();
    Game findById(String id);
    Game findByName(String name);  // ✅ new method
    Game update(String id, Game game);
    void delete(String id);
}

