package com.example.mp_s27030.Model;

/**
 * Represents the possible statuses of an order in the system.
 * <ul>
 *   <li>{@link #NEW} - The order has been created but not yet processed.</li>
 *   <li>{@link #IN_PROGRESS} - The order is currently being processed.</li>
 *   <li>{@link #COMPLETED} - The order has been completed.</li>
 *   <li>{@link #APPROVED} - The order has been reviewed and approved.</li>
 * </ul>
 */
public enum OrderStatus {
    NEW,
    IN_PROGRESS,
    COMPLETED,
    APPROVED,
}
