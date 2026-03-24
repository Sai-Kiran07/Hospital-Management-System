# Hospital Management System - Spring Boot

## Quick Start

### 1. Run the Application
```bash
cd HospitalManagementSystem
./mvnw spring-boot:run
```

### 2. Access Swagger UI
```
http://localhost:3000/swagger-ui.html
```

### 3. Access H2 Console (Database)
```
http://localhost:3000/h2-console

JDBC URL: jdbc:h2:mem:hospitaldb
Username: sa
Password: (leave empty)
```

## Features

- ✅ Patient Management (7 APIs)
- ✅ Doctor Management (8 APIs)
- ✅ Department Management (7 APIs)
- ✅ Appointment Management (10 APIs)
- ✅ Medicine Inventory (10 APIs)
- ✅ Billing & Payment (9 APIs)

**Total: 51+ REST APIs**

## Key Features

1. **Doctor Availability Check** - Prevents double booking
2. **Auto Bill Calculation** - Calculates total automatically
3. **Bed Management** - Allocate/release beds with capacity tracking
4. **Stock Alerts** - Low stock and expiry tracking
5. **Revenue Analytics** - Total revenue and pending payments

## Tech Stack

- Java 21
- Spring Boot 4.0.3
- H2 Database (In-Memory)
- Swagger/OpenAPI
- Lombok

## Configuration

- **Port:** 3000
- **Database:** H2 (In-Memory)
- **SQL Logs:** Disabled
- **Sample Data:** Auto-loaded on startup

## Test APIs

```bash
# Get all patients
curl http://localhost:3000/api/patients

# Create patient
curl -X POST http://localhost:3000/api/patients \
  -H "Content-Type: application/json" \
  -d '{"name":"John","age":30,"gender":"Male","email":"john@test.com","phone":"9876543210","bloodGroup":"O+"}'
```

---

**Developed by: Sai**
