package com.test.entities;

import jakarta.persistence.Entity;

@Entity
public class MotorcycleEntity extends VehicleEntity {

    private boolean hasSideCar;

    public MotorcycleEntity() {};

    public MotorcycleEntity(String make, String model, int year, boolean hasSideCar) {
        super(make, model, year);
        this.hasSideCar = hasSideCar;
    }

    public boolean isHasSideCar() {
        return hasSideCar;
    }

    public void setHasSideCar(boolean hasSideCar) {
        this.hasSideCar = hasSideCar;
    }

    @Override
    public String toString() {
        return "Motorcycle{" +
                "make='" + getMake() + '\'' +
                ", model='" + getModel() + '\'' +
                ", year=" + getYear() + '\'' +
                ", has side car=" + this.hasSideCar +
                '}';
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

            System.out.println("Does it have side Car: ");
            String newHasSideCar = getInput(String.valueOf(isHasSideCar()));
            if (!newHasSideCar.isBlank()) setHasSideCar(Boolean.parseBoolean(newHasSideCar));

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
            System.out.println("Does it have side Car: ");
            setHasSideCar(getInput(isHasSideCar()));
        } catch (Exception e) {
            System.out.println("Enter valid type of each element on the list!");
        }
    }

}
