package com.example.mp_s27030.Model;

import com.example.mp_s27030.util.ObjectPlus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Order class represents an order in the system.
 * It contains details about the order, such as ID, description, status, creation date,
 * associated sound technician, client, manager, and order lines.
 * It provides methods to manage its state and relationships with other objects.
 */
public class Order extends ObjectPlus {
    private String orderID;
    private String description;
    private OrderStatus status;
    private LocalDateTime creationDate;
    private SoundTechnician soundTechnician;
    private Client client;
    private Manager manager;
    private final List<OrderLine> orderLines = new ArrayList<>();

    /**
     * Constructor for Order class.
     * Initializes the order with order ID, description, status, creation date, and client.
     *
     * @param orderID      the unique identifier for the order
     * @param description  the description of the order
     * @param status       the status of the order
     * @param creationDate the creation date of the order; if null, defaults to current time
     * @param client       the client associated with the order
     */
    public Order(String orderID, String description, OrderStatus status, LocalDateTime creationDate, Client client) {
        try {
            setOrderID(orderID);
            setDescription(description);
            setStatus(status);
            this.creationDate = creationDate != null ? creationDate : LocalDateTime.now();
            setClient(client);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            removeObjectFromExtension();
            throw e;
        }

    }

    /**
     * Adds an item to this order with a specified quantity.
     * If the item already exists in the order, it throws an IllegalArgumentException.
     *
     * @param item     the Item object to add; must not be null
     * @param quantity the quantity of the item to add; must be greater than 0
     * @throws IllegalArgumentException if the item is null, quantity is less than or equal to 0,
     *                                  or the item already exists in the order
     */
    public void addItem(Item item, Integer quantity) {
        if (orderLines.stream().noneMatch(ol -> ol.getItem().equals(item))) {
            new OrderLine(this, item, quantity);
        } else {
            throw new IllegalArgumentException("Item already exists in the order");
        }
    }

    /**
     * Adds an order line to this order.
     * If the order line is null, it throws an IllegalArgumentException.
     *
     * @param orderLine the OrderLine object to add; must not be null
     * @throws IllegalArgumentException if the order line is null
     */
    public void addOrderLine(OrderLine orderLine) {
        if (orderLine == null) {
            throw new IllegalArgumentException("Order Line cannot be null");
        }
        orderLines.add(orderLine);
    }

    /**
     * Returns the unique identifier for the order.
     *
     * @return the order ID as a String
     */
    public String getOrderID() {
        return orderID;
    }

    /**
     * Sets the unique identifier for the order.
     *
     * @param orderID the order ID to set; must not be null or empty
     * @throws IllegalArgumentException if order ID is null, empty, or not unique
     */
    public void setOrderID(String orderID) {
        if (orderID == null || orderID.isBlank()) {
            throw new IllegalArgumentException("Order ID cannot be empty");
        } else if (ObjectPlus.getExtensions(this.getClass()).stream().anyMatch(p -> (!p.equals(this) && p.getOrderID().equals(orderID)))) {
            throw new IllegalArgumentException("Order ID must be unique");
        }
        this.orderID = orderID;
    }

