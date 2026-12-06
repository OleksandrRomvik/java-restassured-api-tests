package io.github.oleksandrromvik.api.tests;

import static io.restassured.RestAssured.given;

import org.junit.jupiter.api.Test;

import io.github.oleksandrromvik.api.specs.ApiSpecs;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;

@Epic("restful-booker API")
@Feature("Health check")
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
