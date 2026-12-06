package io.github.oleksandrromvik.api.config;

public final class Config {
    private static final String DEFAULT_BASE_URI = "https://restful-booker.herokuapp.com";

    public static String baseUri() {
        return getEnv("BASE_URI", DEFAULT_BASE_URI);
    }

    private static String getEnv(String name, String defaultValue) {
        String value = System.getenv(name);
        return (value == null || value.isBlank()) ? defaultValue : value;
    }

    private Config() {
    }
}
