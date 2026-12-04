package io.github.oleksandrromvik.api.clients;

import static io.restassured.RestAssured.given;

import io.github.oleksandrromvik.api.models.Booking;
import io.github.oleksandrromvik.api.specs.ApiSpecs;
import io.restassured.response.Response;

public class BookingClient {
    public Response getAllBookings() {
        return given()
                .spec(ApiSpecs.baseSpec())
                .when()
                .get("/booking");
    }

    public Response createBooking(String rawBody) {
        return given()
                .spec(ApiSpecs.baseSpec())
                .body(rawBody)
                .when()
                .post("/booking");
    }

    public Response getBookingById(int bookingId) {
        return given()
                .spec(ApiSpecs.baseSpec())
                .pathParam("id", bookingId)
                .when()
                .get("/booking/{id}");
    }

    public Response deleteBooking(int bookingId, String token) {
        return given()
                .spec(ApiSpecs.baseSpec())
                .pathParam("id", bookingId)
                .cookie("token", token)
                .when()
                .delete("/booking/{id}");
    }

    public Response updateBooking(int bookingId, String rawBody, String token) {
        return given()
                .spec(ApiSpecs.baseSpec())
                .pathParam("id", bookingId)
                .cookie("token", token)
                .body(rawBody)
                .when()
                .put("/booking/{id}");
    }

    public Response updateBooking(int bookingId, Booking booking, String token) {
        return given()
                .spec(ApiSpecs.baseSpec())
                .pathParam("id", bookingId)
                .cookie("token", token)
                .body(booking)
                .when()
                .put("/booking/{id}");
    }

    public Response createBooking(Booking booking) {
        return given()
                .spec(ApiSpecs.baseSpec())
                .body(booking)
                .when()
                .post("/booking");
    }
}
