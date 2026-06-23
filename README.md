# Hotel Management System

## Day 10 - Java Swing Project

## Overview

The Hotel Management System is a desktop application developed using Java Swing. It helps manage hotel operations such as customer registration, room management, room booking, check-in, check-out, room availability checking, customer search, and bill generation.

The application follows Object-Oriented Programming (OOP) principles and provides a user-friendly graphical interface using Java Swing components.

---

## Features

### Login Module
- Secure login screen
- Username and password validation

### Customer Management
- Register Customer
- Search Customer
- Delete Customer
- Display customer records using JTable

### Room Management
- Add Room
- Check Room Availability
- Display room records using JTable
- Track room occupancy status

### Booking Management
- Check-In Customer
- Check-Out Customer
- Create Booking Records
- Display booking details using JTable

### Billing System
- Automatic bill generation
- Bill calculated based on number of stay days
- Display bill details using dialog box

### Data Display
- Dynamic JTable integration
- Real-time updates after every operation

### Validation & Exception Handling
- Required field validation
- Numeric field validation
- Room availability validation
- Customer existence validation
- Exception handling using try-catch blocks

---

## Technologies Used

- Java
- Java Swing
- JTable
- DefaultTableModel
- Maven
- Object-Oriented Programming (OOP)

---

## OOP Concepts Implemented

### Encapsulation
Used private fields with getters and setters in:
- Customer
- Room
- Booking

### Inheritance
- HotelCustomer extends Customer

### Polymorphism
- Bill calculation method implemented in Booking class and designed for extension

---

## Project Structure

```text
src
└── main
    └── java
        └── org.example
            ├── LoginPage.java
            ├── HotelManagementSystem.java
            ├── Customer.java
            ├── HotelCustomer.java
            ├── Room.java
            └── Booking.java
```

---

## Functional Workflow

### Step 1
User logs into the system.

### Step 2
Customer records are registered.

### Step 3
Rooms are added and marked as available.

### Step 4
Customer checks into a room.

### Step 5
Room status changes from Available to Occupied.

### Step 6
Bill is generated based on stay duration.

### Step 7
Customer checks out.

### Step 8
Room status changes back to Available.

---

## Bill Calculation

```text
Bill = Number of Days × 2000
```

Example:

```text
Days = 3
Bill = 3 × 2000 = 6000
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

## How to Run

1. Open the project in IntelliJ IDEA.
2. Build the Maven project.
3. Run LoginPage.java.
4. Enter valid credentials.
5. Access the Hotel Management Dashboard.

---

## Author

Tayyaba Anjum

Java Frontend Internship Project