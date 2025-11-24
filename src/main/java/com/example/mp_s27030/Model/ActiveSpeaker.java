package com.example.mp_s27030.Model;

import java.util.List;

/**
 * Represents an active speaker that includes an amplifier.
 * It extends the Speaker class and implements the IAmplifier interface.
 * This class contains properties for power supply type, Bluetooth capability, and an associated amplifier.
 */
public class ActiveSpeaker extends Speaker implements IAmplifier {
    private String powerSupplyType;
    private boolean hasBluetooth;
    private Amplifier amplifier;

    /**
     * Constructor for ActiveSpeaker class.
     * Initializes the active speaker with item ID, price, name, producer, serial number, status, quantity,
     * nominal power, impedance, frequency response, sensitivity, design, power supply type, Bluetooth capability,
     * and an associated amplifier.
     *
     * @param itemID            the unique identifier for the item
     * @param price             the price of the active speaker
     * @param name              the name of the active speaker
     * @param producer          the producer of the active speaker
     * @param serialNumber      the serial number of the active speaker
     * @param status            the status of the active speaker
     * @param quantity          the quantity of the active speaker
     * @param nominalPower      the nominal power of the active speaker
     * @param impedance         the impedance of the active speaker
     * @param frequencyResponse the frequency response of the active speaker
     * @param sensitivity       the sensitivity of the active speaker
     * @param design            the design of the active speaker
     * @param powerSupplyType   the type of power supply for the active speaker
     * @param hasBluetooth      whether the active speaker has Bluetooth capability
     * @param amplifier         an associated amplifier for the active speaker
     */
    public ActiveSpeaker(Integer itemID, Float price, String name, String producer, String serialNumber, ItemStatus status, Integer quantity, Integer nominalPower, Integer impedance, String frequencyResponse, Integer sensitivity, Design design, String powerSupplyType, boolean hasBluetooth, Amplifier amplifier) {
        super(itemID, price, name, producer, serialNumber, status, quantity, nominalPower, impedance, frequencyResponse, sensitivity, design);
        this.powerSupplyType = powerSupplyType;
        this.hasBluetooth = hasBluetooth;
        this.amplifier = amplifier;
    }

    /**
     * Returns the type of power supply used by the active speaker.
     *
     * @return a {@code String} representing the power supply type.
     */
    public String getPowerSupplyType() {
        return powerSupplyType;
    }

    /**
     * Sets the type of power supply for the active speaker.
     *
     * @param powerSupplyType the type of power supply to set; must not be null or empty
     * @throws IllegalArgumentException if powerSupplyType is null or empty
     */
    public void setPowerSupplyType(String powerSupplyType) {
        if (powerSupplyType == null || powerSupplyType.isBlank()) {
            throw new IllegalArgumentException("Power supply type cannot be empty");
        }
        this.powerSupplyType = powerSupplyType;
    }

    /**
     * Returns whether the active speaker has Bluetooth capability.
     *
     * @return {@code true} if the active speaker has Bluetooth, {@code false} otherwise.
     */
    public boolean isHasBluetooth() {
        return hasBluetooth;
    }

    /**
     * Sets whether the active speaker has Bluetooth capability.
     *
     * @param hasBluetooth {@code true} if the active speaker should have Bluetooth, {@code false} otherwise.
     */
    public void setHasBluetooth(boolean hasBluetooth) {
        this.hasBluetooth = hasBluetooth;
    }

    /**
     * Returns the amplifier associated with the active speaker.
     *
     * @return the amplifier object, or null if not set
     */
    public Amplifier getAmplifier() {
        return amplifier;
    }

    /**
     * Sets the amplifier for the active speaker.
     * If the amplifier is null, it throws an IllegalArgumentException.
     *
     * @param amplifier the amplifier to set; must not be null
     * @throws IllegalArgumentException if the amplifier is null
     */
    public void setAmplifier(Amplifier amplifier) {
        if (amplifier == null) {
            throw new IllegalArgumentException("Amplifier cannot be null");
        }
        this.amplifier = amplifier;
    }

    /**
     * Returns the type of power supply used by the active speaker.
     *
     * @return a {@code String} representing the power supply type.
     */
    @Override
    public Integer getPowerOutput() {
        return amplifier != null ? amplifier.getPowerOutput() : null;
    }

    /**
     * Returns the input types supported by the amplifier.
     *
     * @return a list of input types as {@code String}, or null if no amplifier is set
     */
    @Override
    public List<String> getInputTypes() {
        return amplifier != null ? amplifier.getInputTypes() : null;
    }

    /**
     * Returns a string representation of the active speaker.
     * It includes the properties of the active speaker along with the amplifier details.
     *
     * @return a string representation of the active speaker
     */
    @Override
    public String toString() {
        return super.toString() + "\nActiveSpeaker Details:\n" +
                "\tPower Supply Type: " + powerSupplyType + "\n" +
                "\tHas Bluetooth: " + hasBluetooth + "\n" +
                "\tAmplifier: " + amplifier;
    }
}
