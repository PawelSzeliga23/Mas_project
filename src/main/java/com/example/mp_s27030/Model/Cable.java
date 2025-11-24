package com.example.mp_s27030.Model;

/**
 * Cable class represents a cable item in the system.
 * It extends the Item class and includes additional properties such as type, length, and material.
 * It provides methods to validate and set these properties.
 */
public class Cable extends Item {
    private String type;
    private Float length;
    private String material;

    /**
     * Constructor for Cable class.
     * Initializes the cable with item ID, price, name, producer, serial number, status, quantity,
     * type, length, and material.
     *
     * @param itemID       the unique identifier for the item
     * @param price        the price of the cable
     * @param name         the name of the cable
     * @param producer     the producer of the cable
     * @param serialNumber the serial number of the cable
     * @param status       the status of the cable
     * @param quantity     the quantity of the cable
     * @param type         the type of the cable (must not be null or empty)
     * @param length       the length of the cable (must be a positive number)
     * @param material     the material of the cable (must not be null or empty)
     */
    public Cable(Integer itemID, Float price, String name, String producer, String serialNumber, ItemStatus status, Integer quantity, String type, Float length, String material) {
        super(itemID, price, name, producer, serialNumber, status, quantity);
        try {
            setType(type);
            setLength(length);
            setMaterial(material);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            removeObjectFromExtension();
            throw e;
        }
    }

    /**
     * Returns the type of the cable.
     *
     * @return the type as a String
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the type for the cable.
     *
     * @param type the type to set; must not be null or empty
     * @throws IllegalArgumentException if type is null or empty
     */
    public void setType(String type) {
        if (type == null || type.isEmpty()) {
            throw new IllegalArgumentException("Type cannot be null or empty");
        }
        this.type = type;
    }

    /**
     * Returns the length of the cable.
     *
     * @return the length as a Float
     */
    public Float getLength() {
        return length;
    }

    /**
     * Sets the length for the cable.
     *
     * @param length the length to set; must be a positive number
     * @throws IllegalArgumentException if length is null or not positive
     */
    public void setLength(Float length) {
        if (length == null || length <= 0) {
            throw new IllegalArgumentException("Length must be a positive number");
        }
        this.length = length;
    }

    /**
     * Returns the material of the cable.
     *
     * @return the material as a String
     */
    public String getMaterial() {
        return material;
    }

    /**
     * Sets the material for the cable.
     *
     * @param material the material to set; must not be null or empty
     * @throws IllegalArgumentException if material is null or empty
     */
    public void setMaterial(String material) {
        if (material == null || material.isEmpty()) {
            throw new IllegalArgumentException("Material cannot be null or empty");
        }
        this.material = material;
    }

    /**
     * Returns a string representation of the Cable object.
     *
     * @return a string containing the details of the cable
     */
    @Override
    public String toString() {
        return super.toString() + "\nCable Details:\n" +
                "\tType: " + type + "\n" +
                "\tLength: " + length +"m"+ "\n" +
                "\tMaterial: " + material;
    }
}
