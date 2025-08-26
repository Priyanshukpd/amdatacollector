# am-parent Spring Boot Multi-Module Project

This is a sample Spring Boot multi-module Maven project.

## Modules
- **am-api**: Shared REST controllers / API contracts (contains HelloController).
- **am-app**: Spring Boot runnable application depending on `am-api`.

## How to Build

From the `am-parent` directory, run:

```
mvn clean install
```

## How to Run

From the `am-app` directory, run:

```
mvn spring-boot:run
```

Then visit http://localhost:8080/hello
