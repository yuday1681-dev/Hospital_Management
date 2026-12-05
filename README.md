# Hospital Management System

A backend application developed using Java and Spring Boot for managing doctor, patient, and receptionist information.

## 1. Overview

The Hospital Management System is a REST API-based backend application developed using Spring Boot, Spring Data JPA, Hibernate, and PostgreSQL.

The application allows doctors and receptionists to be registered and enables patient registration by associating each patient with an existing doctor and receptionist.

The project focuses on implementing REST APIs, database relationships, object-relational mapping, and layered architecture using Spring Boot.

## 2. Features

- Register doctors with their names and specializations.
- Register receptionists.
- Register patients with their names and disease information.
- Associate patients with existing doctors.
- Associate patients with existing receptionists.
- Validate doctor and receptionist IDs before saving a patient.
- Retrieve doctor records by specialization through a custom repository query method.

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot | Backend application framework |
| Spring Web | REST API development |
| Spring Data JPA | Database access and persistence |
| Hibernate | Object-relational mapping |
| PostgreSQL | Relational database |
| Maven | Dependency and build management |

## 4. Project Architecture

The application follows a layered architecture to separate request handling, business logic, database operations, and data representation.

```text
Client / Postman
       |
       v
Controller Layer
       |
       v
Service Layer
       |
       v
Repository Layer
       |
       v
PostgreSQL Database
```

### Controller Layer

The controller layer handles incoming HTTP requests and exposes REST API endpoints.

Controllers in the project:

- DoctorController
- PatientController
- ReceptionistController

### Service Layer

The service layer contains the application's business logic.

Responsibilities include:

- Saving doctor records.
- Saving receptionist records.
- Registering patients.
- Finding the doctor and receptionist associated with a patient.
- Checking whether the referenced records exist before saving a patient.

### Repository Layer

The repository layer communicates with PostgreSQL through Spring Data JPA.

Repositories in the project:

- DoctorRepository
- PatientRepository
- ReceptionistRepository

The repositories extend `JpaRepository`, which provides standard database operations such as saving, finding, updating, and deleting records.

A custom method is also defined in `DoctorRepository`:

```java
Doctor findBySpecialization(String specialization);
```

### Entity Layer

The entity layer represents the database entities and defines their relationships.

Entities in the project:

- Doctor
- Patient
- Receptionist

## 5. Entity Classes and Database Design

### Doctor Entity

The Doctor entity represents doctors registered in the hospital system.

**Attributes:**

| Field | Description |
|---|---|
| `id` | Unique doctor ID |
| `name` | Doctor's name |
| `specialization` | Doctor's medical specialization |
| `patients` | List of patients associated with the doctor |

The ID is generated automatically using `GenerationType.IDENTITY`.

**Relationship:**

```java
@OneToMany(mappedBy = "doctor")
private List<Patient> patients;
```

One doctor can be associated with multiple patients.

### Receptionist Entity

The Receptionist entity represents receptionists registered in the system.

**Attributes:**

| Field | Description |
|---|---|
| `id` | Unique receptionist ID |
| `name` | Receptionist's name |
| `patients` | List of patients associated with the receptionist |

**Relationship:**

```java
@OneToMany(mappedBy = "receptionist")
private List<Patient> patients;
```

One receptionist can handle multiple patients.

### Patient Entity

The Patient entity stores patient-related information.

**Attributes:**

| Field | Description |
|---|---|
| `id` | Unique patient ID |
| `name` | Patient's name |
| `disease` | Patient's disease |
| `doctor` | Doctor associated with the patient |
| `receptionist` | Receptionist associated with the patient |

**Relationships:**

```java
@ManyToOne
private Doctor doctor;

@ManyToOne
private Receptionist receptionist;
```

Each patient is associated with one doctor and one receptionist through these relationships.

## 6. Entity Relationships

The project implements the following relationships using JPA annotations:

| Relationship | Entity Mapping | Description |
|---|---|---|
| Doctor - Patient | One-to-Many | One doctor can have multiple patients |
| Patient - Doctor | Many-to-One | Multiple patients can be associated with one doctor |
| Receptionist - Patient | One-to-Many | One receptionist can handle multiple patients |
| Patient - Receptionist | Many-to-One | Multiple patients can be associated with one receptionist |

The Patient entity owns both Many-to-One relationships.

The `mappedBy` attribute in Doctor and Receptionist refers to the corresponding fields in the Patient entity.

