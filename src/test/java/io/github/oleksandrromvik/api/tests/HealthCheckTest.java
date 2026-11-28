package io.github.oleksandrromvik.api.tests;

import static io.restassured.RestAssured.given;

import org.junit.jupiter.api.Test;

import io.github.oleksandrromvik.api.specs.ApiSpecs;

class HealthCheckTest extends BaseTest {
    @Test
    void apiShouldBeAvailable() {
        given()
                .spec(ApiSpecs.baseSpec())
                .when()
                .get("/ping")
                .then()
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(201);
    }
}