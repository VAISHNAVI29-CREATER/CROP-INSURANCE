# Agricultural Crop Insurance and Loss Assessment System — Backend

This is the backend for your **Spring Boot Setup → Backend Development I & II → API Testing**
phase, built from your SRS document.

## Project Structure

```
crop-insurance-backend/
├── pom.xml
├── postman/
│   └── Crop_Insurance_API.postman_collection.json
└── src/
    ├── main/
    │   ├── java/com/examly/springapp/
    │   │   ├── SpringappApplication.java       (main class)
    │   │   ├── entity/
    │   │   │   ├── User.java
    │   │   │   ├── Policy.java
    │   │   │   ├── LossNotification.java
    │   │   │   ├── SurveyAssignment.java
    │   │   │   └── Claim.java
    │   │   ├── repository/
    │   │   │   ├── UserRepository.java
    │   │   │   ├── PolicyRepository.java
    │   │   │   ├── LossNotificationRepository.java
    │   │   │   ├── SurveyAssignmentRepository.java
    │   │   │   └── ClaimRepository.java
    │   │   ├── service/
    │   │   │   ├── UserService.java (+ impl)
    │   │   │   ├── PolicyService.java (+ impl)
    │   │   │   ├── LossNotificationService.java (+ impl)
    │   │   │   ├── SurveyAssignmentService.java (+ impl)
    │   │   │   ├── ClaimService.java (+ impl)
    │   │   │   └── ValidationUtil.java
    │   │   ├── controller/
    │   │   │   ├── UserController.java
    │   │   │   ├── PolicyController.java
    │   │   │   ├── LossNotificationController.java
    │   │   │   ├── SurveyAssignmentController.java
    │   │   │   └── ClaimController.java
    │   │   └── exception/
    │   │       ├── InvalidNameException.java
    │   │       ├── InvalidPhoneException.java
    │   │       ├── DuplicateClaimException.java
    │   │       ├── UnauthorisedAccessException.java
    │   │       ├── ResourceNotFoundException.java
    │   │       └── GlobalExceptionHandler.java
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/com/examly/springapp/   (add your unit tests here)
```

## 1. Prerequisites

- **Java 17+** (`java -version` to check)
- **Maven** (bundled via `mvnw` if you generate the wrapper, or install separately)
- **MariaDB** running locally on port 3306
- **VS Code** with these extensions:
  - Extension Pack for Java (Microsoft)
  - Spring Boot Extension Pack (VMware)
  - (Optional) Postman extension, or use the desktop Postman app

## 2. Database Setup

Create the database in MariaDB before running the app:

```sql
CREATE DATABASE crop_insurance_db;
```

`application.properties` is set up  on `localhost:3306`, matching
your existing project setup — update it if yours differs. `spring.jpa.hibernate.ddl-auto=update`
means Hibernate will auto-create all 5 tables (users, policies, loss_notifications,
survey_assignments, claims) on first run — you don't need to write SQL DDL yourself.

Once the app is running, Swagger UI is available at `http://localhost:8080/swagger-ui.html`
for interactive API docs alongside the Postman collection.

## 3. Opening in VS Code

1. Open the `crop-insurance-backend` folder in VS Code (`File → Open Folder`).
2. Let the Java extension index the project (watch the bottom status bar).
3. Open `SpringappApplication.java` and click **Run** above the `main` method
   (or use the Spring Boot Dashboard extension → click the play icon).
4. Confirm in the terminal you see: `Tomcat started on port(s): 8080`.

## 4. Testing the APIs (Postman)

1. Open Postman (desktop app or VS Code extension).
2. Import `postman/Crop_Insurance_API.postman_collection.json`
   (`File → Import` → select the file).
3. The collection has 5 folders — **Users, Policies, Loss Notifications,
   Survey Assignments, Claims** — each with Create/Read/Update/Delete requests
   ready to run against `http://localhost:8080`.
4. Suggested test order (respects foreign keys):
   `Create User → Enroll Policy → File Loss Notification → Assign Survey →
   Submit Survey → Initiate Claim → Approve Claim → Disburse Claim`

## 5. What's implemented in this phase

| SRS Item | Where |
|---|---|
| Project Structure | Package layout above (Controller → Service → Repository → Entity, per SRS §3.6.4) |
| PostgreSQL Connection | `application.properties` |
| Entity Classes | `entity/` — matches SRS §3.4 & Appendix B exactly (Users, Policies, LossNotifications, SurveyAssignments, Claims) |
| Repositories | `repository/` — Spring Data JPA interfaces |
| Services, CRUD APIs | `service/`, `controller/` — full CRUD + the workflow endpoints from Appendix H (enroll, file notification, assign/submit survey, initiate/approve/disburse claim) |
| Validation | `ValidationUtil.java` — name (alphabetic-only) and phone (exactly 10 digits) rules from Appendix C |
| Exception Handling | `exception/` — the 5 custom exceptions from Appendix E + a `GlobalExceptionHandler` returning clean JSON errors instead of stack traces |
| Postman Collection | `postman/Crop_Insurance_API.postman_collection.json` |
| API Documentation | This README's endpoint table below, plus SRS Appendix H |

## 6. API Endpoint Summary (from SRS Appendix H)

**Policy Management**
- `POST /api/policies/enroll`
- `GET /api/policies/{id}`
- `GET /api/policies/farmer/{id}`
- `GET /api/policies`, `PUT /api/policies/{id}`, `DELETE /api/policies/{id}`

**Loss Notifications**
- `POST /api/loss-notifications`
- `GET /api/loss-notifications/{id}`
- `GET /api/loss-notifications/policy/{policyId}`
- `GET /api/loss-notifications`, `PUT /api/loss-notifications/{id}`, `DELETE /api/loss-notifications/{id}`

**Survey and Claims**
- `POST /api/survey-assignments`
- `PUT /api/survey-assignments/{id}/submit`
- `POST /api/claims/initiate`
- `PUT /api/claims/{id}/approve`
- `PUT /api/claims/{id}/disburse`

**Users**
- `POST /api/users`, `GET /api/users/{id}`, `GET /api/users`,
  `PUT /api/users/{id}`, `DELETE /api/users/{id}`

## 7. Next Steps (not in this phase)

- JWT authentication / login (FR1–FR3) — belongs to your earlier "Project Structure" /
  future security phase if not already done
- React frontend integration (your later phases: React Setup & Routing, Frontend Development,
  Frontend-Backend Integration)
- Unit tests with JUnit 5 + Mockito (target 85% coverage per SRS §3.7)

## 8. Adding Lombok Support in VS Code

If `@Data`/`@NoArgsConstructor` annotations show red squiggly errors:
1. Install the **Lombok Annotations Support for VS Code** extension.
2. `Ctrl+Shift+P` → "Java: Clean Java Language Server Workspace" → reload.
