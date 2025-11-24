package com.example.mp_s27030.Model;

import java.util.List;

/**
 * IAmplifier interface represents an amplifier in the system.
 * It provides methods to retrieve the power output and input types of the amplifier.
 */
public interface IAmplifier {
    public Integer getPowerOutput();

    public List<String> getInputTypes();
}
