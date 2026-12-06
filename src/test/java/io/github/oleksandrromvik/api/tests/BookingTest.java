package io.github.oleksandrromvik.api.tests;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import io.github.oleksandrromvik.api.clients.AuthClient;
import io.github.oleksandrromvik.api.clients.BookingClient;
import io.github.oleksandrromvik.api.config.Config;
import io.github.oleksandrromvik.api.models.Booking;
import io.github.oleksandrromvik.api.models.BookingDates;
import io.github.oleksandrromvik.api.models.BookingResponse;
import io.github.oleksandrromvik.api.specs.ApiSpecs;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;

@Epic("restful-booker API")
@Feature("Booking")
class BookingTest extends BaseTest {
    private Booking defaultBooking() {
        return new Booking(
                "Jim",
                "Brown",
                111,
                true,
                new BookingDates("2026-01-01", "2026-01-05"),
                "Breakfast");
    }

    @Test
    void shouldReturnListOfBookings() {
        BookingClient bookingClient = new BookingClient();

        bookingClient.getAllBookings()
                .then()
                .body("size()", greaterThan(0))
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/booking-list-schema.json"));
    }

    @Test
    void shouldReturnBookingById() {
        BookingClient bookingClient = new BookingClient();

        int bookingId = bookingClient.getAllBookings()
                .then()
                .statusCode(200)
                .extract()
                .path("[0].bookingid");

        bookingClient.getBookingById(bookingId)
                .then()
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(200)
                .body("firstname", notNullValue());
    }

    @Test
    void shouldMatchBookingSchema() {
        BookingClient bookingClient = new BookingClient();

        BookingResponse created = bookingClient.createBooking(defaultBooking())
                .then()
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(200)
                .extract()
                .as(BookingResponse.class);

        bookingClient.getBookingById(created.bookingId())
                .then()
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/booking-schema.json"));
    }

    @Test
    void shouldCreateBooking() {
        BookingClient bookingClient = new BookingClient();

        BookingResponse created = bookingClient.createBooking(defaultBooking())
                .then()
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/create-booking-response-schema.json"))
                .extract()
                .as(BookingResponse.class);

        assertEquals(defaultBooking(), created.booking());
        assertTrue(created.bookingId() > 0);

        Booking fetched = bookingClient.getBookingById(created.bookingId())
                .then()
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(200)
                .extract()
                .as(Booking.class);

        assertEquals(defaultBooking(), fetched);
    }

    @Test
    void shouldUpdateBooking() {
        AuthClient authClient = new AuthClient();
        String token = authClient.getToken(Config.username(), Config.password());

        BookingClient bookingClient = new BookingClient();
        Booking original = defaultBooking();
        Booking updatedBooking = new Booking(
                "James",
                original.lastName(),
                original.totalPrice(),
                original.depositPaid(),
                original.bookingDates(),
                original.additionalNeeds());

        int bookingId = bookingClient.createBooking(original)
                .then()
                .statusCode(200)
                .extract()
                .path("bookingid");

        bookingClient.updateBooking(bookingId, updatedBooking, token)
                .then()
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(200)
                .body("firstname", equalTo("James"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"invalid", "", "   "})
    void shouldNotUpdateBookingWithInvalidToken(String invalidToken) {
        BookingClient bookingClient = new BookingClient();

        Booking original = defaultBooking();
        Booking updatedBooking = new Booking(
                "James",
                original.lastName(),
                original.totalPrice(),
                original.depositPaid(),
                original.bookingDates(),
                original.additionalNeeds());

        int bookingId = bookingClient.createBooking(original)
                .then()
                .statusCode(200)
                .extract()
                .path("bookingid");

        bookingClient.updateBooking(bookingId, updatedBooking, invalidToken)
                .then()
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(403);

        bookingClient.getBookingById(bookingId)
                .then()
                .statusCode(200)
                .body("firstname", equalTo("Jim"));
    }

    @Test
    void shouldDeleteBooking() {
        AuthClient authClient = new AuthClient();
        String token = authClient.getToken(Config.username(), Config.password());

        BookingClient bookingClient = new BookingClient();

        int bookingId = bookingClient.createBooking(defaultBooking())
                .then()
                .statusCode(200)
                .extract()
                .path("bookingid");

        bookingClient.deleteBooking(bookingId, token)
                .then()
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(201);

        bookingClient.getBookingById(bookingId)
                .then()
                .statusCode(404);
    }

    @ParameterizedTest
    @ValueSource(strings = {"invalid", "", "   "})
    void shouldNotDeleteBookingWithInvalidToken(String invalidToken) {
        BookingClient bookingClient = new BookingClient();

        int bookingId = bookingClient.createBooking(defaultBooking())
                .then()
                .statusCode(200)
                .extract()
                .path("bookingid");

        bookingClient.deleteBooking(bookingId, invalidToken)
                .then()
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(403);

        bookingClient.getBookingById(bookingId)
                .then()
                .statusCode(200);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, 9999999})
    void shouldReturnNotFoundForUnknownBooking(int unknownId) {
        BookingClient bookingClient = new BookingClient();

        bookingClient.getBookingById(unknownId)
                .then()
                .statusCode(404);
    }

    @ParameterizedTest
    @ValueSource(strings = {"not json", "{", "{\"firstname\": "})
    void shouldRejectMalformedBookingBody(String malformedBody) {
        BookingClient bookingClient = new BookingClient();

        bookingClient.createBooking(malformedBody)
                .then()
                .statusCode(400);
    }
}
