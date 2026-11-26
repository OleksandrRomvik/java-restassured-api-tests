# REST Assured cheatsheet

Personal study note. Quick reference for writing API tests without AI help.
Remove or keep this file before publishing the repository.

## Structure of a test

Every request has three blocks, chained with dots into one statement that ends with `;`.

```java
given()                                  // what we send
    .spec(ApiSpecs.base())
    .queryParam("firstname", "Anna")
.when()                                  // the action
    .get("/booking")
.then()                                  // what we check
    .statusCode(200);
```

Playwright equivalent: `given` is the request options, `when` is `request.get(...)`, `then` is `expect(...)`.

## given(): what you send

| Method | What it does | Example |
|---|---|---|
| `baseUri(...)` | Sets the host | `.baseUri("https://restful-booker.herokuapp.com")` |
| `basePath(...)` | Sets a prefix for every path | `.basePath("/api/v1")` |
| `header(name, value)` | Adds one header | `.header("Accept", "application/json")` |
| `contentType(...)` | Sets the `Content-Type` header | `.contentType(ContentType.JSON)` |
| `body(...)` | Sets the request body: a JSON string, a `Map`, or a POJO | `.body(booking)` |
| `queryParam(k, v)` | Adds a parameter after `?` | `.queryParam("firstname", "Anna")` gives `?firstname=Anna` |
| `pathParam(k, v)` | Fills a `{k}` placeholder in the path | `.pathParam("id", 5)` with `.get("/booking/{id}")` |
| `auth().basic(u, p)` | Sends Basic authorization | `.auth().basic("admin", "password123")` |
| `cookie(k, v)` | Adds a cookie. restful-booker takes its token this way | `.cookie("token", token)` |
| `spec(...)` | Applies a prepared `RequestSpecification` | `.spec(ApiSpecs.base())` |
| `log().all()` | Prints the full request to the console | debugging |
| `log().ifValidationFails()` | Prints the request only when a check fails | keeps the console clean |

## when(): the HTTP action

| Method | HTTP verb | Typical use |
|---|---|---|
| `get("/path")` | GET | read |
| `post("/path")` | POST | create |
| `put("/path")` | PUT | replace the whole resource |
| `patch("/path")` | PATCH | change part of a resource |
| `delete("/path")` | DELETE | remove |

## then(): what you check

| Method | What it does | Example |
|---|---|---|
| `statusCode(n)` | Checks the status code | `.statusCode(200)` |
| `body("path", matcher)` | Checks a value in the JSON, addressed by a JSONPath | `.body("firstname", equalTo("Anna"))` |
| `header(name, matcher)` | Checks a response header | `.header("Content-Type", containsString("json"))` |
| `contentType(...)` | Checks the response type | `.contentType(ContentType.JSON)` |
| `time(matcher)` | Checks the response time in milliseconds | `.time(lessThan(2000L))` |
| `log().all()` | Prints the full response | debugging |
| `log().ifValidationFails()` | Prints the response only when a check fails | |
| `spec(...)` | Applies a prepared `ResponseSpecification` | `.spec(ApiSpecs.okJson())` |

A dot in a JSONPath means nesting. For `{"booking": {"firstname": "Anna"}}`, use `"booking.firstname"`. In JavaScript that is `body.booking.firstname`.

## extract(): take data out of the response

Use it when one response feeds the next request, for example a token after login.

```java
String token = given()
        .spec(ApiSpecs.base())
        .body(credentials)
    .when()
        .post("/auth")
    .then()
        .statusCode(200)
        .extract().path("token");
```

| Call | Returns |
|---|---|
| `extract().path("a.b")` | One value by JSONPath |
| `extract().response()` | The whole `Response` object |
| `extract().jsonPath()` | A `JsonPath` for several lookups |
| `extract().as(Booking.class)` | The body deserialised into a POJO |

Playwright equivalent: `const body = await response.json(); body.token`.

## Matchers (Hamcrest)

Used inside `body(...)`, `header(...)`, and `time(...)`. Hamcrest comes with REST Assured.

Import: `import static org.hamcrest.Matchers.*;`

| Matcher | Passes when |
|---|---|
| `equalTo(x)` | The value equals `x` |
| `notNullValue()` | The value exists and is not `null` |
| `containsString("a")` | The string contains the fragment |
| `hasSize(n)` | The list has exactly `n` elements |
| `greaterThan(n)` | The number is larger than `n` |
| `lessThan(n)` | The number is smaller than `n` |

## Request and response specifications

A `RequestSpecification` holds everything you would normally put in `given()`, so tests do not repeat it.

| Put in the spec | Builder method |
|---|---|
| Host and path prefix | `setBaseUri(...)`, `setBasePath(...)` |
| Headers | `addHeader("Accept", "application/json")` |
| Content type | `setContentType(ContentType.JSON)` |
| Cookies | `addCookie("token", token)` |
| Logging | `log(LogDetail.ALL)` |

Keep request-specific data (the path, the body, query parameters) in the test itself. Anything you add in the test on top of a spec takes priority for that test.

Build the spec once and hand it out from one class:

```java
public static RequestSpecification base() {
    return new RequestSpecBuilder()
            .setBaseUri(BASE_URI)
            .build();
}
```

`ResponseSpecification` is the same idea for `then()`. Build it with `ResponseSpecBuilder` and apply it with `.then().spec(...)`. Put checks that repeat in every test into it, such as the content type or a response time limit.

## Java basics seen so far

| Keyword | Meaning | JavaScript comparison |
|---|---|---|
| `package` | The class's namespace. It must match the folder path | Folder structure, but enforced by the compiler |
| `import` | Makes a class from another package available | `import { x } from '...'` |
| `import static` | Imports a static method so you can call it without the class name | Named import of a function |
| `public` | Visible from any class | `export` |
| `private` | Visible only inside the same class | A name that is not exported |
| `static` | Belongs to the class, so you call it without `new` | `Math.max()`, a module-level function |
| `final` | The variable cannot be reassigned | `const` |
| `void` | The method returns nothing | A function with no `return` |
| `@Test` | An annotation that marks a method as a test | `test('...', ...)` |

Other rules to remember:

- A constructor has the same name as its class and no return type, not even `void`.
- A utility class has only static members. Make it `final` and give it a `private` constructor so nobody calls `new` on it.
- Constants are written `UPPER_SNAKE_CASE`.
- Strings use double quotes. Single quotes mean one `char`.
- Every statement ends with `;`. A fluent chain is one statement, so only the last line gets the `;`.
- The file name must match the public class name, including case.

## Maven commands

| Command | What it does |
|---|---|
| `mvn clean test-compile` | Compiles main and test code without running tests |
| `mvn clean test` | Compiles and runs all tests |
| `mvn clean test -Dtest=HealthCheckTest` | Runs one test class |
| `mvn clean test -Dtest=HealthCheckTest#apiShouldBeAvailable` | Runs one test method |

Use `clean` when a result looks wrong. It deletes `target/`, so Maven rebuilds everything instead of trusting its cache. Without it, an incremental build once reported `BUILD SUCCESS` for code that did not compile.

Reading Maven errors:

- `Unknown lifecycle phase "..."` is a typo in the command.
- `COMPILATION ERROR` followed by a file path and `[line,column]` points to the exact spot in the code.
- `BUILD FAILURE` with failed tests shows the assertion that did not hold. Read the `Expected` and `Actual` lines first.
