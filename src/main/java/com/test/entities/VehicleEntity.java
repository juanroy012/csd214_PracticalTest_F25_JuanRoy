package com.test.entities;

import com.test.pojos.Editable;
import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "vehicles") // Optional: specifies the table name in the database
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public abstract class VehicleEntity extends Editable implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false)
    private Long id;

    private String make;

    private String model;

    private int year;

    public VehicleEntity() {};

    public VehicleEntity(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "{" +
                "id=" + id +
                ", make='" + make + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof VehicleEntity that)) return false;
        return year == that.year && Objects.equals(id, that.id) && Objects.equals(make, that.make) && Objects.equals(model, that.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, make, model, year);
    }


    public abstract void edit();

    public abstract void initialize();
}


