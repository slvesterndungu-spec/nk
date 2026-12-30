
package com.dealership;

public class Car {

    private int carId;
    private String brand;
    private String model;
    private int year;
    private String registrationNumber;
    private double price;
    private String status;

    public Car(int carId, String brand, String model,
               int year, String registrationNumber,
               double price, String status) {

        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.registrationNumber = registrationNumber;
        this.price = price;
        this.status = status;
    }

    public int getCarId() {
        return carId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public double getPrice() {
        return price;
    }

    public String getStatus() {
        return status;
    }
}
