package com.example.mp_s27030.Model;

import com.example.mp_s27030.util.ObjectPlus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Item class represents an item in the inventory system.
 * It contains details about the item such as ID, price, name, producer, serial number, status, and quantity.
 * It provides methods to manage its state and relationships with other objects.
 */
public class Item extends ObjectPlus {
    private static List<Item> items = new ArrayList<>();
    private Integer itemID;
    private Float price;
    private String name;
    private String producer;
    private String serialNumber;
    private ItemStatus status;
    private Integer quantity;
    private final List<OrderLine> orderLines = new ArrayList<>();
    private final List<Opinion> opinions = new ArrayList<>();

    /**
     * Constructor for Item class.
     * Initializes the item with ID, price, name, producer, serial number, status, and quantity.
     * Adds the item to the static list of items.
     *
     * @param itemID       the unique identifier for the item
     * @param price        the price of the item
     * @param name         the name of the item
     * @param producer     the producer of the item
     * @param serialNumber the serial number of the item
     * @param status       the status of the item (e.g., IN_STOCK, OUT_OF_STOCK)
     * @param quantity     the quantity of the item in stock
     */
    public Item(Integer itemID, Float price, String name, String producer, String serialNumber, ItemStatus status, Integer quantity) {
        try {
            setItemID(itemID);
            setPrice(price);
            setName(name);
            setProducer(producer);
            setSerialNumber(serialNumber);
            setStatus(status);
            setQuantity(quantity);
            items.add(this);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            removeObjectFromExtension();
            throw e;
        }
    }

    /**
     * Replaces the current list of items in stock with the provided list.
     *
     * @param readObject the list of {@link Item} objects to set as the current stock
     */
    public static void setAllItemsInStock(List<Item> readObject) {
        items = readObject;
    }

    /**
     * Returns the unique identifier of the item.
     *
     * @return the item ID as an {@link Integer}
     */
    public Integer getItemID() {
        return itemID;
    }

    /**
     * Adds an order to the item if it does not already exist.
     *
     * @param order    the order to add
     * @param quantity the quantity of the item in the order
     */
    public void addOrder(Order order, Integer quantity) {
        if (orderLines.stream().noneMatch(ol -> ol.getOrder().equals(order))) {
            new OrderLine(order, this, quantity);
        }
    }

    /**
     * Adds an order line to the item and updates its quantity and status accordingly.
     *
     * @param orderLine the order line to add
     * @throws IllegalArgumentException if the order line is null
     */
    public void addOrderLine(OrderLine orderLine) {
        if (orderLine == null) {
            throw new IllegalArgumentException("Order Line cannot be null");
        }
        orderLines.add(orderLine);
        this.quantity -= orderLine.getQuantity();
        if (this.quantity <= 0) {
            this.status = ItemStatus.OUT_OF_STOCK;
        }
    }

    /**
     * Sets the unique identifier for the item.
     * Ensures that the ID is a positive integer and unique across all items.
     *
     * @param itemID the unique identifier to set
     * @throws IllegalArgumentException if the item ID is null, non-positive, or not unique
     */
    public void setItemID(Integer itemID) {
        if (itemID == null || itemID <= 0) {
            throw new IllegalArgumentException("Item ID must be a positive integer");
        } else if (ObjectPlus.getExtensions(this.getClass()).stream().anyMatch(p -> (!p.equals(this) && p.getItemID().equals(itemID)))) {
            throw new IllegalArgumentException("Item ID must be unique");
        }
        this.itemID = itemID;
    }

    /**
     * Returns the price of the item.
     *
     * @return the price as a {@link Float}
     */
    public Float getPrice() {
        return price;
    }

    /**
     * Sets the price of the item.
     * Ensures that the price is a non-negative value.
     *
     * @param price the price to set
     * @throws IllegalArgumentException if the price is null or negative
     */
    public void setPrice(Float price) {
        if (price == null || price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }

    /**
     * Returns the name of the item.
     *
     * @return the name as a {@link String}
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the item.
     * Ensures that the name is not null or empty.
     *
     * @param name the name to set
     * @throws IllegalArgumentException if the name is null or empty
     */
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
    }

    /**
     * Returns the producer of the item.
     *
     * @return the producer as a {@link String}
     */
    public String getProducer() {
        return producer;
    }

    /**
     * Sets the producer of the item.
     * Ensures that the producer is not null or empty.
     *
     * @param producer the producer to set
     * @throws IllegalArgumentException if the producer is null or empty
     */
    public void setProducer(String producer) {
        if (producer == null || producer.isBlank()) {
            throw new IllegalArgumentException("Producer cannot be null or empty");
        }
        this.producer = producer;
    }

