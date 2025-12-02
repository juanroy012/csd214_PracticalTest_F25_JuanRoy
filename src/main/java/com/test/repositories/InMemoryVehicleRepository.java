package com.test.repositories;

import com.test.entities.VehicleEntity;

import java.util.*;

public class InMemoryVehicleRepository implements Repository<VehicleEntity> {

    private final Map<Long, VehicleEntity> vehicles = new HashMap<>();
    private Long nextId = 1L;


    @Override
    public Optional<VehicleEntity> findById(Long id) {
        // The .ofNullable() factory method conveniently handles cases where the product might not exist.
        return Optional.ofNullable(vehicles.get(id));
    }


    @Override
    public List<VehicleEntity> findAll() {
        return new ArrayList<>(vehicles.values());
    }


    @Override
    public VehicleEntity save(VehicleEntity entity) {
        if (entity.getId() == null || entity.getId() == 0L) {
            // This is a new entity, so we generate and set its ID.
            entity.setId(nextId++);
        }
        // Add the new or updated entity to our map.
        vehicles.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public void deleteById(Long id) {
        vehicles.remove(id);
    }

    /**
     * Helper method for tests to clear all data from the repository.
     */
    public void clear() {
        vehicles.clear();
        nextId = 1L;
    }
}
