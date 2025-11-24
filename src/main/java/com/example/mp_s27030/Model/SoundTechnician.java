package com.example.mp_s27030.Model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * SoundTechnician class represents a sound technician in the system.
 * It contains personal information, education, and a list of orders.
 * It provides methods to manage its state and relationships with other objects.
 */
public class SoundTechnician extends Employee {
    private String education;
    private final List<Order> orders = new ArrayList<>();

    /**
     * Constructor for SoundTechnician class.
     * Initializes the sound technician with salary, employee ID, employment date, and education.
     *
     * @param salaryPerHour  the salary per hour of the sound technician
     * @param empID          the employee ID of the sound technician
     * @param employmentDate the employment date of the sound technician
     * @param education      the education of the sound technician
     */
    public SoundTechnician(Float salaryPerHour, Integer empID, LocalDateTime employmentDate, String education) {
        super(salaryPerHour, empID, employmentDate);
        try {
            setEducation(education);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            removeObjectFromExtension();
            throw e;
        }
    }

    /**
     * Returns the education of the sound technician.
     *
     * @return the education of the sound technician
     */
    public String getEducation() {
        return education;
    }

    /**
     * Sets the education for the sound technician.
     *
     * @param education the education of the sound technician
     * @throws IllegalArgumentException if the education is null or empty
     */
    public void setEducation(String education) {
        if (education == null || education.isBlank()) {
            throw new IllegalArgumentException("Education cannot be empty");
        }
        this.education = education;
    }

    /**
     * Returns an unmodifiable list of orders associated with the sound technician.
     *
     * @return an unmodifiable list of orders
     */
    public List<Order> getOrders() {
        return Collections.unmodifiableList(orders);
    }

    /**
     * Adds an order to the sound technician's list of orders.
     * If the order is already associated with the sound technician, it will not be added again.
     *
     * @param order the order to be added
     * @throws IllegalArgumentException if the order is null
     */
    public void addOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        } else if (orders.stream().noneMatch(o -> o.getOrderID().equals(order.getOrderID()))) {
            orders.add(order);
            order.setSoundTechnician(this);
        }
    }

    /**
     * Returns a list of all orders in the system and the sound technician's orders, sorted by creation date.
     *
     * @return a list of orders sorted by creation date
     */
    public List<Order> getOrdersInSystemAndMyOrdersByDate() {
        List<Order> allOrders = Order.getOrdersByStatus(OrderStatus.NEW);
        allOrders.addAll(orders);

        return allOrders.stream()
                .sorted((o1, o2) -> o1.getCreationDate().compareTo(o2.getCreationDate()))
                .collect(Collectors.toUnmodifiableList());
    }

    /**
     * Removes all associations of the sound technician with orders.
     * This method is called when the sound technician is removed from the system.
     */
    public void removeAssociations() {
        while (!orders.isEmpty()) {
            orders.get(0).removeSoundTechnician();
        }
    }

    /**
     * Removes the sound technician from the system, including all associations with orders.
     * This method is called when the sound technician is removed from the extension.
     */
    @Override
    public void removeObjectFromExtension() {
        removeAssociations();
        super.removeObjectFromExtension();
    }

    /**
     * Removes a specific order from the sound technician's list of orders.
     * If the order is found, it is removed and the association with the sound technician is cleared.
     *
     * @param order the order to be removed
     */
    public void removeOrder(Order order) {
        if (orders.contains(order)) {
            orders.remove(order);
            order.removeSoundTechnician();
        }
    }
}
