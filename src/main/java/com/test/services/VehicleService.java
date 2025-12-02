package com.test.services;

import com.test.entities.VehicleEntity;
import com.test.repositories.Repository;

import java.util.List;
import java.util.Optional;


/**
 * The Service Layer for handling product-related business logic.
 * This class is completely decoupled from the data storage mechanism. It operates
 * exclusively on the Repository<ProductEntity> interface, which is provided to it
 * via its constructor (Dependency Injection).
 */
public class VehicleService {


    private Repository<VehicleEntity> vehicleRepository ;


    public VehicleService(Repository<VehicleEntity> vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public VehicleEntity saveVehicle(VehicleEntity entity) {
        return vehicleRepository.save(entity);
    }

    public List<VehicleEntity> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public Optional<VehicleEntity> getVehicleById(Long id) {
        return vehicleRepository.findById(id);
    }


    public void deleteVehicle(Long id) {
        vehicleRepository.deleteById(id);
    }
}