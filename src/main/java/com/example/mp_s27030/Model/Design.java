package com.example.mp_s27030.Model;

import com.example.mp_s27030.util.ObjectPlus;

/**
 * Design class represents a design in the system.
 * It contains an association with a Speaker and provides methods to manage this relationship.
 * The design can only have one speaker associated with it at a time.
 */
public abstract class Design extends ObjectPlus {
    private Speaker speaker;

    /**
     * Sets the speaker for this design.
     * If the speaker is already set, it will not change.
     *
     * @param speaker the speaker to set; must not be null
     * @throws IllegalArgumentException if the speaker is null
     */
    public void setSpeaker(Speaker speaker) {
        if (speaker == null) {
            throw new IllegalArgumentException("Speaker cannot be null");
        } else if (this.speaker == null) {
            this.speaker = speaker;
            speaker.setDesign(this);
        }
    }

    /**
     * Returns the speaker associated with this design.
     *
     * @return the speaker
     */
    public Speaker getSpeaker() {
        return speaker;
    }
}
