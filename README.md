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

## Native compilation

1. Generate profile:
    `mvn -Pnative -Dnative.instrument=true package && ./target/simple-evaje-inject.exe`
    Run your app with a representative workload.
    This creates default.iprof.

2. Build with PGO:
   `mvn -Pnative,pgo package`

3. Run with max heap size
   `simple-evaje-inject.exe -XX:MaximumHeapSize=256m`

`


