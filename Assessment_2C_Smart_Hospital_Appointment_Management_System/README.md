# Smart Hospital Appointment Management System

A console-based Java application to manage hospital doctors, patients, appointments, and generate hospital reports.

## Features

- Display and search doctors.
- Search patients by ID.
- Filter and sort doctors by consultation fees.
- Book and cancel appointments.
- Prevent duplicate doctor appointments.
- Search appointments by ID.
- View today's appointments.
- Generate hospital analytics and revenue reports.
- Generate reports asynchronously.

## Technologies Used

- Java 21
- Core Java
- Java Records
- Stream API
- Lambda Expressions
- Functional Interfaces
- Optional
- Java Date and Time API
- ExecutorService and CompletableFuture

## Project Structure

```text
SmartHospital/
└── src/
    └── SMART_HOSPITAL/
        ├── Main.java
        ├── Doctor.java
        ├── Patient.java
        ├── Appointment.java
        ├── BookingResult.java
        ├── HospitalService.java
        └── ReportService.java
```

## How to Run

1. Install JDK 21.
2. Open the project in IntelliJ IDEA.
3. Configure JDK 21.
4. Open `Main.java`.
5. Run the `main()` method.

## Application Menu

1. Display All Doctors
2. Search Doctor By Specialization
3. Search Patient By ID
4. Book Appointment
5. Display All Appointments
6. Search Appointment By ID
7. Cancel Appointment
8. Display Today's Appointments
9. Generate Hospital Report
10. Generate Async Report
11. Exit

## Note

This project uses predefined doctor and patient records and stores appointments in memory during application execution.

Developed as part of the Java Full Stack Training Assessment.
