# Student Management System

## Project Overview
A console-based Student Management System developed using Java, JDBC and MySQL. The application allows users to manage student records through a menu-driven interface.

## Features
- Add new students
- View student records
- Update student details
- Delete student records with confirmation
- MySQL database connectivity
- Menu-driven console interface
- Database password configuration using environment variables

## Technologies Used
- Core Java
- JDBC
- MySQL
- SQL
- Visual Studio Code

## Project Structure
- DBConnection.java
- AddStudent.java
- ViewStudents.java
- UpdateStudent.java
- DeleteStudent.java
- StudentManagementSystem.java
- database.sql
- .gitignore

## How to Run
1. Install Java JDK and MySQL.
2. Execute the database.sql file in MySQL.
3. Download MySQL Connector/J and place the JAR file inside the lib folder.
4. Configure the DB_PASSWORD environment variable.
5. Compile the Java files:

   javac -cp ".;lib/*" *.java

6. Run the application:

   java -cp ".;lib/*" StudentManagementSystem

## Concepts Used
- Object-Oriented Programming
- CRUD Operations
- Database Connectivity
- Exception Handling
- SQL Queries

## Author
Kanchari Uday Vinay Maharana
