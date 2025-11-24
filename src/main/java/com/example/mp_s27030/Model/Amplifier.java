package com.example.mp_s27030.Model;

import java.util.List;

/**
 * Amplifier class represents an amplifier item in the system.
 * It extends the Item class and implements the IAmplifier interface.
 * It contains properties for power output and input types, along with methods to manage its state.
 */
public class Amplifier extends Item implements IAmplifier {
    private Integer powerOutput;
    private List<String> inputTypes;

    /**
     * Constructor for Amplifier class.
     * Initializes the amplifier with item ID, price, name, producer, serial number, status, quantity,
     * power output, and input types.
     *
     * @param itemID       the unique identifier for the item
     * @param price        the price of the amplifier
     * @param name         the name of the amplifier
     * @param producer     the producer of the amplifier
     * @param serialNumber the serial number of the amplifier
     * @param status       the status of the amplifier
     * @param quantity     the quantity of the amplifier
     * @param powerOutput  the power output of the amplifier (must be a positive integer)
     * @param inputTypes   a list of input types for the amplifier (must not be null or empty)
     */
    public Amplifier(Integer itemID, Float price, String name, String producer, String serialNumber, ItemStatus status, Integer quantity, Integer powerOutput, List<String> inputTypes) {
        super(itemID, price, name, producer, serialNumber, status, quantity);
        try {
            setPowerOutput(powerOutput);
            setInputTypes(inputTypes);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            removeObjectFromExtension();
            throw e;
        }
    }

    /**
     * Returns the power output of the amplifier.
     *
     * @return the power output as an Integer
     */
    @Override
    public Integer getPowerOutput() {
        return powerOutput;
    }

    /**
     * Returns a list of input types for the amplifier.
     *
     * @return a List of input types as Strings
     */
    @Override
    public List<String> getInputTypes() {
        return inputTypes;
    }

    /**
     * Sets the power output for the amplifier.
     *
     * @param powerOutput the power output to set; must be a positive integer
     * @throws IllegalArgumentException if powerOutput is null or not positive
     */
    public void setPowerOutput(Integer powerOutput) {
        if (powerOutput == null || powerOutput <= 0) {
            throw new IllegalArgumentException("Power output must be a positive integer");
        }
        this.powerOutput = powerOutput;
    }

    /**
     * Sets the input types for the amplifier.
     *
     * @param inputTypes a list of input types to set; must not be null or empty
     * @throws IllegalArgumentException if inputTypes is null or empty
     */
    public void setInputTypes(List<String> inputTypes) {
        if (inputTypes == null || inputTypes.isEmpty()) {
            throw new IllegalArgumentException("Input types cannot be null or empty");
        }
        this.inputTypes = inputTypes;
    }

    /**
     * Returns a string representation of the amplifier.
     * This includes the item details along with power output and input types.
     *
     * @return a String representation of the amplifier
     */
    @Override
    public String toString() {
        return super.toString() + "\nAmplifier Details:\n" +
                "\tPower Output: " + powerOutput + "W\n" +
                "\tInput Types: " + String.join(", ", inputTypes);
    }
}
