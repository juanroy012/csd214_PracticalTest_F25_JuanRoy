package com.test;

import com.test.entities.VehicleEntity;
import com.test.repositories.InMemoryVehicleRepository;
import com.test.repositories.MySQLVehicleRepository;
import com.test.repositories.Repository;
import com.test.services.VehicleService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Select the repository to use:");
        System.out.println("1. In-Memory (data is temporary, resets on restart)");
        System.out.println("2. MySQL (data is persistent)");
        System.out.print("Enter choice: ");

        String choice = scanner.nextLine();
        Repository<VehicleEntity> repository = null;

        switch (choice) {
            case "1":
                repository = new InMemoryVehicleRepository();
                System.out.println("Using In-Memory repository.");
                break;
            case "2":
                try {
                    repository = new MySQLVehicleRepository("test-db");
                    System.out.println("Using MySQL repository.");
                } catch (Exception e) {
                    System.out.println("Error connecting to MySQL database: " + e.getMessage());
                    System.out.println("Please ensure the database is running and configured correctly in persistence.xml.");
                    return; // Exit if DB connection fails
                }
                break;
            default:
                System.out.println("Invalid choice. Exiting application.");
                return;
        }

        try {
            // 1. Create the service with the selected repository
            VehicleService vehicleService = new VehicleService(repository);

            // 2. Create the App, injecting the service
            App app = new App(System.in, System.out, vehicleService);

            // 3. Run the application
            app.run();

        } finally {
            // 5. When the app is finished, close the repository resources
            if (repository != null) {
                repository.close();
                System.out.println("\nRepository resources have been released. Application terminated.");
            }
        }
    }
}