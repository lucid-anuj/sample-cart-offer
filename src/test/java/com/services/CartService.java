package com.services;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class CartService {

    public Response applyOffer(Object payload) {
        return given()
                .header("Content-Type", "application/json")
                .body(payload)
                .post("/api/v1/cart/apply_offer");
    }
}