    /**
     * Returns the description of the order.
     *
     * @return the description as a String
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description for the order.
     *
     * @param description the description to set; must not be null or empty
     * @throws IllegalArgumentException if the description is null or empty
     */
    public void setDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description cannot be empty");
        }
        this.description = description;
    }

    /**
     * Returns the status of the order.
     *
     * @return the status as an OrderStatus enum
     */
    public OrderStatus getStatus() {
        return status;
    }

    /**
     * Sets the status for the order.
     *
     * @param status the status to set; must not be null
     * @throws IllegalArgumentException if the status is null
     */
    public void setStatus(OrderStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        this.status = status;
    }

    /**
     * Returns the creation date of the order.
     *
     * @return the creation date as a LocalDateTime object
     */
    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    /**
     * Sets the creation date for the order to the current time.
     * This method is typically called when the order is created.
     */
    public void setCreationDate() {
        this.creationDate = LocalDateTime.now();
    }

    /**
     * Returns a list of all orders in the system, sorted by creation date.
     *
     * @return a list of orders sorted by creation date
     */
    public static List<Order> getOrderByDate() {
        return ObjectPlus.getExtensions(Order.class).stream()
                .sorted((o1, o2) -> o1.getCreationDate().compareTo(o2.getCreationDate())).collect(Collectors.toUnmodifiableList());
    }

    /**
     * Returns a list of orders filtered by their status.
     *
     * @param status the status to filter orders by; must not be null
     * @return a list of orders with the specified status
     * @throws IllegalArgumentException if the status is null
     */
    public static List<Order> getOrdersByStatus(OrderStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        return ObjectPlus.getExtensions(Order.class).stream()
                .filter(order -> order.getStatus().equals(status))
                .collect(Collectors.toList());
    }

    /**
     * Sets the sound technician for this order.
     * If the sound technician is not already associated with this order, it adds this order to the sound technician's list of orders.
     *
     * @param soundTechnician the SoundTechnician object to set; must not be null
     * @throws IllegalArgumentException if the sound technician is null
     */
    public void setSoundTechnician(SoundTechnician soundTechnician) {
        if (soundTechnician == null) {
            throw new IllegalArgumentException("Sound Technician cannot be null");
        } else if (this.soundTechnician == null) {
            this.soundTechnician = soundTechnician;
            soundTechnician.addOrder(this);
        }
    }

    /**
     * Removes the association with the sound technician.
     * If the sound technician is not null, it removes this order from the sound technician's list of orders.
     */
    public void removeSoundTechnician() {
        if (this.soundTechnician != null) {
            this.soundTechnician.removeOrder(this);
            this.soundTechnician = null;
        }
    }

    /**
     * Sets the client for this order.
     * If the client is not already associated with this order, it adds this order to the client's list of orders.
     *
     * @param client the Client object to set; must not be null
     * @throws IllegalArgumentException if the client is null
     */
    public void setClient(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("Client cannot be null");
        } else if (this.client == null) {
            this.client = client;
            client.addOrder(this);
        }
    }

    /**
     * Returns the {@link SoundTechnician} assigned to this order.
     *
     * @return the sound technician associated with this order, or {@code null} if none is assigned
     */
    public SoundTechnician getSoundTechnician() {
        return soundTechnician;
    }

    /**
     * Returns the client associated with this order.
     *
     * @return the Client object associated with the order
     */
    public Client getClient() {
        return client;
    }

    /**
     * Returns an unmodifiable view of the list of order lines associated with this order.
     * Modifications to the returned list are not permitted and will result in an exception.
     *
     * @return an unmodifiable list of {@link OrderLine} objects for this order
     */
    public List<OrderLine> getOrderLines() {
        return Collections.unmodifiableList(orderLines);
    }

    /**
     * Returns the total price of all order lines in this order.
     * It calculates the sum of the calculated prices of each order line.
     *
     * @return the total price as a Double
     */
    public Double getTotalPrice() {
        return orderLines.stream()
                .mapToDouble(OrderLine::getCalculatedPrice)
                .sum();
    }

    /**
     * Removes the specified order line from this order.
     * If the order line is null, it throws an IllegalArgumentException.
     *
     * @param orderLine the OrderLine object to remove; must not be null
     * @throws IllegalArgumentException if the order line is null
     */
    public void removeOrderLine(OrderLine orderLine) {
        if (orderLine == null) {
            throw new IllegalArgumentException("Order Line cannot be null");
        }
        orderLines.remove(orderLine);
    }

    /**
     * Changes the status of the order to IN_PROGRESS.
     * If the order is already COMPLETED or APPROVED, it does nothing.
     */
    public void changeStatusInProgress() {
        if (status == OrderStatus.COMPLETED || status == OrderStatus.APPROVED) {
            return;
        } else {
            this.status = OrderStatus.IN_PROGRESS;
        }
    }

    /**
     * Completes the order by changing its status to COMPLETED.
     * If the order is not in progress, it throws an IllegalStateException.
     * If the client is associated with this order, it adds discount points to the client.
     *
     * @throws IllegalStateException if the order is not in progress
     */
    public void completeOrder() {
        if (status == OrderStatus.IN_PROGRESS) {
            this.status = OrderStatus.COMPLETED;
            if (client != null) {
                client.addDiscountPoints();
            }
        } else {
            throw new IllegalStateException("Order must be in progress to complete it");
        }
    }

    /**
     * Sets the manager for this order. If the provided manager is null, an IllegalArgumentException is thrown.
     * If this order does not already have a manager assigned, it assigns the given manager and adds this order
     * to the manager's list of orders.
     *
     * @param manager the Manager to assign to this order; must not be null
     * @throws IllegalArgumentException if the provided manager is null
     */
    public void setManager(Manager manager) {
        if (manager == null) {
            throw new IllegalArgumentException("Manager cannot be null");
        } else if (this.manager == null) {
            this.manager = manager;
            manager.addOrder(this);
        }
    }

    /**
     * Removes the association between this order and its manager.
     * If a manager is currently assigned, this method will:
     * <ul>
     *   <li>Remove this order from the manager's list of orders.</li>
     *   <li>Set the manager reference of this order to {@code null}.</li>
     * </ul>
     */
    public void removeManager() {
        if (this.manager != null) {
            this.manager.removeOrder(this);
            this.manager = null;
        }
    }
}