    /**
     * Returns the serial number of the item.
     *
     * @return the serial number as a {@link String}
     */
    public String getSerialNumber() {
        return serialNumber;
    }

    /**
     * Sets the serial number of the item.
     * Ensures that the serial number is not null or empty and is unique across all items.
     *
     * @param serialNumber the serial number to set
     * @throws IllegalArgumentException if the serial number is null, empty, or not unique
     */
    public void setSerialNumber(String serialNumber) {
        if (serialNumber == null || serialNumber.isBlank()) {
            throw new IllegalArgumentException("Serial number cannot be null or empty");
        } else if (ObjectPlus.getExtensions(this.getClass()).stream().anyMatch(p -> (!p.equals(this) && p.getSerialNumber().equals(serialNumber)))) {
            throw new IllegalArgumentException("Serial number must be unique");
        }
        this.serialNumber = serialNumber;
    }

    /**
     * Returns the status of the item.
     *
     * @return the status as an {@link ItemStatus}
     */
    public ItemStatus getStatus() {
        return status;
    }

    /**
     * Sets the status of the item.
     * Ensures that the status is not null.
     *
     * @param status the status to set
     * @throws IllegalArgumentException if the status is null
     */
    public void setStatus(ItemStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        this.status = status;
    }

    /**
     * Returns the quantity of the item in stock.
     *
     * @return the quantity as an {@link Integer}
     */
    public Integer getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of the item in stock.
     * Ensures that the quantity is a non-negative integer.
     *
     * @param quantity the quantity to set
     * @throws IllegalArgumentException if the quantity is null or negative
     */
    public void setQuantity(Integer quantity) {
        if (quantity == null || quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        this.quantity = quantity;
    }

    /**
     * Changes the status of the item to a new status.
     * Ensures that the new status is not null.
     *
     * @param newStatus the new status to set
     * @throws IllegalArgumentException if the new status is null
     */
    public void changeStatus(ItemStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("New status cannot be null");
        }
        this.status = newStatus;
    }

    /**
     * Returns a list of all items with the specified status.
     * The list is sorted such that items with the specified status come first.
     *
     * @param status the status to filter items by
     * @return a sorted list of items with the specified status
     * @throws IllegalArgumentException if the status is null
     */
    public static List<Item> getItemsByStatus(ItemStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        return ObjectPlus.getExtensions(Item.class).stream()
                .sorted(Comparator.comparing(item -> item.getStatus().equals(status) ? 0 : 1))
                .collect(Collectors.toUnmodifiableList());
    }

    /**
     * Returns a string representation of the Item object, including its itemID, price, name,
     * producer, serial number, status, and quantity.
     *
     * @return a string containing the values of the Item's fields in a readable format
     */
    @Override
    public String toString() {
        return "Item Details:\n" +
                "\tItem ID: " + itemID + "\n" +
                "\tPrice: " + price + " PLN\n" +
                "\tName: " + name + "\n" +
                "\tProducer: " + producer + "\n" +
                "\tSerial Number: " + serialNumber + "\n" +
                "\tStatus: " + status + "\n" +
                "\tQuantity: " + quantity;
    }

    /**
     * Returns a list of all items currently in stock.
     * An item is considered in stock if its status is IN_STOCK and its quantity is greater than zero.
     *
     * @return an unmodifiable list of items that are in stock
     */
    public static List<Item> getAllItemsInStock() {
        return items.stream().filter(item -> item.getStatus() == ItemStatus.IN_STOCK && item.getQuantity() > 0).collect(Collectors.toUnmodifiableList());
    }

    /**
     * Removes the specified {@link OrderLine} from the list of order lines associated with this item.
     * <p>
     * If the {@code orderLine} is successfully removed, the quantity of this item is increased by the quantity
     * from the removed order line. If the resulting quantity is greater than zero, the item's status is set to
     * {@link ItemStatus#IN_STOCK}.
     * </p>
     *
     * @param orderLine the order line to remove; must not be {@code null}
     * @throws IllegalArgumentException if {@code orderLine} is {@code null}
     */
    public void removeOrderLine(OrderLine orderLine) {
        if (orderLine == null) {
            throw new IllegalArgumentException("Order Line cannot be null");
        }
        if (orderLines.remove(orderLine)) {
            this.quantity += orderLine.getQuantity();
            if (this.quantity > 0) {
                this.status = ItemStatus.IN_STOCK;
            }
        }
    }

    /**
     * Adds an {@link Opinion} to the list of opinions for this item if it is not already present.
     * Also sets this item as the associated item in the given opinion.
     *
     * @param opinion the {@code Opinion} to be added
     */
    public void addOpinion(Opinion opinion) {
        if (!opinions.contains(opinion)) {
            opinions.add(opinion);
            opinion.setItem(this);
        }
    }
}

