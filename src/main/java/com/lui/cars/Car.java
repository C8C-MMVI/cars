package com.lui.cars.model;

public class Car {
    private int carID;                 // Auto-incremented (you can manage this elsewhere)
    private String licensePlateNumber;
    private String make;               // e.g., Toyota, Ford
    private String model;              // e.g., Corolla, Mustang
    private int year;                  // e.g., 2021
    private String color;
    private String bodyType;           // Sedan, SUV, Hatchback
    private String engineType;         // Gasoline, Diesel, Electric, Hybrid
    private String transmission;       // Automatic, Manual

    // No-arg constructor
    public Car() {
    }

    // Full constructor
    public Car(int carID, String licensePlateNumber, String make, String model, int year,
               String color, String bodyType, String engineType, String transmission) {
        this.carID = carID;
        this.licensePlateNumber = licensePlateNumber;
        this.make = make;
        this.model = model;
        this.year = year;
        this.color = color;
        this.bodyType = bodyType;
        this.engineType = engineType;
        this.transmission = transmission;
    }

    // Constructor without carID (for new cars before ID assigned)
    public Car(String licensePlateNumber, String make, String model, int year,
               String color, String bodyType, String engineType, String transmission) {
        this.licensePlateNumber = licensePlateNumber;
        this.make = make;
        this.model = model;
        this.year = year;
        this.color = color;
        this.bodyType = bodyType;
        this.engineType = engineType;
        this.transmission = transmission;
    }

    // Getters and Setters

    public int getCarID() {
        return carID;
    }

    public void setCarID(int carID) {
        this.carID = carID;
    }

    public String getLicensePlateNumber() {
        return licensePlateNumber;
    }

    public void setLicensePlateNumber(String licensePlateNumber) {
        this.licensePlateNumber = licensePlateNumber;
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

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getBodyType() {
        return bodyType;
    }

    public void setBodyType(String bodyType) {
        this.bodyType = bodyType;
    }

    public String getEngineType() {
        return engineType;
    }

    public void setEngineType(String engineType) {
        this.engineType = engineType;
    }

    public String getTransmission() {
        return transmission;
    }

    public void setTransmission(String transmission) {
        this.transmission = transmission;
    }

    @Override
    public String toString() {
        return "Car{" +
                "carID=" + carID +
                ", licensePlateNumber='" + licensePlateNumber + '\'' +
                ", make='" + make + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", color='" + color + '\'' +
                ", bodyType='" + bodyType + '\'' +
                ", engineType='" + engineType + '\'' +
                ", transmission='" + transmission + '\'' +
                '}';
    }
}
