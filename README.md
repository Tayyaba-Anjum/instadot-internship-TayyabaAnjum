# Hospital Management System

## Day 11 - Java Swing Project

## Overview

The Hospital Management System is a desktop-based Java Swing application developed to manage hospital operations efficiently. The system provides modules for patient management, doctor management, appointment scheduling, billing, reporting, and PDF invoice generation.

The project follows Object-Oriented Programming (OOP) principles and uses Java Collections, JTable, Exception Handling, File Handling, and MVC architecture concepts.

---

## Features

### Authentication Module
- Admin Login
- Username and Password Validation

### Patient Module
- Register Patient
- Update Patient
- Delete Patient
- Search Patient
- Display Patient Records using JTable

### Doctor Module
- Add Doctor
- Update Doctor Schedule
- Search Doctor
- Display Doctor Records using JTable

### Appointment Module
- Book Appointment
- Cancel Appointment
- Display Appointment Records using JTable

### Billing Module
- Generate Invoice
- Automatic Tax Calculation (18%)
- Payment Summary
- Display Invoice Records using JTable

### Reports Module
- Daily Patients Report
- Revenue Report
- Doctor Performance Report

### PDF Generation
- Generate Invoice as PDF
- Save PDF file locally
- Demonstrates File Handling using OpenPDF

---

## Technologies Used

- Java
- Java Swing
- JTable
- Maven
- OpenPDF
- Collections Framework (ArrayList)
- Exception Handling

---

## OOP Concepts Implemented

### Encapsulation
Used private fields with getters and setters in:
- Patient
- Doctor
- Appointment
- Invoice

### Inheritance
Can be extended for specialized hospital entities.

### Polymorphism
Methods designed for future extensibility.

### Abstraction
Business logic separated from GUI components.

---

## MVC Structure

### Model
- Patient.java
- Doctor.java
- Appointment.java
- Invoice.java

### View
- LoginPage.java
- HospitalManagementSystem.java

### Controller
- ActionListeners
- Event Handling Logic

---

## Project Structure

```text
src
└── main
    └── java
        └── org.example
            ├── LoginPage.java
            ├── HospitalManagementSystem.java
            ├── Patient.java
            ├── Doctor.java
            ├── Appointment.java
            └── Invoice.java
```

---

## Modules Workflow

### Step 1
Admin logs into the system.

### Step 2
Patient records are registered.

### Step 3
Doctor records are added.

### Step 4
Appointments are booked.

### Step 5
Invoices are generated.

### Step 6
Reports are generated.

### Step 7
Invoices can be exported as PDF files.

---

## Tax Calculation

```text
Tax = Consultation Fee × 18%
Total Amount = Fee + Tax
```

### Example

```text
Consultation Fee = 1000

Tax = 180

Total Amount = 1180
```

---

## Login Credentials

### Username

```text
admin
```

### Password

```text
1234
```

---

## Bonus Features

- PDF Invoice Generation
- Revenue Tracking
- Doctor Performance Analytics

---

## Exception Handling

Implemented for:

- Empty Fields
- Invalid Input
- Missing Records
- Search Failures
- Invoice Generation Errors
- PDF Export Errors

---

## How to Run

1. Open the project in IntelliJ IDEA.
2. Load Maven dependencies.
3. Run LoginPage.java.
4. Login using valid credentials.
5. Access all modules from the dashboard.

---

## Author

Tayyaba Anjum

Java Frontend Internship Project