package com.example.mp_s27030.Model;

/**
 * PassiveSpeaker class represents a passive speaker in the system.
 * It extends the Speaker class and adds a property to indicate if it is compatible with Amplitune.
 */
public class PassiveSpeaker extends Speaker {
    private boolean amplituneCompatible;

    /**
     * Constructs a PassiveSpeaker with the specified parameters.
     *
     * @param itemID              the unique identifier for the item
     * @param price               the price of the speaker
     * @param name                the name of the speaker
     * @param producer            the producer of the speaker
     * @param serialNumber        the serial number of the speaker
     * @param status              the status of the item (e.g., IN_STOCK, OUT_OF_STOCK)
     * @param quantity            the quantity available
     * @param nominalPower        the nominal power of the speaker in watts
     * @param impedance           the impedance of the speaker in ohms
     * @param frequencyResponse   the frequency response range of the speaker
     * @param sensitivity         the sensitivity rating of the speaker in dB
     * @param design              the design associated with this speaker
     * @param amplituneCompatible whether this speaker is compatible with Amplitune
     */
    public PassiveSpeaker(Integer itemID, Float price, String name, String producer, String serialNumber, ItemStatus status, Integer quantity, Integer nominalPower, Integer impedance, String frequencyResponse, Integer sensitivity, Design design, boolean amplituneCompatible) {
        super(itemID, price, name, producer, serialNumber, status, quantity, nominalPower, impedance, frequencyResponse, sensitivity, design);
        try {
            setAmplituneCompatible(amplituneCompatible);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            removeObjectFromExtension();
            throw e;
        }
    }

    /**
     * Returns whether this passive speaker is compatible with Amplitune.
     *
     * @return true if compatible, false otherwise
     */
    public boolean isAmplituneCompatible() {
        return amplituneCompatible;
    }

    /**
     * Sets whether this passive speaker is compatible with Amplitune.
     *
     * @param amplituneCompatible true if compatible, false otherwise
     * @throws IllegalArgumentException if the value is null
     */
    public void setAmplituneCompatible(boolean amplituneCompatible) {
        this.amplituneCompatible = amplituneCompatible;
    }

    /**
     * Returns a string representation of the PassiveSpeaker object.
     *
     * @return a string containing the class name and the amplitune compatibility status
     */
    @Override
    public String toString() {
        return super.toString() + "\nPassiveSpeaker Details:\n" +
                "\tAmplitune Compatible: " + (amplituneCompatible ? "Yes" : "No");
    }
}
