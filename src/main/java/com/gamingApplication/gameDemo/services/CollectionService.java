package com.gamingApplication.gameDemo.services;

import com.gamingApplication.gameDemo.model.Collections;
import java.util.List;

public interface CollectionService {

    Collections create(Collections collection);

    List<Collections> findAll();

    Collections findById(String id);

    Collections update(String id, Collections collection);

    void delete(String id);
}
