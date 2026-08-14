# Restful Booker API Automation Framework

A production-style REST API Automation Framework built using Java, Rest Assured, TestNG and Maven following industry-standard automation practices.

---

## Tech Stack

- Java 21
- Rest Assured
- TestNG
- Maven
- Jackson
- Log4j2
- Extent Reports
- JSON Schema Validation
- DataFaker
- Git & GitHub

---

## Framework Features

- Service Layer Design
- Base API Client
- Request & Response Specification
- POJO Serialization & Deserialization
- JSON Schema Validation
- Test Data Factory
- Faker Data Support
- Data Provider
- Retry Mechanism
- Extent Reports
- Log4j2 Logging
- Parallel Execution
- Maven Profiles
- Environment Configuration
- Custom Exception Handling
- Token Manager
- End-to-End API Validation

---
## Framework Architecture

![Architecture](images/architecture.png)

---

## Extent Report

![Extent Report](images/extent-report.png)

---

## Project Structure

```text
src
└── test
    ├── java
    │   ├── assertions
    │   ├── base
    │   ├── config
    │   ├── dataprovider
    │   ├── endpoints
    │   ├── exceptions
    │   ├── listeners
    │   ├── pojo
    │   ├── reporting
    │   ├── retry
    │   ├── services
    │   ├── specifications
    │   ├── testdata
    │   ├── tests
    │   └── utils
    │
    └── resources
        ├── config
        ├── schemas
        ├── testdata
        ├── log4j2.xml
        └── testng.xml
```

---

## Test Scenarios
 
- Create Booking
- Get Booking
- Update Booking
- Partial Update Booking
- Delete Booking
- Authentication
- JSON Schema Validation
- End-to-End Flow
- End-to-End Using Faker Data

---

## Reporting

- Extent Report
- Log4j2 Logs

---

## Parallel Execution

Supports TestNG Parallel Execution.

---

## Environment Support

- QA
- DEV
- STAGE
- PROD

using Maven Profiles.

---

## Run Tests

Run Regression Suite

```bash
mvn test -DsuiteXmlFile=testng-regression.xml
```

Run Smoke Suite

```bash
mvn test -DsuiteXmlFile=testng-smoke.xml
```

Run Parallel Suite

```bash
mvn test -DsuiteXmlFile=testng-parallel.xml
```

Run QA

```bash
mvn clean test -Pqa
```

Run DEV

```bash
mvn clean test -Pdev
```

Run STAGE

```bash
mvn clean test -Pstage
```

Run PROD

```bash
mvn clean test -Pprod
```

---

## Reports

```
test-output/
```

---

## Author

Disha Jaiswal
