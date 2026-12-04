package io.github.oleksandrromvik.api.clients;

import static io.restassured.RestAssured.given;

import io.github.oleksandrromvik.api.models.BookingBody;
import io.github.oleksandrromvik.api.specs.ApiSpecs;
import io.restassured.response.Response;

public class BookingClient {
    public Response getAllBookings() {
        return given()
                .spec(ApiSpecs.baseSpec())
                .when()
                .get("/booking");
    }

    public Response createBooking(String bookingBody) {
        return given()
                .spec(ApiSpecs.baseSpec())
                .body(bookingBody)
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

    public Response updateBooking(int bookingId, String bookingBody, String token) {
        return given()
                .spec(ApiSpecs.baseSpec())
                .pathParam("id", bookingId)
                .cookie("token", token)
                .body(bookingBody)
                .when()
                .put("/booking/{id}");
    }

    public Response updateBooking(int bookingId, BookingBody bookingBody, String token) {
        return given()
                .spec(ApiSpecs.baseSpec())
                .pathParam("id", bookingId)
                .cookie("token", token)
                .body(bookingBody)
                .when()
                .put("/booking/{id}");
    }

    public Response createBooking(BookingBody bookingBody) {
        return given()
                .spec(ApiSpecs.baseSpec())
                .body(bookingBody)
                .when()
                .post("/booking");
    }
}
