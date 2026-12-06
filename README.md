# java-restassured-api-tests

[![CI](https://github.com/OleksandrRomvik/java-restassured-api-tests/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/OleksandrRomvik/java-restassured-api-tests/actions/workflows/ci.yml)

API test automation framework for the public [restful-booker](https://restful-booker.herokuapp.com) API.

## Tech stack

- Java 17, Maven
- REST Assured (HTTP requests and assertions)
- JUnit (test runner, parameterized tests)
- Jackson (request and response POJOs)
- JSON Schema validation (`json-schema-validator`)
- Spotless (code formatting)
- GitHub Actions (CI)
- Allure (test reports)

## What is covered

| Endpoint | Scenarios |
| --- | --- |
| `GET /ping` | API is available |
| `POST /auth` | Token for valid credentials |
| `GET /booking`, `GET /booking/{id}` | List and get by id, response schema |
| `POST /booking` | Create, response and read-back check |
| `PUT /booking/{id}` | Update with token |
| `DELETE /booking/{id}` | Delete, then GET returns 404 |

Negative scenarios (parameterized):

- invalid, empty or blank token on `PUT` and `DELETE` returns 403
- unknown booking id returns 404
- malformed JSON body returns 400

## Project structure

```text
src/test
├── java/io/github/oleksandrromvik/api
│   ├── clients/  API clients (auth, bookings)
│   ├── models/   request and response POJOs (Jackson)
│   ├── specs/    shared request and response specifications
│   └── tests/    JUnit tests
└── resources/schemas/  JSON schemas for response validation
```

## How to run

Requirements: JDK 17+ and Maven 3.9+.

```bash
mvn clean test          # run all tests
mvn spotless:check      # check formatting
mvn spotless:apply      # format the code
```

### Test report (Allure)

The report is built from the results in `target/allure-results`, so run the tests first.
The commands below use `npx`, so Node.js is required.

```bash
npx allure generate target/allure-results --clean   # build the report, remove the previous one
npx allure open                                     # open the report in the browser
```

### Configuration

Settings are read from environment variables. If a variable is not set,
the default value for the public restful-booker API is used.

| Variable | Default | Purpose |
| --- | --- | --- |
| `BASE_URI` | `https://restful-booker.herokuapp.com` | API base URL |
| `API_USERNAME` | `admin` | Username for `POST /auth` |
| `API_PASSWORD` | `password123` | Password for `POST /auth` |

Example (PowerShell, replace the values with your own):

```powershell
$env:API_USERNAME = "admin"
$env:API_PASSWORD = "my-secret"
mvn clean test
```

## CI

GitHub Actions runs on every push and pull request: formatting check, tests,
and upload of the Surefire reports as a build artifact.

## Roadmap

- Cucumber (BDD) scenarios
