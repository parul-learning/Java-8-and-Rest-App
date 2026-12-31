# Java 8 and REST App

A Java learning project with small examples of Java functional programming and streams, Spring bean configuration and lifecycle, and a Spring MVC REST API for a simple in-memory library model.

> **Runtime note:** The examples cover Java 8 features, but this project is configured to compile with **JDK 25**. Use JDK 25 to build and run the project.

## Project structure

```text
.
├── build.gradle                         # Plugins, dependencies, Java toolchain, test setup
├── settings.gradle                      # Gradle project name
├── gradlew / gradlew.bat                # Gradle Wrapper launchers (Unix/macOS / Windows)
├── gradle/wrapper/                      # Gradle Wrapper configuration and distribution
├── HELP.md                              # Generated Gradle/Spring reference links
└── src
    ├── main
    │   ├── java/learning/session/java8andrestapp
    │   │   ├── java8/                    # Java functional programming and stream examples
    │   │   ├── restapp/                  # REST API, models, repositories, and map-backed storage
    │   │   └── spring/bean/              # Spring bean and lifecycle examples
    │   └── resources
    │       ├── application.yaml          # Spring application name and API version
    │       ├── static/                   # Static web resources (currently empty)
    │       └── templates/                # Server-side templates (currently empty)
    └── test/java/learning/session/java8andrestapp
        └── Java8AndRestAppApplicationTests.java
```

## Packages and responsibilities

All application packages are under `learning.session.java8andrestapp`.

### `java8`

Examples grouped by Java 8 feature:

- `java8.finterface` defines a calculator interface and implementation, and demonstrates implementing the interface with an anonymous class.
- `java8.lambda` defines the `Adder` functional interface and demonstrates lambda expressions, including passing a lambda as an argument.
- `java8.inbuilt` demonstrates the standard `Function`, `BiFunction`, `Consumer`, `Supplier`, and `Predicate` interfaces.
- `java8.stream` demonstrates creating streams, counting, sorting, filtering, reducing, and concatenating values.

### `restapp`

Contains the Spring Boot REST API and its supporting library domain code:

- `restapp` contains the REST controllers and `RestAppSpringBoot`, the API application's Spring Boot entry point. `HelloWorld` also provides the greeting endpoint.
- `restapp.entity` contains the `User`, `Book`, and `BookIssueRecord` data models.
- `restapp.repository` contains in-memory operations for users and books, plus book-issue operations. `BookIssuedRepository` has no controller endpoint in the current API.
- `restapp.db` contains the generic map-backed `InMemoryDb` and the `Tables` component that holds the user, book, and book-issue stores.

The REST API currently exposes these routes:

| Method | Path | Purpose |
| --- | --- | --- |
| `GET` | `/learning/api/hello` | Returns a greeting with the configured API version. |
| `GET` | `/learning/api/books?bookId={bookId}` | Looks up a book by its ID. |
| `POST` | `/learning/api/books` | Saves a book supplied as a JSON request body. |
| `GET` | `/learning/api/users` | Returns all users. |
| `GET` | `/learning/api/users/{userId}` | Looks up a user by ID. |
| `POST` | `/learning/api/users` | Saves a user supplied as a JSON request body. |

The app uses in-memory maps rather than a database, so its data is lost when the process stops. This is a learning example, not a production-ready API; it currently has no authentication or input-validation layer.

### `spring.bean`

Demonstrates Spring component registration and dependency injection, defining a bean with `@Bean`, and bean lifecycle callbacks. `BeanMainSpringApp` is a separate Spring Boot entry point that runs the demonstrations at startup; it is not the REST API server.

### Test package

`src/test/java/learning/session/java8andrestapp` contains a Spring context-load test.

## Requirements

- JDK 25 (the version specified by the Java toolchain in `build.gradle`).
- No separate Gradle installation is needed; the checked-in Gradle Wrapper downloads and runs Gradle 9.9.4.
- Network access may be needed on the first Gradle run to download Gradle and dependencies from Maven Central.

Confirm the active JDK with:

```bash
java --version
```

## Compile and test

From the project root on macOS/Linux:

```bash
./gradlew compileJava
```

Compile main and test sources without running tests:

```bash
./gradlew classes testClasses
```

Run the test suite:

```bash
./gradlew test
```

On Windows, use `gradlew.bat` instead of `./gradlew`.

## Run

### REST API

In IntelliJ IDEA, open `src/main/java/learning/session/java8andrestapp/restapp/RestAppSpringBoot.java` and run `RestAppSpringBoot.main`. Once the server starts, it listens on the default Spring Boot port, `8080`; for example, request `http://localhost:8080/learning/api/hello`.

The Gradle `bootRun` task can also start a Spring Boot entry point:

```bash
./gradlew bootRun
```

There are two `@SpringBootApplication` classes in this project, and `build.gradle` does not currently select a `mainClass`. If Gradle cannot infer a unique main class, select `learning.session.java8andrestapp.restapp.RestAppSpringBoot` as the `bootRun` main class in the Gradle configuration, or launch it from IntelliJ as described above.

### Spring bean demonstration

Run `BeanMainSpringApp.main` from IntelliJ to start the separate bean and lifecycle example. It prints the demonstration output and exits; it does not start the REST API.

The standalone Java examples can likewise be run by selecting their main class in IntelliJ, such as `LambdaMain`, `FinterfaceMain`, `InbuiltFunctionalMain`, or `StreamMain`.
