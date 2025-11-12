# OOP Basics Lab (OOPBasicsLab_Atil_IsaacIsaiahD)

This repository contains the Java project for the OOP Basics Lab. This project demonstrates fundamental Object-Oriented Programming (OOP) concepts by implementing 5 different activities.

The project is split into two main files:
* `OOPBasicsLabJava.java`: The main program that runs all 5 activities.
* `ActivityClasses.java`: Contains the class definitions (`Student`, `Vehicle`, `BankAccount`, etc.) used by the main program.

## 🚀 Activities Implemented

### Activity 1: Create a Class and Object
* **Class:** `Student`
* **Description:** A basic class with `name`, `age`, and `grade` attributes. It includes a constructor to initialize these attributes and a `displayInfo()` method to print the student's details.

### Activity 2: Encapsulation and Getters/Setters
* **Class:** `StudentEncapsulated`
* **Description:** Demonstrates encapsulation by making all attributes `private`. It provides public `getter` (e.g., `getName()`) and `setter` (e.g., `setName()`) methods to safely access and modify the private data.

### Activity 3: Vehicle Class Example
* **Class:** `Vehicle`
* **Description:** A class representing a vehicle with `brand`, `model`, and `speed`. It includes an `accelerate(double increment)` method to increase speed and a `displayStatus()` method to print the vehicle's current state.

### Activity 4: Bank Account Simulation
* **Class:** `BankAccount`
* **Description:** A class that simulates a simple bank account. It has `private` attributes for `accountHolder` and `balance`. Key methods include `deposit(double amount)` and `withdraw(double amount)`. The main program uses a `Scanner` and a `while` loop to create an interactive menu for the user.

### Activity 5: Circle Geometry
* **Class:** `Circle`
* **Description:** An engineering-focused class with a `radius` attribute. It includes methods to calculate and return `getArea()` and `getCircumference()`, and a `displayDetails()` method to print all computed values.

## 💻 How to Run

### Using NetBeans
1.  Ensure both `OOPBasicsLabJava.java` and `ActivityClasses.java` are in the same package (e.g., `oopbasicslab.java`).
2.  Right-click
