package io.github.oleksandrromvik.api.tests;

import org.junit.jupiter.api.BeforeAll;

import io.restassured.RestAssured;

abstract class BaseTest {

    @BeforeAll
    static void setUpLogging() {
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

}


