# Batch-Processing-DB-Cleanup

Spring Boot application for batch-processing database cleanup.

## Database configuration

Set these environment variables before starting the application:

- `DB_URL` (defaults to `jdbc:postgresql://localhost:5432/postgres`)
- `DB_USERNAME` (defaults to `postgres`)
- `DB_PASSWORD` (defaults to empty)

For example, set them to the connection details for your PostgreSQL instance.
Do not commit database credentials to this repository.

## Build and test

On Windows, run `.\mvnw.cmd package` to build the application. The context-load
test requires a reachable PostgreSQL database configured with the variables above.