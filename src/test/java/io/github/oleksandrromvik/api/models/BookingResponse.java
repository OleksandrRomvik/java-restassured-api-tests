package io.github.oleksandrromvik.api.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public record BookingResponse(
        @JsonProperty("bookingid") int bookingId,
        Booking booking) {

}
