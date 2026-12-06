package io.github.oleksandrromvik.api.tests;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.notNullValue;

import org.junit.jupiter.api.Test;

import io.github.oleksandrromvik.api.specs.ApiSpecs;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;

@Epic("restful-booker API")
@Feature("Authentication")
class AuthTest extends BaseTest {
    @Test
    void shouldReturnTokenForValidCredentials() {
        given()
                .spec(ApiSpecs.baseSpec())
                .body("""
                        {
                        "username": "admin",
                        "password": "password123"
                        }
                        """)
                .when()
                .post("/auth")
                .then()
                .spec(ApiSpecs.baseResponseSpec())
                .body("token", notNullValue())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/auth-token-schema.json"));
    }

}
