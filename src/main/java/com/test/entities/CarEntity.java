package com.test.entities;

import jakarta.persistence.Entity;

import java.util.Objects;

@Entity

public class CarEntity extends VehicleEntity {

    private int numDoors;

    public CarEntity() {};

    public CarEntity(String make, String model, int year, int numDoors) {
        super(make, model, year);
        this.numDoors = numDoors;
    }

    public int getNumDoors() {
        return numDoors;
    }

    public void setNumDoors(int numDoors) {
        this.numDoors = numDoors;
    }

    @Override
    public String toString() {
        return "CarEntity{" +
                "make='" + getMake() + '\'' +
                ", model='" + getModel() + '\'' +
                ", year=" + getYear() + '\'' +
                ", number of doors=" + this.numDoors +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof CarEntity carEntity)) return false;
        if (!super.equals(o)) return false;
        return numDoors == carEntity.numDoors;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numDoors);
    }

    @Override
    public void edit() {
        try {
            System.out.println("Enter Make: ");
            String newMake = getInput(getMake());
            if (!newMake.isBlank()) setMake(newMake);

            System.out.println("Enter Model:");
            String newModel = getInput(getModel());
            if (!newModel.isBlank()) { setModel(newModel); }

            System.out.println("Enter Year: ");
            String newYear = getInput(String.valueOf(getYear()));
            if(!newYear.isBlank()) { setYear(Integer.parseInt(newYear)); }

            System.out.println("Enter Number of Doors: ");
            String newNumDoors = getInput(String.valueOf(getNumDoors()));
            if (!newNumDoors.isBlank()) setNumDoors(Integer.parseInt(newNumDoors));

        } catch (Exception e) {
            System.out.println("Enter valid type of each element on the list!");
        }
    }

    @Override
    public void initialize() {
        try {
            System.out.println("Enter Make:");
            setMake(getInput(getMake()));
            System.out.println("Enter Model: ");
            setModel(getInput(getModel()));
            System.out.println("Enter Year: ");
            setYear(getInput(getYear()));
            System.out.println("Enter Number of Doors: ");
            setNumDoors(getInput(getNumDoors()));
        } catch (Exception e) {
            System.out.println("Enter valid type of each element on the list!");
        }
    }
}
