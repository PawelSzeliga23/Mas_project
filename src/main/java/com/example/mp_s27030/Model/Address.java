package com.example.mp_s27030.Model;

import java.io.Serializable;

/**
 * Address class represents a physical address.
 * It contains fields for city, postal code, street, house number and letter, and flat number.
 * It provides methods to validate and set these fields.
 */
public class Address implements Serializable {
    private String city;
    private String postalCode;
    private String street;
    private String houseNumberAndLetter;
    private Integer flatNumber;

    /**
     * Constructor for Address class.
     * Initializes the address with city, postal code, street, house number and letter, and flat number.
     *
     * @param city                 the city of the address
     * @param postalCode           the postal code of the address
     * @param street               the street of the address
     * @param houseNumberAndLetter the house number and letter of the address
     * @param flatNumber           the flat number of the address (can be null)
     */
    public Address(String city, String postalCode, String street, String houseNumberAndLetter, Integer flatNumber) {
        try {
            setStreet(street);
            setCity(city);
            setPostalCode(postalCode);
            setHouseNumberAndLetter(houseNumberAndLetter);
            setFlatNumber(flatNumber);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            throw e;
        }
    }

    /**
     * Returns the street name of the address.
     *
     * @return the street name as a String
     */
    public String getStreet() {
        return street;
    }

    /**
     * Sets the street name of the address.
     *
     * @param street the street name to set; must not be null or empty
     * @throws IllegalArgumentException if street is null or empty
     */
    public void setStreet(String street) {
        if (street == null || street.isBlank()) {
            throw new IllegalArgumentException("Street cannot be null or empty");
        }
        this.street = street;
    }

    /**
     * Returns the city of the address.
     *
     * @return the city as a String
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city of the address.
     *
     * @param city the city to set; must not be null or empty
     * @throws IllegalArgumentException if city is null or empty
     */
    public void setCity(String city) {
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("City cannot be null or empty");
        }
        this.city = city;
    }

    /**
     * Returns the postal code of the address.
     *
     * @return the postal code as a String
     */
    public String getPostalCode() {
        return postalCode;
    }

    /**
     * Sets the postal code of the address.
     *
     * @param postalCode the postal code to set; must not be null or empty and must match the pattern "dd-ddd"
     * @throws IllegalArgumentException if postalCode is null, empty, or invalid
     */
    public void setPostalCode(String postalCode) {
        if (postalCode == null || postalCode.isBlank()) {
            throw new IllegalArgumentException("Postal code cannot be null or empty");
        } else if (!postalCode.matches("\\d{2}-\\d{3}")) {
            throw new IllegalArgumentException("Postal code is not valid");
        }
        this.postalCode = postalCode;
    }

    /**
     * Returns the house number and letter of the address.
     *
     * @return the house number and letter as a String
     */
    public String getHouseNumberAndLetter() {
        return houseNumberAndLetter;
    }

    /**
     * Sets the house number and letter of the address.
     *
     * @param houseNumberAndLetter the house number and letter to set; must not be null or empty and must match the pattern "\d+[a-zA-Z]?"
     * @throws IllegalArgumentException if houseNumberAndLetter is null, empty, or invalid
     */
    public void setHouseNumberAndLetter(String houseNumberAndLetter) {
        if (houseNumberAndLetter == null || houseNumberAndLetter.isBlank()) {
            throw new IllegalArgumentException("House number and letter cannot be null or empty");
        } else if (!houseNumberAndLetter.matches("\\d+[a-zA-Z]?")) {
            throw new IllegalArgumentException("House number and letter is not valid");
        }
        this.houseNumberAndLetter = houseNumberAndLetter;
    }

    /**
     * Returns the flat number of the address.
     *
     * @return the flat number as an Integer, or null if not set
     */
    public Integer getFlatNumber() {
        return flatNumber;
    }

    /**
     * Sets the flat number of the address.
     *
     * @param flatNumber the flat number to set; must be greater than 0 if not null
     * @throws IllegalArgumentException if flatNumber is not null and less than or equal to 0
     */
    public void setFlatNumber(Integer flatNumber) {
        if (flatNumber != null && flatNumber <= 0) {
            throw new IllegalArgumentException("Flat number must be greater than 0");
        }
        this.flatNumber = flatNumber;
    }

    /**
     * Returns a string representation of the address.
     *
     * @return a formatted string containing city, postal code, street, house number and letter, and optionally flat number
     */
    @Override
    public String toString() {
        return "" + city +
                " " + postalCode +
                ", " + street +
                " " + houseNumberAndLetter +
                (flatNumber != null ? ", " + flatNumber : "");
    }
} 
