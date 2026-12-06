package io.github.oleksandrromvik.api.config;

public final class Config {
    private static final String DEFAULT_BASE_URI = "https://restful-booker.herokuapp.com";
    private static final String DEFAULT_USERNAME = "admin";
    private static final String DEFAULT_PASSWORD = "password123";

    public static String baseUri() {
        return getEnv("BASE_URI", DEFAULT_BASE_URI);
    }

    public static String username() {
        return getEnv("API_USERNAME", DEFAULT_USERNAME);
    }

    public static String password() {
        return getEnv("API_PASSWORD", DEFAULT_PASSWORD);
    }

    private static String getEnv(String name, String defaultValue) {
        String value = System.getenv(name);
        return (value == null || value.isBlank()) ? defaultValue : value;
    }

    private Config() {
    }
}
