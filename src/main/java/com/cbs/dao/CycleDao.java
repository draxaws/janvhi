package com.cbs.dao;

import com.cbs.model.Cycle;

import java.util.List;
import java.util.Optional;

public interface CycleDao {
    void insert(Cycle cycle);
    Optional<Cycle> findById(String id);
    List<Cycle> findByOwner(String ownerId);
    List<Cycle> findAvailable();
    void update(Cycle cycle);
    void delete(String id);
    List<Cycle> search(String model, String location, String ownerEmailLike);
}
