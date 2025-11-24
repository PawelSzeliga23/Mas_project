package com.example.mp_s27030.Model;

/**
 * FloorStandingSpeaker class represents a floor-standing speaker design.
 * It includes properties for height, width, depth, and weight,
 * along with validation to ensure these dimensions are positive.
 * If any dimension is invalid, it removes the object from the extension.
 */
public class FloorStandingSpeaker extends Design {
    private Float height;
    private Float width;
    private Float depth;
    private Float weight;

    /**
     * Constructor for FloorStandingSpeaker class.
     * Initializes the floor-standing speaker with height, width, depth, and weight.
     * Throws an IllegalArgumentException if any dimension is invalid.
     *
     * @param height the height of the speaker (must be greater than zero)
     * @param width  the width of the speaker (must be greater than zero)
     * @param depth  the depth of the speaker (must be greater than zero)
     * @param weight the weight of the speaker (must be greater than zero)
     */
    public FloorStandingSpeaker(Float height, Float width, Float depth, Float weight) {
        try {
            setHeight(height);
            setWidth(width);
            setDepth(depth);
            setWeight(weight);
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid dimensions: " + e.getMessage());
            e.printStackTrace();
            removeObjectFromExtension();
        }
    }

    /**
     * Returns the height of the speaker.
     *
     * @return the height as a Float
     */
    public Float getHeight() {
        return height;
    }

    /**
     * Sets the height for the speaker.
     *
     * @param height the height to set; must be greater than zero
     * @throws IllegalArgumentException if height is less than or equal to zero
     */
    public void setHeight(Float height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be greater than zero.");
        }
        this.height = height;
    }

    /**
     * Returns the width of the speaker.
     *
     * @return the width as a Float
     */
    public Float getWidth() {
        return width;
    }

    /**
     * Sets the width for the speaker.
     *
     * @param width the width to set; must be greater than zero
     * @throws IllegalArgumentException if width is less than or equal to zero
     */
    public void setWidth(Float width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Width must be greater than zero.");
        }
        this.width = width;
    }

    /**
     * Returns the depth of the speaker.
     *
     * @return the depth as a Float
     */
    public Float getDepth() {
        return depth;
    }

    /**
     * Sets the depth for the speaker.
     *
     * @param depth the depth to set; must be greater than zero
     * @throws IllegalArgumentException if depth is less than or equal to zero
     */
    public void setDepth(Float depth) {
        if (depth <= 0) {
            throw new IllegalArgumentException("Depth must be greater than zero.");
        }
        this.depth = depth;
    }

    /**
     * Returns the weight of the speaker.
     *
     * @return the weight as a Float
     */
    public Float getWeight() {
        return weight;
    }

    /**
     * Sets the weight for the speaker.
     *
     * @param weight the weight to set; must be greater than zero
     * @throws IllegalArgumentException if weight is less than or equal to zero
     */
    public void setWeight(Float weight) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be greater than zero.");
        }
        this.weight = weight;
    }

    /**
     * Returns a string representation of the FloorStandingSpeaker object,
     * including its height, width, depth, and weight properties.
     *
     * @return a string describing the FloorStandingSpeaker instance
     */
    @Override
    public String toString() {
        return "FloorStandingSpeaker Details:\n" +
                "\tHeight: " + height + " cm\n" +
                "\tWidth: " + width + " cm\n" +
                "\tDepth: " + depth + " cm\n" +
                "\tWeight: " + weight + " kg";
    }
}
