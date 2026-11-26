# java-restassured-api-tests

## Purpose
Portfolio and learning project. Goal: show hands-on skills in Java API test automation
(Java, REST Assured, JUnit 5, Cucumber/BDD, Maven, CI) for SDET / QA Automation roles.
The repository will be public on GitHub and linked from my CV and LinkedIn, so code,
structure and README must look clean and professional.

## About me
- QA Engineer, 10+ years in testing (FinTech, payments, e-commerce).
- Strong: manual and API testing, REST, JSON, SQL, Postman, test design.
- Automation background: JavaScript + Playwright (API tests, Page Object Model),
  Python + Pydantic (schema validation).
- New to Java. Explain Java concepts briefly when they first appear, and compare them
  to JavaScript/Playwright or Python/Pydantic where it helps.
- Prefer to write code myself with guidance. Do not generate the whole project at once:
  go step by step and let me understand each part.
- Communicate with me in Ukrainian. Code, comments, commit messages and README in English.

## Target stack
- Java 17 (LTS)
- Maven
- REST Assured
- JUnit 5
- Cucumber + Gherkin (BDD), integrated with JUnit 5
- Jackson for POJO (de)serialisation
- JSON Schema validation (rest-assured json-schema-validator)
- GitHub Actions to run tests on every push
- Optional later: Selenium WebDriver for a few UI tests

## System under test
Public practice API: https://restful-booker.herokuapp.com
(auth token, CRUD on bookings). Alternative: https://reqres.in

## Planned structure
- src/test/java/.../api        - API clients / request specifications
- src/test/java/.../models     - POJOs for requests and responses
- src/test/java/.../tests      - JUnit 5 tests
- src/test/java/.../steps      - Cucumber step definitions
- src/test/resources/features  - .feature files
- src/test/resources/schemas   - JSON schemas
- .github/workflows            - CI pipeline

## Plan
1. Maven project setup, first GET test with REST Assured + JUnit 5.
2. Full CRUD tests for bookings, auth token, shared RequestSpecification.
3. POJOs with Jackson, JSON Schema validation, negative tests (status codes, errors).
4. Cucumber feature files with business-readable scenarios, Scenario Outline.
5. GitHub Actions workflow, test report, README with how to run.

## Conventions
- Paths and file names: Latin letters, no spaces.
- Clear test names that describe behaviour.
- No secrets in the repo; use environment variables if needed.
