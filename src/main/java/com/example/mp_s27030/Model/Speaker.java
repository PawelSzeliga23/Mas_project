package com.example.mp_s27030.Model;

/**
 * Speaker class represents a speaker in the system.
 * It extends the Item class and includes additional properties specific to speakers.
 * The class provides methods to set and get these properties, ensuring that they meet certain validation criteria.
 */
public abstract class Speaker extends Item {
    private Integer nominalPower;
    private Integer impedance;
    private String frequencyResponse;
    private Integer sensitivity;
    private Design design;

    /**
     * Constructor for Speaker class.
     * Initializes the speaker with item ID, price, name, producer, serial number, status, quantity,
     * nominal power, impedance, frequency response, sensitivity, and design.
     *
     * @param itemID            the unique identifier for the item
     * @param price             the price of the speaker
     * @param name              the name of the speaker
     * @param producer          the producer of the speaker
     * @param serialNumber      the serial number of the speaker
     * @param status            the status of the speaker
     * @param quantity          the quantity of the speaker
     * @param nominalPower      the nominal power of the speaker (must be a positive integer)
     * @param impedance         the impedance of the speaker (must be a positive integer)
     * @param frequencyResponse the frequency response of the speaker (must not be empty)
     * @param sensitivity       the sensitivity of the speaker (must be a positive integer)
     * @param design            the design associated with this speaker (must not be null)
     */
    public Speaker(Integer itemID, Float price, String name, String producer, String serialNumber, ItemStatus status, Integer quantity, Integer nominalPower, Integer impedance, String frequencyResponse, Integer sensitivity, Design design) {
        super(itemID, price, name, producer, serialNumber, status, quantity);
        try {
            setNominalPower(nominalPower);
            setImpedance(impedance);
            setFrequencyResponse(frequencyResponse);
            setSensitivity(sensitivity);
            setDesign(design);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            removeObjectFromExtension();
            throw e;
        }
    }

    /**
     * Returns the nominal power of the speaker.
     *
     * @return the nominal power in watts
     */
    public Integer getNominalPower() {
        return nominalPower;
    }

    /**
     * Sets the nominal power for the speaker.
     *
     * @param nominalPower the nominal power to set; must be a positive integer
     * @throws IllegalArgumentException if nominalPower is null or not positive
     */
    public void setNominalPower(Integer nominalPower) {
        if (nominalPower == null || nominalPower <= 0) {
            throw new IllegalArgumentException("Nominal power must be a positive integer");
        }
        this.nominalPower = nominalPower;
    }

    /**
     * Returns the impedance of the speaker.
     *
     * @return the impedance in ohms
     */
    public Integer getImpedance() {
        return impedance;
    }

    /**
     * Sets the impedance for the speaker.
     *
     * @param impedance the impedance to set; must be a positive integer
     * @throws IllegalArgumentException if impedance is null or not positive
     */
    public void setImpedance(Integer impedance) {
        if (impedance == null || impedance <= 0) {
            throw new IllegalArgumentException("Impedance must be a positive integer");
        }
        this.impedance = impedance;
    }

    /**
     * Returns the frequency response of the speaker.
     *
     * @return the frequency response as a String
     */
    public String getFrequencyResponse() {
        return frequencyResponse;
    }

    /**
     * Sets the frequency response for the speaker.
     *
     * @param frequencyResponse the frequency response to set; must not be null or empty
     * @throws IllegalArgumentException if frequencyResponse is null or empty
     */
    public void setFrequencyResponse(String frequencyResponse) {
        if (frequencyResponse == null || frequencyResponse.isBlank()) {
            throw new IllegalArgumentException("Frequency response cannot be empty");
        }
        this.frequencyResponse = frequencyResponse;
    }

    /**
     * Returns the sensitivity of the speaker.
     *
     * @return the sensitivity in decibels
     */
    public Integer getSensitivity() {
        return sensitivity;
    }

    /**
     * Sets the sensitivity for the speaker.
     *
     * @param sensitivity the sensitivity to set; must be a positive integer
     * @throws IllegalArgumentException if sensitivity is null or not positive
     */
    public void setSensitivity(Integer sensitivity) {
        if (sensitivity == null || sensitivity <= 0) {
            throw new IllegalArgumentException("Sensitivity must be a positive integer");
        }
        this.sensitivity = sensitivity;
    }

    /**
     * Returns the design associated with this speaker.
     *
     * @return the design object
     */
    public Design getDesign() {
        return design;
    }

    /**
     * Sets the design for this speaker.
     *
     * @param design the design to set; must not be null
     * @throws IllegalArgumentException if design is null
     */
    public void setDesign(Design design) {
        if (design == null) {
            throw new IllegalArgumentException("Design cannot be null");
        } else if (this.design == null) {
            this.design = design;
            design.setSpeaker(this);
        }
    }

    /**
     * Returns a string representation of the Speaker object.
     *
     * @return a String containing the details of the speaker
     */
    @Override
    public String toString() {
        return super.toString() + "\nSpeaker Details:\n" +
                "\tNominal Power: " + nominalPower + "W\n" +
                "\tImpedance: " + impedance + "Ω\n" +
                "\tFrequency Response: " + frequencyResponse + "\n" +
                "\tSensitivity: " + sensitivity + "dB\n" +
                "\tDesign: " + design;
    }
}
