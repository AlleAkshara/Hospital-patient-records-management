# Hospital Patient Records Management System

A Java web application for managing patients, doctors, appointments and medical records. It is built with Servlets, JSP and JDBC on a layered architecture, with MySQL as the database.

## Features

| Module | Capabilities |
|---|---|
| Authentication | User registration, login, logout and session-based access control |
| Dashboard | Central navigation to patients, doctors and appointments |
| Patients | Register patients and view patient records |
| Doctors | View the doctor directory (adding a doctor is supported by the servlet, with no form in the UI yet) |
| Appointments | Book appointments and view the appointment list |
| Medical Records | Record diagnosis, treatment and medicines, and view history (available at `/medical-records`) |

On startup, the application creates a default admin account if one does not exist.

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Web | Java Servlets (`javax.servlet`, web module 4.0) |
| Views | JSP, JSTL 1.2, HTML, CSS |
| Database | MySQL |
| Data access | JDBC (MySQL Connector/J 9.7.0) |
| Server | Apache Tomcat 9 |
| IDE | Eclipse (Dynamic Web Project) |

## Architecture

```
JSP views → Servlets (controllers) → Services → DAOs → MySQL
```

## Project Structure

```
Hospital_Patient_Records_management/
└── src/main/
    ├── java/com/demo/
    │   ├── bootstrap/    # Default admin setup
    │   ├── controller/   # Servlets
    │   ├── dao/          # Database access
    │   ├── exceptions/   # Custom exceptions
    │   ├── filter/       # Authentication filter
    │   ├── model/        # Domain objects
    │   ├── service/      # Business logic and validation
    │   └── util/         # Database connection
    └── webapp/
        ├── WEB-INF/      # Views, libraries, web.xml
        ├── css/
        ├── index.jsp
        ├── login.jsp
        └── register.jsp
```

## Getting Started

### Prerequisites

- JDK 21
- Apache Tomcat 9
- MySQL Server
- Eclipse IDE for Enterprise Java and Web Developers

### 1. Create the database

Create a MySQL database named `hospital_management` with the tables the application uses.

### 2. Configure the connection

Set your MySQL URL, username and password in `src/main/java/com/demo/util/DBConnection.java`.

### 3. Run the application

1. In Eclipse, choose **File → Import → Existing Projects into Workspace**.
2. Add an Apache Tomcat 9 server.
3. Right-click the project and choose **Run As → Run on Server**.
4. Open `http://localhost:8080/Hospital_Patient_Records_management/`.

Default login: `admin` / `admin123` (for local development only).

## Known Limitations

This is a learning project and is not ready for real patient data.

- Passwords are stored in plain text.
- Database credentials are hardcoded.
- `/medical-records` is not covered by the authentication filter.
- User input is displayed without output escaping.

## Future Enhancements

- Password hashing and role-based access control
- Edit, delete and search screens
- A form for adding doctors
- Externalized database configuration
