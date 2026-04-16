# Employee Management System

A Java-based **Employee Management System** built using **JDBC and MySQL**.
The system allows users to perform CRUD operations (Create, Read, Update, Delete) on employee records stored in a MySQL database.

---

## Features

* Add Employee
* View All Employees
* Update Employee Salary
* Delete Employee
* Search Employee by ID

---

## Technologies Used

* Java
* JDBC
* MySQL
* Eclipse IDE
* Git & GitHub

---

## Project Structure

employee-management-system
│
├── src
│   └── ems
│       ├── DBConnection.java
│       ├── Employee.java
│       ├── EmployeeDAO.java
│       └── Main.java
│
└── README.md

---

## Database Setup

Create database:

```sql
CREATE DATABASE ems;
```

Create table:

```sql
CREATE TABLE employees(
id INT PRIMARY KEY AUTO_INCREMENT,
name VARCHAR(50),
department VARCHAR(50),
salary DOUBLE,
email VARCHAR(100)
);
```

---

## How to Run

1. Install MySQL
2. Create database **ems**
3. Update MySQL password in `DBConnection.java`
4. Run `Main.java`

---



Parthiva Gawade
IT Engineering Student
