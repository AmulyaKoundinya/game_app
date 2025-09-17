package com.gamingApplication.gameDemo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;


import com.gamingApplication.gameDemo.model.Collections;


public interface CollectionsRepository extends MongoRepository<Collections, String> {
}

