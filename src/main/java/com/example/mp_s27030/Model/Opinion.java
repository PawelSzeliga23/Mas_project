package com.example.mp_s27030.Model;

import com.example.mp_s27030.util.ObjectPlus;

/**
 * Opinion class represents a client's opinion about an item.
 * It contains the star rating, body of the opinion, and associations with a client and an item.
 * It provides methods to manage its state and relationships with other objects.
 */
public class Opinion extends ObjectPlus {
    private Integer starNumber;
    private String body;
    private Client client;
    private Item item;

    /**
     * Constructor for Opinion class.
     * Initializes the opinion with star number, body, client, and item.
     *
     * @param starNumber the star rating (0-5)
     * @param body       the body of the opinion
     * @param client     the client who made the opinion
     * @param item       the item being reviewed
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public Opinion(Integer starNumber, String body, Client client, Item item) {
        try {
            setStarNumber(starNumber);
            setBody(body);
            setClient(client);
            setItem(item);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            removeObjectFromExtension();
            throw e;
        }
    }

    /**
     * Returns the star rating of the opinion.
     *
     * @return the star rating (0-5)
     */
    public Integer getStarNumber() {
        return starNumber;
    }

    /**
     * Sets the star rating for the opinion.
     *
     * @param starNumber the star rating to set (must be between 0 and 5)
     * @throws IllegalArgumentException if the star number is not in the valid range
     */
    public void setStarNumber(Integer starNumber) {
        if (starNumber == null || starNumber < 0 || starNumber > 5) {
            throw new IllegalArgumentException("Star number must be between 0 and 5");
        }
        this.starNumber = starNumber;
    }

    /**
     * Returns the body of the opinion.
     *
     * @return the body of the opinion
     */
    public String getBody() {
        return body;
    }

    /**
     * Sets the body for the opinion.
     *
     * @param body the body of the opinion (must not be null or empty)
     * @throws IllegalArgumentException if the body is null or empty
     */
    public void setBody(String body) {
        if (body == null || body.isBlank()) {
            throw new IllegalArgumentException("Body cannot be empty");
        }
        this.body = body;
    }

    /**
     * Returns the client associated with this opinion.
     *
     * @return the client who made the opinion
     */
    public Client getClient() {
        return client;
    }

    /**
     * Sets the client for this opinion.
     * If the client is not already associated with this opinion, it adds this opinion to the client's list of opinions.
     *
     * @param client the client who made the opinion
     * @throws IllegalArgumentException if the client is null
     */
    public void setClient(Client client) {
        if (this.client == null) {
            this.client = client;
            client.addOpinion(this);
        }
    }

    /**
     * Returns the item associated with this opinion.
     *
     * @return the item being reviewed
     */
    public Item getItem() {
        return item;
    }

    /**
     * Sets the item for this opinion.
     * If the item is not already associated with this opinion, it adds this opinion to the item's list of opinions.
     *
     * @param item the item being reviewed
     * @throws IllegalArgumentException if the item is null
     */
    public void setItem(Item item) {
        if (this.item == null) {
            this.item = item;
            item.addOpinion(this);
        }
    }
}
