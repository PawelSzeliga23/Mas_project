package com.example.mp_s27030.Model;

import com.example.mp_s27030.util.ObjectPlus;

/**
 * OrderLine class represents a line item in an order.
 * It contains an association with an Order and an Item, along with the quantity of the item.
 * It provides methods to manage its state and relationships with other objects.
 */
public class OrderLine extends ObjectPlus {
    private Order order;
    private Item item;
    private Integer quantity;

    /**
     * Constructor for OrderLine class.
     * Initializes the order line with an order, item, and quantity.
     * Associates the order line with the order and item.
     *
     * @param order    the order associated with this order line
     * @param item     the item associated with this order line
     * @param quantity the quantity of the item in this order line
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public OrderLine(Order order, Item item, Integer quantity) {
        try {
            setOrder(order);
            setItem(item);
            setQuantity(quantity);
            order.addOrderLine(this);
            item.addOrderLine(this);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            removeObjectFromExtension();
            throw e;
        }
    }

    /**
     * Returns the order associated with this order line.
     *
     * @return the order
     */
    public Order getOrder() {
        return order;
    }

    /**
     * Sets the order for this order line.
     *
     * @param order the order to set; must not be null
     * @throws IllegalArgumentException if the order is null
     */
    public void setOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }
        this.order = order;
    }

    /**
     * Returns the item associated with this order line.
     *
     * @return the item
     */
    public Item getItem() {
        return item;
    }

    /**
     * Sets the item for this order line.
     *
     * @param item the item to set; must not be null
     * @throws IllegalArgumentException if the item is null
     */
    public void setItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        this.item = item;
    }

    /**
     * Returns the quantity of the item in this order line.
     *
     * @return the quantity
     */
    public Integer getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of the item in this order line.
     *
     * @param quantity the quantity to set; must be a positive integer
     * @throws IllegalArgumentException if the quantity is null or not positive
     */
    public void setQuantity(Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be a positive integer");
        }
        this.quantity = quantity;
    }

    /**
     * Returns the discount applicable to this order line based on the quantity.
     *
     * @return the discount as a percentage (0.1 for 10% if quantity > 5, otherwise 0)
     */
    public Float getDiscount() {
        if (quantity > 5) {
            return 0.1f;
        }
        return 0.0f;
    }

    /**
     * Returns a string representation of the order line.
     * It includes the item type, name, quantity, price, discount, and calculated price.
     *
     * @return a string representation of the order line
     */
    @Override
    public String toString() {
        return "Item: " + item.getClass().getSimpleName() + ", Name: " + item.getName() +
                ", Quantity: " + quantity +
                ", Price: " + item.getPrice() +
                ", Discount: " + getDiscount() * 100 + "%" + ", Calculated Price: " + getCalculatedPrice();
    }

    /**
     * Calculates the total price for this order line after applying the discount.
     *
     * @return the calculated price as a Float
     */
    public Float getCalculatedPrice() {
        Float price = item.getPrice() * quantity;
        Float discount = price * getDiscount();
        return price - discount;
    }

    /**
     * Removes the association with the order and item, and cleans up the object.
     * This method is called when the object is removed from the extension.
     * It ensures that the order and item no longer reference this order line.
     */
    @Override
    public void removeObjectFromExtension() {
        if (order != null) {
            order.removeOrderLine(this);
            order = null;
        }
        if (item != null) {
            item.removeOrderLine(this);
            item = null;
        }
        super.removeObjectFromExtension();
    }
}
