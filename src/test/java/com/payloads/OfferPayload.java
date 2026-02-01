package com.payloads;

import java.util.List;

public class OfferPayload {

    public int restaurant_id;
    public String offer_type;
    public int offer_value;
    public List<String> customer_segment;

    public OfferPayload(int restaurantId, String type, int value, List<String> segment) {
        this.restaurant_id = restaurantId;
        this.offer_type = type;
        this.offer_value = value;
        this.customer_segment = segment;
    }
}
