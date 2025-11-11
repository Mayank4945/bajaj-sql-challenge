# Bajaj SQL Challenge - Spring Boot Application

## Overview
A Spring Boot application that automatically generates a webhook, solves an SQL problem, and submits the solution with JWT authentication.

## Prerequisites
- Java 17+
- Maven 3.6+

## Configuration
Update `src/main/resources/application.properties` with your details:
```properties
app.name=Your Name
app.regNo=Your Registration Number
app.email=your.email@example.com
```

## Build & Run

Build the project:
```bash
mvn clean package
```

Run the application:
```bash
java -jar target/webhook-sql-challenge.jar
```

## SQL Solution
The solution counts younger employees within each department:

```sql
SELECT 
    e1.EMP_ID, 
    e1.FIRST_NAME, 
    e1.LAST_NAME, 
    d.DEPARTMENT_NAME, 
    COUNT(e2.EMP_ID) AS YOUNGER_EMPLOYEES_COUNT 
FROM EMPLOYEE e1 
JOIN DEPARTMENT d ON e1.DEPARTMENT = d.DEPARTMENT_ID 
LEFT JOIN EMPLOYEE e2 ON e1.DEPARTMENT = e2.DEPARTMENT AND e2.DOB > e1.DOB 
GROUP BY e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME 
ORDER BY e1.EMP_ID DESC
```

The query uses a self-join to compare ages within departments, with a LEFT JOIN to include employees who have no younger colleagues.

## Features
- Auto-executes on application startup
- WebClient for HTTP requests
- JWT authentication
- Clean service-layer architecture
