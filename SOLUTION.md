# Solution Notes

## What I did

Added the service layer and wired up the three endpoints in `EmployeeController`.

Since no persistence layer was needed, I kept things simple — just an `ArrayList` in `EmployeeService` seeded with a few mock employees on startup.

**Files added:**
- `EmployeeModel` — Implementation of the `Employee` interface, Lombok `@Data` handles boilerplate
- `CreateEmployeeRequest` — DTO for the POST body
- `EmployeeService` — Holds the in-memory list, handles getting all employees, getting an employee by UUID, and creating an employee

## Running

```bash
./gradlew spotlessApply
./gradlew build
./gradlew :api:bootRun
```

App starts on `http://localhost:8080`.
