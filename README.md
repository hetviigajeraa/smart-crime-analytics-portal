# Smart Crime Analytics Portal - Spring Boot Backend

Enterprise REST API backend built with Java 21, Spring Boot 3.2.3, and MongoDB Atlas for the Smart Crime Analytics Portal.

## Architecture & Package Structure

This project follows standard MVC (Model-View-Controller) architecture:

```
com.smartcrime.portal
├── SmartCrimePortalApplication.java   # Spring Boot Main Entry Point
├── config/                            # CORS & Security Configuration
│   └── CorsConfig.java                # CORS mapping for http://localhost:5173
├── controller/                        # REST Controllers
│   ├── AuthController.java            # Auth endpoints (/api/v1/auth)
│   ├── UserController.java            # User management (/api/v1/users)
│   ├── FirController.java             # FIR management (/api/v1/firs)
│   ├── CrimeRecordController.java     # Crime records (/api/v1/crimes)
│   ├── CriminalProfileController.java # Suspect dossiers (/api/v1/criminals)
│   └── EvidenceController.java        # Digital evidence (/api/v1/evidence)
├── dto/                               # Data Transfer Objects & API Envelopes
│   ├── ApiResponse.java               # Standardized JSON response envelope
│   ├── UserDto.java
│   └── FirDto.java
├── exception/                         # Global Exception Handlers
│   ├── GlobalExceptionHandler.java    # @RestControllerAdvice handler
│   └── ResourceNotFoundException.java
├── model/                             # MongoDB Documents (@Document)
│   ├── User.java                      # users collection
│   ├── FIR.java                       # firs collection
│   ├── CrimeRecord.java               # crime_records collection
│   ├── CriminalProfile.java           # criminal_profiles collection
│   ├── EvidenceItem.java              # evidence_items collection
│   ├── Victim.java                    # victims collection
│   ├── Witness.java                   # witnesses collection
│   ├── InvestigationNote.java         # investigation_notes collection
│   ├── PatternAlert.java              # pattern_alerts collection
│   └── AuditLog.java                  # audit_logs collection
├── repository/                        # Spring Data MongoRepository Interfaces
│   ├── UserRepository.java
│   ├── FirRepository.java
│   ├── CrimeRecordRepository.java
│   ├── CriminalProfileRepository.java
│   ├── EvidenceRepository.java
│   ├── VictimRepository.java
│   ├── WitnessRepository.java
│   ├── InvestigationNoteRepository.java
│   ├── PatternAlertRepository.java
│   └── AuditLogRepository.java
└── service/                           # Service Layer Interfaces
    ├── UserService.java
    ├── FirService.java
    ├── CrimeRecordService.java
    ├── CriminalProfileService.java
    └── EvidenceService.java
```

## Running the Spring Boot Application

### Prerequisites
- JDK 21 (or Java 17)
- Maven 3.8+

### MongoDB Atlas Connection Setup
In `src/main/resources/application.properties`, configure your MongoDB Atlas connection URI:

```properties
spring.data.mongodb.uri=mongodb+srv://<username>:<password>@<cluster>.mongodb.net/smart_crime_db?retryWrites=true&w=majority
```

Or set the environment variable:
```bash
export MONGODB_URI="mongodb+srv://<username>:<password>@cluster0.example.mongodb.net/smart_crime_db?retryWrites=true&w=majority"
```

### Build & Run Commands

```bash
# Navigate to backend directory
cd backend

# Compile and package
mvn clean package

# Run Spring Boot server on port 8080
mvn spring-boot:run
```

## CORS Policy
CORS is pre-configured in `CorsConfig.java` to accept requests from:
- `http://localhost:5173` (Vite Default)
- `http://localhost:3000`
- `http://127.0.0.1:5173`
