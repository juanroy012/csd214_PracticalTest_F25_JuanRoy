package com.test;

import com.test.entities.CarEntity;
import com.test.entities.MotorcycleEntity;
import com.test.entities.VehicleEntity;
import com.test.services.VehicleService;
import jakarta.persistence.*;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.*;

public class App {
    EntityManagerFactory emf;

    private static final String menu = """
            ***********************
             1. Add Items
             2. Edit Items
             3. Delete Items
             4. List Items
            99. Quit
            ***********************
            Enter choice:\s""";

    private static final String add = """
            ***********************
             1. Add Car
             2. Add Motorcycle
            99. Back
            ***********************
            Enter choice:\s""";


    public static Scanner input;
    public final PrintStream out;
    public final VehicleService vehicleService;


    public App(InputStream in, PrintStream out, VehicleService vehicleService) {
        this.input = new Scanner(in);
        this.out = out;
        this.vehicleService = vehicleService;
    }

    // Methods

    public void run(){

        boolean quit = false;
        while (!quit) {
            try {
                System.out.println(menu);
                int choice = Integer.parseInt(input.nextLine());
                switch (choice) {
                    case 1:
                        addVehicle();
                        break;
                    case 2:
                        editVehicle();
                        break;
                    case 3:
                        deleteVehicle();
                        break;
                    case 4:
                        listAny();
                        break;
                    case 99:
                        quit = true;
                        System.out.println("***********************");
                        System.out.println("99. Quit");
                        System.out.println("Exiting application. Goodbye!");
                        break;
                    default:
                        System.out.println("Wrong entry, try again...");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Wrong entry, try again...");
            } catch (Exception e) {
                System.out.println("Enter only numbers on the list!");
            }
        }
    }

    public void editVehicle(){
        listAny(); // Show the user the items they can edit
        out.print("\nEnter the ID of the vehicle to edit: ");
        String idStr = input.nextLine();
        long id;

        try {
            id = Long.parseLong(idStr);
        } catch (NumberFormatException e) {
            out.println("Invalid ID format. Please enter a number.");
            return;
        }

        Optional<VehicleEntity> vehicleOpt = vehicleService.getVehicleById(id);

        if (vehicleOpt.isPresent()) {
            VehicleEntity vehicleToEdit = vehicleOpt.get();

            // Delegate the editing process to the object itself
            vehicleToEdit.edit();

            // Save the updated object back to the repository
            vehicleService.saveVehicle(vehicleToEdit);
            out.println("Vehicle with ID " + id + " updated successfully.");
        } else {
            out.println("Vehicle with ID " + id + " not found.");
        }
    }

    public void deleteVehicle(){
        listAny(); // Show the user the items they can edit
        out.print("\nEnter the ID of the vehicle to delete: ");
        String idStr = input.nextLine();
        long id;

        try {
            id = Long.parseLong(idStr);
        } catch (NumberFormatException e) {
            out.println("Invalid ID format. Please enter a number.");
            return;
        }

        Optional<VehicleEntity> vehicleOpt = vehicleService.getVehicleById(id);

        if (vehicleOpt.isPresent()) {
            vehicleService.deleteVehicle(id);
            out.println("Vehicle with ID " + id + " deleted successfully.");
        } else {
            out.println("Vehicle with ID " + id + " not found.");
        }
    }

    public void listAny(){
        out.println("\n--- All Items in Inventory ---");
        List<VehicleEntity> vehicles = vehicleService.getAllVehicles();

        if (vehicles.isEmpty()) {
            out.println("No vehicles found.");
        } else {
            for (VehicleEntity vehicle : vehicles) {
                switch (vehicle) {
                    case CarEntity car ->
                            out.printf("ID: %d | Type: Car   | Make: %s | Model: %s | Year: %d | Number of doors: %d%n",
                                    car.getId(), car.getMake(), car.getModel(), car.getYear(), car.getNumDoors());
                    case MotorcycleEntity motorcycle ->
                            out.printf("ID: %d | Type: Car   | Make: %s | Model: %s | Year: %d | Has Side Car: %b%n",
                                    motorcycle.getId(), motorcycle.getMake(), motorcycle.getModel(), motorcycle.getYear(), motorcycle.isHasSideCar());
                    default ->
                        // Fallback for any other product types
                            out.println(vehicle.toString());
                }
            }
        }
        out.println("------------------------------");
    }


    public void addVehicle() {
        try {
            System.out.println(add);
            int choice = Integer.parseInt(input.nextLine());
            switch (choice) {
                case 1 -> {
                    CarEntity car = new CarEntity();
                    car.initialize();
                    if (!car.toString().contains("null")) {
                        VehicleEntity savedCar = vehicleService.saveVehicle(car);
                        out.println("Car added successfully with ID: " + savedCar.getId());
                    } else {
                        System.out.println("Adding vehicle failed");
                    }
                }
                case 2 -> {
                    MotorcycleEntity motorcycle = new MotorcycleEntity();
                    motorcycle.initialize();
                    if (!motorcycle.toString().contains("null")) {
                        VehicleEntity savedMotorcycle = vehicleService.saveVehicle(motorcycle);
                        out.println("Comic Book added successfully with ID: " + savedMotorcycle.getId());
                    } else {
                        System.out.println("Adding item failed");
                    }
                }
                case 99 -> {
                    return;
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Wrong entry, try again...");
        } catch (Exception e) {
            System.out.println("Adding item failed!");
        }
    }
}
