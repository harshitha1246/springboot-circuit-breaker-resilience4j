# Spring Boot Circuit Breaker Demo with Resilience4j

This project demonstrates the Circuit Breaker pattern in Spring Boot using Resilience4j.

## Build Instructions

```bash
mvn clean install
```

## Run Instructions

```bash
mvn spring-boot:run
```

The application starts on `http://localhost:8080`.

## Endpoints

- `GET /api/users/{id}` - returns user data from the protected service
- `GET /api/circuit-breaker/state` - returns the current circuit breaker state
- `GET /api/circuit-breaker/metrics` - returns simplified circuit breaker metrics
- `GET /actuator/circuitbreakers` - actuator endpoint for detailed circuit breaker information

## Testing Instructions

Make the shell script executable first if needed:

```bash
chmod +x test-circuit-breaker.sh
```

Then run it:

```bash
./test-circuit-breaker.sh
```

What to expect:

1. The first five user requests fail inside the mock external API.
2. The circuit breaker opens and the user endpoint returns the fallback response.
3. After about 10 seconds, the next call succeeds.
4. The breaker moves through half-open and then closes again.

If you are on Windows, run the script from Git Bash or WSL.
