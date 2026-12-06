package io.github.oleksandrromvik.api.specs;

import static org.hamcrest.Matchers.lessThan;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public final class ApiSpecs {
    private static final String BASE_URI = "https://restful-booker.herokuapp.com";
    private static final Long MAX_RESPONSE_TIME_MS = 10_000L; // 10sec

    public static RequestSpecification baseSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(BASE_URI)
                .setContentType(ContentType.JSON)
                .setAccept("application/json")
                .addFilter(new AllureRestAssured())
                .build();
    }

    public static ResponseSpecification baseResponseSpec() {
        return new ResponseSpecBuilder()
                .expectResponseTime(lessThan(MAX_RESPONSE_TIME_MS))
                .build();
    }

    private ApiSpecs() {

    }
}
