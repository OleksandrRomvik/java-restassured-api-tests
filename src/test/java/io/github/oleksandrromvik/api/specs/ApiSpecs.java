package io.github.oleksandrromvik.api.specs;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public final class ApiSpecs {
    private static final String BASE_URI = "https://restful-booker.herokuapp.com";

    public static RequestSpecification baseSpec() {
        return new RequestSpecBuilder() 
            .setBaseUri(BASE_URI)
            .setContentType(ContentType.JSON)
            .setAccept(ContentType.JSON)
            .build();
    }

    private ApiSpecs() {

    }
}
