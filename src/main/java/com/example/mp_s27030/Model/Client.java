package com.example.mp_s27030.Model;

import com.example.mp_s27030.util.ObjectPlus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Client class represents a client in the system.
 * It contains personal information, address, discount points, orders, and opinions.
 * It provides methods to manage its state and relationships with other objects.
 */
public class Client extends ObjectPlus {
    private Person person;
    private final LocalDateTime registrationDate;
    private Address address;
    private Integer discountPoints;
    private final List<Order> orders = new ArrayList<>();

    private final List<Opinion> opinions = new ArrayList<>();

    /**
     * Constructor for Client class.
     * Initializes the client with address and discount points.
     * Sets the registration date to the current time.
     *
     * @param address        the address of the client
     * @param discountPoints the discount points of the client
     */
    public Client(Address address, Integer discountPoints) {
        try {
            setAddress(address);
            setDiscountPoints(discountPoints);
            this.registrationDate = LocalDateTime.now();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            removeObjectFromExtension();
            throw e;
        }
    }

    /**
     * Returns the registration date of the client.
     *
     * @return the registration date
     */
    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    /**
     * Returns the address associated with this client.
     *
     * @return the {@link Address} object representing the client's address
     */
    public Address getAddress() {
        return address;
    }

    /**
     * Sets the address for this client.
     *
     * @param address the {@link Address} object to set as the client's address
     * @throws IllegalArgumentException if the address is null
     */
    public void setAddress(Address address) {
        if (address == null) {
            throw new IllegalArgumentException("Address cannot be null");
        }
        this.address = address;
    }

    /**
     * Returns the discount points of the client.
     *
     * @return the discount points
     */
    public Integer getDiscountPoints() {
        return discountPoints;
    }

    /**
     * Sets the discount points for the client.
     *
     * @param discountPoints the discount points to set
     * @throws IllegalArgumentException if discountPoints is null
     */
    public void setDiscountPoints(Integer discountPoints) {
        if (discountPoints == null) {
            throw new IllegalArgumentException("Discount points cannot be null");
        }
        this.discountPoints = discountPoints;
    }

    /**
     * Returns an unmodifiable list of orders associated with this client.
     *
     * @return an unmodifiable list of {@link Order} objects
     */
    public List<Order> getOrders() {
        return Collections.unmodifiableList(orders);
    }

    /**
     * Adds an order to the client's list of orders if it is not already present.
     * Also sets this client as the owner of the order.
     *
     * @param order the {@link Order} to add
     * @throws IllegalArgumentException if the order is null
     */
    public void addOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }
        if (!orders.contains(order)) {
            orders.add(order);
            order.setClient(this);
        }
    }

    /**
     * Increases the client's discount points by 10.
     */
    public void addDiscountPoints() {
        if (discountPoints == null) {
            throw new IllegalStateException("Discount points are not set");
        }
        discountPoints += 10;
    }

    /**
     * Returns the name of the associated person.
     *
     * @return the name of the person
     * @throws IllegalStateException if no person is associated with the client
     */
    public String getName() {
        if (person == null) {
            throw new IllegalStateException("No person associated with this client");
        }
        return person.getName();
    }

    /**
     * Returns the surname of the associated person.
     *
     * @return the surname of the person
     * @throws IllegalStateException if no person is associated with the client
     */
    public String getSurname() {
        if (person == null) {
            throw new IllegalStateException("No person associated with this client");
        }
        return person.getSurname();
    }

    /**
     * Returns the email of the associated person.
     *
     * @return the email of the person
     * @throws IllegalStateException if no person is associated with the client
     */
    public String getEmail() {
        if (person == null) {
            throw new IllegalStateException("No person associated with this client");
        }
        return person.getEmail();
    }

    /**
     * Returns the phone number of the associated person.
     *
     * @return the phone number of the person
     * @throws IllegalStateException if no person is associated with the client
     */
    public String getPhoneNumber() {
        if (person == null) {
            throw new IllegalStateException("No person associated with this client");
        }
        return person.getPhoneNumber();
    }

    /**
     * Associates a person with this client.
     *
     * @param person the {@link Person} to associate
     * @throws IllegalArgumentException if the person is null
     * @throws IllegalStateException    if a person is already associated with this client
     */
    public void setPerson(Person person) {
        if (person == null) {
            throw new IllegalArgumentException("Person cannot be null");
        }
        if (this.person != null) {
            throw new IllegalStateException("A person is already associated with this client");
        }
        this.person = person;
        person.setClient(this);
    }

    /**
     * Adds an opinion to the client's list of opinions if it is not already present.
     * Also sets this client as the owner of the opinion.
     *
     * @param opinion the {@link Opinion} to add
     */
    public void addOpinion(Opinion opinion) {
        if (!opinions.contains(opinion)) {
            opinions.add(opinion);
            opinion.setClient(this);
        }
    }
}
