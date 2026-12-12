Parking Slot Management System

1. Project Overview

The Parking Slot Management System is a Java-based application designed to simplify vehicle parking management. It helps manage vehicles, parking slots and parking records while maintaining data in a MySQL database.

2. Problem Statement

Manual parking management can lead to inefficient slot allocation, difficulty tracking parked vehicles and inaccurate parking records. This project aims to provide a structured system to manage parking operations efficiently.

3. Features

Vehicle registration and management.

Add, view, update and delete vehicle records.

Parking slot management.

Automatic parking slot allocation through parking logic.

Track vehicle entry and exit records.

Store parking information in a MySQL database.

Validate vehicle numbers and vehicle types.

Detect duplicate vehicle numbers.

Calculate and store parking fees.

4. Technologies Used

Programming Language: Java

Database: MySQL

Database Connectivity: JDBC

Concepts: Object-Oriented Programming, Collections, CRUD Operations and Validation

Development Tools: Visual Studio Code, MySQL Workbench

Version Control: Git and GitHub

5. Database Structure

The project uses three relational database tables:

Vehicles

vehicle_id

vehicle_number

vehicle_type

Parking Slots

slot_id

slot_number

slot_type

occupied

Parking Records

record_id

vehicle_id

slot_id

entry_time

exit_time

parking_fee

6. Project Structure

Parking Slot Manager/
│
├── src/
│   ├── Main.java
│   ├── Vehicle.java
│   ├── ParkingSlot.java
│   ├── ParkingRecord.java
│   ├── ParkingManager.java
│   ├── DatabaseConnection.java
│   ├── VehicleDAO.java
│   ├── ParkingSlotDAO.java
│   ├── ParkingRecordDAO.java
│   ├── Validation.java
│   └── Test files
│
├── lib/
│   └── mysql-connector-j-26.7.0.jar
│
├── .gitignore
└── README.md

7. Setup and Execution

Install Java JDK and MySQL.

Create a database named parking_management.

Create the required database tables.

Add the MySQL Connector/J library to the lib folder.

Configure database credentials in a local db.properties file.

Compile the Java files using the MySQL connector.

Run the required Java class.

8. Learning Outcomes

Practical implementation of Java OOP concepts.

Working with collections and data structures.

Implementing CRUD operations.

Connecting Java applications to MySQL using JDBC.

Database design and relational data management.

Input validation and error handling.

Git and GitHub version control.

9. Project Status

Core Java models, parking logic, CRUD operations, database connectivity, validation and database integration for vehicles, parking slots and parking records have been implemented.