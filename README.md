# java-restassured-api-tests

[![CI](https://github.com/OleksandrRomvik/java-restassured-api-tests/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/OleksandrRomvik/java-restassured-api-tests/actions/workflows/ci.yml)

API test automation framework for the restful-booker API

## Tech stack

- Java 17, Maven
- REST Assured, JUnit
- Hamcrest (matchers)

## What is covered

- Health check: `GET /ping`
- Auth token: `POST /auth`
- List and get booking: `GET /booking`, `GET /booking/{id}`
- Create booking with read-back check: `POST /booking`
- Update booking with token auth: `PUT /booking/{id}`

## Project structure

```text
src/test/java/io/github/oleksandrromvik/api
├── clients/ API clients (auth, bookings)
├── specs/   shared request and response specifications
└── tests/   JUnit tests
```

## How to run

Requirements: JDK 17+ and Maven 3.9+.

```bash
mvn clean test
```

## Roadmap

- request/response POJOs with Jackson
- JSON Schema validation
- negative tests
- Cucumber (BDD) scenarios
- GitHub Actions CI