This allows Hibernate to manage the entity relationships and foreign keys.

## 7. Data Transfer Object (DTO)

### PatientRequest

The `PatientRequest` class is used to receive patient registration information from API requests.

It contains:

| Field | Data Type | Description |
|---|---|---|
| `name` | String | Patient's name |
| `disease` | String | Patient's disease |
| `doctorId` | Integer | ID of the assigned doctor |
| `receptionistId` | Integer | ID of the assigned receptionist |

Instead of receiving complete Doctor and Receptionist objects, the API receives their IDs.

The service layer uses these IDs to retrieve the corresponding database records.

## 8. REST API Documentation

The following endpoints are implemented in the controllers.

### 1. Register Doctor

**Endpoint:**

```http
POST /doctor
```

**Description:**

Registers a new doctor in the hospital system.

**Sample Request:**

```json
{
  "name": "Dr. Rahul",
  "specialization": "Cardiology"
}
```

### 2. Register Receptionist

**Endpoint:**

```http
POST /receptionist
```

**Description:**

Registers a new receptionist.

**Sample Request:**

```json
{
  "name": "Priya"
}
```

### 3. Register Patient

**Endpoint:**

```http
POST /patient
```

**Description:**

Registers a patient and associates the patient with an existing doctor and receptionist.

**Sample Request:**

```json
{
  "name": "Amit",
  "disease": "Fever",
  "doctorId": 1,
  "receptionistId": 1
}
```

**Business Logic:**

When a patient registration request is received:

1. The application receives the patient details through `PatientRequest`.
2. It retrieves the doctor using the provided doctor ID.
3. If the doctor does not exist, a `RuntimeException` is thrown with the message `Doctor not found`.
4. It retrieves the receptionist using the provided receptionist ID.
5. If the receptionist does not exist, a `RuntimeException` is thrown with the message `Receptionist not found`.
6. A new Patient object is created.
7. The patient's name and disease are assigned.
8. The Doctor and Receptionist objects are associated with the Patient.
9. The Patient is saved using `patientRepository.save()`.

This ensures that patient registration references existing doctor and receptionist records.

## 9. Database Configuration

The application uses PostgreSQL as its relational database.

Database credentials are configured through environment variables instead of being hardcoded into the application.

Configure the following variables on your local machine:

| Variable | Description | Example |
|---|---|---|
| `DB_URL` | PostgreSQL connection URL | `jdbc:postgresql://localhost:5432/postgres` |
| `DB_USERNAME` | PostgreSQL username | `postgres` |
| `DB_PASSWORD` | PostgreSQL password | Configure privately on your machine |

The application reads these variables through `application.properties`.

```properties
spring.datasource.driver-class-name=org.postgresql.Driver
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

**Security:** Never commit actual database passwords or credentials to a public GitHub repository.

## 10. Installation and Execution

### Prerequisites

- Java JDK 17
- PostgreSQL
- Maven
- Spring Tool Suite, IntelliJ IDEA, or another Java IDE
- Postman (for API testing)

### Step 1: Clone the Repository

```bash
git clone https://github.com/yuday1681-dev/Hospital_Management.git
```

### Step 2: Navigate to the Project

```bash
cd Hospital_Management
```

### Step 3: Configure the Database

Create the PostgreSQL database and configure the required environment variables:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

### Step 4: Run the Application

Using the Maven Wrapper on Windows:

```cmd
mvnw.cmd spring-boot:run
```

Alternatively, open the project in Spring Tool Suite and run the main Spring Boot application class.

### Step 5: Test the APIs

Use Postman to send POST requests to the endpoints documented above.

## 11. Learning Outcomes

This project helped me work with:

- Developing REST APIs using Spring Boot.
- Implementing layered architecture.
- Understanding dependency injection.
- Using Spring Data JPA repositories.
- Mapping Java classes to database tables using Hibernate.
- Implementing One-to-Many and Many-to-One relationships.
- Handling entity relationships during patient registration.
- Connecting a Spring Boot application with PostgreSQL.
- Managing database credentials through environment variables.

## 12. Future Improvements

Potential enhancements for the project include:

- Implementing GET, PUT, and DELETE APIs.
- Adding appointment scheduling.
- Implementing patient search and retrieval.
- Adding input validation and global exception handling.
- Introducing authentication and role-based authorization.
- Adding automated unit and integration tests.

Author-uday kumar

**Uday Kumar**

GitHub: [yuday1681-dev](https://github.com/yuday1681-dev)
