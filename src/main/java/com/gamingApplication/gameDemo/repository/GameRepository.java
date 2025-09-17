package com.gamingApplication.gameDemo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.gamingApplication.gameDemo.model.Game;


public interface GameRepository extends MongoRepository<Game, String> {
}

