package com.example.mp_s27030.Model;

/**
 * Represents the possible statuses of an item in the system.
 * <ul>
 *   <li>{@link #IN_STOCK} - The item is available for purchase.</li>
 *   <li>{@link #OUT_OF_STOCK} - The item is not available for purchase.</li>
 * </ul>
 */
public enum ItemStatus {
    IN_STOCK,
    OUT_OF_STOCK,
}
