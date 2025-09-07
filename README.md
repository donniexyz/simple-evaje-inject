# Simple Avaje Inject Demo

This project demonstrates the use of `avaje-inject` for dependency injection in a simple Java application.

## Features

*   Dependency injection using `io.avaje.inject.BeanScope`.
*   Lazy instantiation of services.
*   Integration with SLF4J for logging.

## Prerequisites

*   JDK 24 or later
*   Apache Maven

## Building

To build the project, run the following command:

```bash
mvn clean install
```

## Running

To run the application, execute the `main` method in the `com.sca.avaje.demo.MainApp` class. The application will start, retrieve a `MyService` instance from the `BeanScope`, and call its methods.
