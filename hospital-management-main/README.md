# Hospital Management System

A Java-based Hospital Management System with a JavaFX desktop dashboard, MongoDB-backed CRUD operations, and a Spring Boot microservices stack with Eureka service discovery and an API Gateway.

## Features

- JavaFX desktop UI for patients, doctors, and appointments
- Modern medical dashboard with metrics, doctor cards, and appointment summaries
- MongoDB integration for patient, doctor, and appointment data
- Spring Boot REST API module for monolithic API usage
- Microservices architecture with:
  - Eureka Discovery Server
  - API Gateway
  - Patient Service
  - Doctor Service
  - Appointment Service
- Legacy SQLite support and database utilities retained for reference

## Project Structure

```text
.
├── HospitalManagementFX.java        # Main JavaFX desktop app
├── DashboardView.java               # Dashboard screen UI
├── PatientsView.java                # Patient management UI
├── DoctorsView.java                 # Doctor management UI
├── AppointmentsView.java            # Appointment management UI
├── ApiClient.java                   # MongoDB client wrapper
├── HospitalDatabase.java            # Legacy SQLite bootstrap
├── HospitalRepository.java          # Legacy repository implementation
├── hospital-api/                    # Spring Boot monolithic REST API
├── hospital-microservices/          # Eureka + gateway + services
├── sqlite-javafx-app/               # SQLite JavaFX reference app
├── theme/                           # Shared JavaFX theme files
├── components/                      # JavaFX component styles
├── data/                            # Local database/data files
└── run_hospital.bat                 # Windows launcher for the desktop app
```

## Tech Stack

- Java 17+
- JavaFX
- Maven
- MongoDB
- Spring Boot 3.3.x
- Spring Cloud Netflix Eureka
- Spring Cloud Gateway
- SQLite JDBC, retained as a local/reference option

## Prerequisites

- JDK 17 or newer
- Maven 3.9 or newer
- MongoDB running locally on `localhost:27017`, or a MongoDB Atlas URI
- Windows PowerShell or Command Prompt for the included scripts

## Environment Setup

Create a `.env` file from the example:

```bat
copy .env.example .env
```

Update values as needed:

```env
MONGO_URI=mongodb://localhost:27017
MONGO_DATABASE=hospital_management
MONGO_PATIENTS_COLLECTION=patients
MONGO_DOCTORS_COLLECTION=doctors
MONGO_APPOINTMENTS_COLLECTION=appointments
```

Do not commit real database credentials or production connection strings.

## Run the JavaFX Desktop App

Recommended on Windows:

```bat
run_hospital.bat
```

Or run with Maven:

```bat
mvn -f pom.xml -Dhospital.mongo.uri="mongodb://localhost:27017" -Dhospital.mongo.database="hospital_management" clean javafx:run
```

The desktop app opens the hospital dashboard and lets you manage patients, doctors, and appointments.

## Run the Microservices Stack

From the microservices folder:

```powershell
cd hospital-microservices
.\run_microservices.ps1
```

Or use the batch launcher:

```bat
cd hospital-microservices
run_all.bat
```

Stop the services:

```powershell
.\stop_microservices.ps1
```

## Microservices Ports

| Service | Port | Eureka Name |
| --- | ---: | --- |
| Eureka Server | 8761 | `eureka-server` |
| API Gateway | 8080 | `api-gateway` |
| Patient Service | 8081 | `PATIENT-SERVICE` |
| Doctor Service | 8082 | `DOCTOR-SERVICE` |
| Appointment Service | 8083 | `APPOINTMENT-SERVICE` |

After startup, open:

- Eureka dashboard: `http://localhost:8761`
- Gateway base URL: `http://localhost:8080`

## API Endpoints

Through the API Gateway:

```text
GET    /api/patients
GET    /api/patients/{id}
POST   /api/patients
DELETE /api/patients/{id}

GET    /api/doctors
GET    /api/doctors/{id}
POST   /api/doctors
DELETE /api/doctors/{id}

GET    /api/appointments
POST   /api/appointments
DELETE /api/appointments/{id}
```

Example patient request:

```json
{
  "name": "Ritesh Bhogekar",
  "age": 24,
  "gender": "Male",
  "contact": "9876543210"
}
```

Example appointment request:

```json
{
  "patientId": 1,
  "doctorId": 1,
  "scheduledAt": "2026-06-01 10:00"
}
```

## Eureka Readiness

The Eureka server is configured and ready in `hospital-microservices/eureka-server`:

- `@EnableEurekaServer` is enabled
- Server runs on port `8761`
- Services register using `http://localhost:8761/eureka`
- API Gateway routes use `lb://PATIENT-SERVICE`, `lb://DOCTOR-SERVICE`, and `lb://APPOINTMENT-SERVICE`

Start Eureka before the services, or use the provided microservices scripts which handle startup order.

## Build

Compile the root JavaFX project:

```bat
mvn -DskipTests compile
```

Build a microservice:

```bat
cd hospital-microservices\patient-service
mvn clean package
```

## Notes

- The root JavaFX app can run independently of the microservices stack.
- The microservices stack expects MongoDB to be reachable.
- The older `README` file is vendor text from MySQL Connector/J; use this `README.md` for project documentation.
- Legacy SQLite files are retained for reference and local experimentation.

## License

See `LICENSE` for bundled license details.
