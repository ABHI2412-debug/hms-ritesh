# Hospital Microservices (minimal starter)

Split from the monolithic `hospital-api` into small Spring Boot services.

## Architecture

```
Client  →  API Gateway (:8080)  →  Eureka (:8761)
              ├── PATIENT-SERVICE      (:8081) → MongoDB hospital_patient
              ├── DOCTOR-SERVICE       (:8082) → MongoDB hospital_doctor
              └── APPOINTMENT-SERVICE  (:8083) → MongoDB hospital_appointment
                      └── OpenFeign → Patient + Doctor services
```

## Services

| Service | Port | Eureka name |
|---------|------|-------------|
| eureka-server | 8761 | eureka-server |
| api-gateway | 8080 | api-gateway |
| patient-service | 8081 | PATIENT-SERVICE |
| doctor-service | 8082 | DOCTOR-SERVICE |
| appointment-service | 8083 | APPOINTMENT-SERVICE |

## Prerequisites

- JDK 17+
- Maven 3.9+
- MongoDB on `localhost:27017`

## Run all services together (Windows)

You do **not** need to start each service by hand. Use one of these from `hospital-microservices`:

| Script | What it does |
|--------|----------------|
| **`run_all.bat`** | **Recommended** — one double-click; starts all 5 in the background; logs in `logs/` |
| **`run_microservices.bat`** | Same stack, but opens 5 separate CMD windows (easy to see live output) |
| **`run_microservices.ps1`** | PowerShell version of `run_all.bat` (minimized windows + logs) |

```bat
run_all.bat
```

Stop everything:

```powershell
.\stop_microservices.ps1
```

Optional: visible Maven windows instead of minimized:

```powershell
.\run_microservices.ps1 -ShowWindows
```

**Prerequisites:** MongoDB on `localhost:27017`, JDK 17+, Maven on PATH or at `%USERPROFILE%\.maven\maven-3.9.16\`.

After ~30 seconds:

- Eureka: http://localhost:8761
- Gateway: http://localhost:8080/api/patients

### Manual start (only if debugging one service)

Or start manually in order:

1. `cd eureka-server && mvn spring-boot:run`
2. `cd patient-service && mvn spring-boot:run`
3. `cd doctor-service && mvn spring-boot:run`
4. `cd appointment-service && mvn spring-boot:run`
5. `cd api-gateway && mvn spring-boot:run`

## Test via Gateway

- Eureka dashboard: http://localhost:8761
- List patients: http://localhost:8080/api/patients
- List doctors: http://localhost:8080/api/doctors
- List appointments: http://localhost:8080/api/appointments

Create a patient first, then a doctor, then book an appointment (appointment service validates IDs via Feign).

## Not included (Phase 2+)

- Auth service / JWT
- Billing, Pharmacy, Notification
- MySQL (uses MongoDB per service DB name)
- Docker / Kubernetes

The JavaFX desktop app and monolithic `hospital-api` still work independently.
