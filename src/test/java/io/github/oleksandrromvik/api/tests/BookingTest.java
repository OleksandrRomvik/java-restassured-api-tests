package io.github.oleksandrromvik.api.tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

import org.junit.jupiter.api.Test;

import io.github.oleksandrromvik.api.specs.ApiSpecs;

class BookingTest extends BaseTest {
    @Test
    void shouldReturnListOfBookings() {
        given()
                .spec(ApiSpecs.baseSpec())
                .when()
                .get("/booking")
                .then()
                .body("size()", greaterThan(0))
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(200);
    }

    @Test
    void shouldReturnBookingById() {
        int bookingId = given()
                .spec(ApiSpecs.baseSpec())
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .extract()
                .path("[0].bookingid");

        given()
                .spec(ApiSpecs.baseSpec())
                .pathParam("id", bookingId)
                .when()
                .get("/booking/{id}")
                .then()
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(200)
                .body("firstname", notNullValue());
    }

    @Test
    void shouldCreateBooking() {
        int bookingId = given()
                .spec(ApiSpecs.baseSpec())
                .body("""
                        {
                            "firstname": "Jim",
                            "lastname": "Brown",
                            "totalprice": 111,
                            "depositpaid": true,
                            "bookingdates": {
                                "checkin": "2026-01-01",
                                "checkout": "2026-01-05"
                            },
                            "additionalneeds": "Breakfast"
                        }
                        """)
                .when()
                .post("/booking")
                .then()
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(200)
                .body("bookingid", notNullValue())
                .body("booking.firstname", equalTo("Jim"))
                .extract()
                .path("bookingid");

        given()
                .spec(ApiSpecs.baseSpec())
                .pathParam("id", bookingId)
                .when()
                .get("/booking/{id}")
                .then()
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(200)
                .body("firstname", equalTo("Jim"))
                .body("lastname", equalTo("Brown"));
    }

    @Test
    void shouldUpdateBooking() {
        String token = given()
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
                .statusCode(200)
                .extract()
                .path("token");

        int bookingId = given()
                .spec(ApiSpecs.baseSpec())
                .body("""
                        {
                            "firstname": "Jim",
                            "lastname": "Brown",
                            "totalprice": 111,
                            "depositpaid": true,
                            "bookingdates": {
                                "checkin": "2026-01-01",
                                "checkout": "2026-01-05"
                            },
                            "additionalneeds": "Breakfast"
                        }
                        """)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract()
                .path("bookingid");

        given()
                .spec(ApiSpecs.baseSpec())
                .cookie("token", token)
                .pathParam("id", bookingId)
                .body("""
                        {
                            "firstname": "James",
                            "lastname": "Brown",
                            "totalprice": 111,
                            "depositpaid": true,
                            "bookingdates": {
                                "checkin": "2026-01-01",
                                "checkout": "2026-01-05"
                            },
                            "additionalneeds": "Breakfast"
                        }
                        """)
                .when()
                .put("/booking/{id}")
                .then()
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(200)
                .body("firstname", equalTo("James"));
    }
}