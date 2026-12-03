package io.github.oleksandrromvik.api.clients;

import static io.restassured.RestAssured.given;

import io.github.oleksandrromvik.api.specs.ApiSpecs;

public class AuthClient {

    public String getToken(String username, String password) {
        return given()
                .spec(ApiSpecs.baseSpec())
                .body("""
                          {
                              "username": "%s",
                              "password": "%s"
                          }
                        """.formatted(username, password))
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .extract()
                .path("token");
    }

}
