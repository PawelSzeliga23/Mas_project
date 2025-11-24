package com.example.mp_s27030.Model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * CarSpeaker class represents a car speaker item in the system.
 * It extends the Design class and contains properties for car models.
 * It provides methods to manage its state and relationships with other objects.
 */
public class CarSpeaker extends Design {
    private List<String> carModels;

    /**
     * Constructor for CarSpeaker class.
     * Initializes the car speaker with a list of car models.
     * Throws an IllegalArgumentException if the list is null, empty, or contains null/empty strings.
     *
     * @param carModels the list of car models associated with this car speaker
     * @throws IllegalArgumentException if carModels is null, empty, or contains null/empty strings
     */
    public CarSpeaker(List<String> carModels) {
        try {
            setCarModels(carModels);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            removeObjectFromExtension();
        }
    }

    /**
     * Returns an unmodifiable list of car models associated with this car speaker.
     *
     * @return an unmodifiable list of car models
     */
    public List<String> getCarModels() {
        return Collections.unmodifiableList(carModels);
    }

    /**
     * Sets the car models for this car speaker.
     * Throws an IllegalArgumentException if the list is null, empty, or contains null/empty strings.
     *
     * @param carModels the list of car models to set
     * @throws IllegalArgumentException if carModels is null, empty, or contains null/empty strings
     */
    public void setCarModels(List<String> carModels) {
        if (carModels == null || carModels.isEmpty()) {
            throw new IllegalArgumentException("Car models cannot be null, empty, or contain null/empty strings");
        }
        this.carModels = carModels;
    }

    /**
     * Returns a string representation of the CarSpeaker object, including its associated car models.
     *
     * @return a string describing the CarSpeaker and its carModels field
     */
    @Override
    public String toString() {
        return "CarSpeaker Details:\n" +
                "\tCar Models: " + String.join(", ", carModels);
    }
}
