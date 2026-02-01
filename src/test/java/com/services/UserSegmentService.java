package com.services;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class UserSegmentService {

    public Response getUserSegment(int userId) {
        return given()
                .queryParam("user_id", userId)
                .get("/api/v1/user_segment");
    }
}
