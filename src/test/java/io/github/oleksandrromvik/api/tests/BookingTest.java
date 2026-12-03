package io.github.oleksandrromvik.api.tests;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import io.github.oleksandrromvik.api.clients.AuthClient;
import io.github.oleksandrromvik.api.clients.BookingClient;
import io.github.oleksandrromvik.api.specs.ApiSpecs;

class BookingTest extends BaseTest {
    @Test
    void shouldReturnListOfBookings() {
        BookingClient bookingClient = new BookingClient();

        bookingClient.getAllBookings()
                .then()
                .body("size()", greaterThan(0))
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(200);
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
    void shouldCreateBooking() {
        BookingClient bookingClient = new BookingClient();

        String bookingBody = """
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
                """;

        int bookingId = bookingClient.createBooking(bookingBody)
                .then()
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(200)
                .body("bookingid", notNullValue())
                .body("booking.firstname", equalTo("Jim"))
                .extract()
                .path("bookingid");

        bookingClient.getBookingById(bookingId)
                .then()
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(200)
                .body("firstname", equalTo("Jim"))
                .body("lastname", equalTo("Brown"));
    }

    @Test
    void shouldUpdateBooking() {
        AuthClient authClient = new AuthClient();
        String token = authClient.getToken("admin", "password123");

        BookingClient bookingClient = new BookingClient();
        String bookingBody = """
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
                """;

        String updatedBody = """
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
                """;

        int bookingId = bookingClient.createBooking(bookingBody)
                .then()
                .statusCode(200)
                .extract()
                .path("bookingid");

        bookingClient.updateBooking(bookingId, updatedBody, token)
                .then()
                .spec(ApiSpecs.baseResponseSpec())
                .statusCode(200)
                .body("firstname", equalTo("James"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"invalid", "", "   "})
    void shouldNotUpdateBookingWithInvalidToken(String invalidToken) {
        BookingClient bookingClient = new BookingClient();

        String bookingBody = """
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
                """;

        String updatedBody = """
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
                """;

        int bookingId = bookingClient.createBooking(bookingBody)
                .then()
                .statusCode(200)
                .extract()
                .path("bookingid");

        bookingClient.updateBooking(bookingId, updatedBody, invalidToken)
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
        String token = authClient.getToken("admin", "password123");

        BookingClient bookingClient = new BookingClient();
        String bookingBody = """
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
                """;

        int bookingId = bookingClient.createBooking(bookingBody)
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
        String bookingBody = """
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
                """;

        int bookingId = bookingClient.createBooking(bookingBody)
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
