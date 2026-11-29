package io.github.oleksandrromvik.api.clients;

import static io.restassured.RestAssured.given;

import io.github.oleksandrromvik.api.specs.ApiSpecs;
import io.restassured.response.Response;

public class BookingClient {
    public Response create(String body) {
        return given()
                .spec(ApiSpecs.baseSpec())
                .body(body)
                .when()
                .post("/booking");
    }
}
