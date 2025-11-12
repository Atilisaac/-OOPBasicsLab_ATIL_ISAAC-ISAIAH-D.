/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopbasicslab.java; // <-- MUST MATCH YOUR MAIN FILE

/**
 * FILE 2: THE SECOND FILE (CLASS DEFINITIONS)
 *
 * NOTE: The "public class ActivityClasses" wrapper has been REMOVED.
 * This is the correct way to do it.
 */

/**
 * 🧑‍🎓 Class for Activity 1: Student
 */
class Student {
    // Attributes
    String name;
    int age;
    double grade;

    // Constructor
    public Student(String name, int age, double grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    // Method
    public void displayInfo() {
        System.out.println("  Name: " + name);
        System.out.println("  Age: " + age);
        System.out.println("  Grade: " + grade);
    }
}

/**
 * 🔒 Class for Activity 2: Encapsulation
 * (Named differently to avoid conflict with Activity 1)
 */
class StudentEncapsulated {
    // Private attributes
    private String name;
    private int age;
    private double grade;

    // Constructor
    public StudentEncapsulated(String name, int age, double grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    // Getter methods
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getGrade() { return grade; }

    // Setter methods
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setGrade(double grade) { this.grade = grade; }
    
    // Display method
    public void displayInfo() {
        System.out.println("  Name: " + name);
        System.out.println("  Age: " + age);
        System.out.println("  Grade: " + grade);
    }
}

/**
 * 🚗 Class for Activity 3: Vehicle
 */
class Vehicle {
    // Attributes
    String brand;
    String model;
    double speed;

    // Constructor
    public Vehicle(String brand, String model, double speed) {
        this.brand = brand;
        this.model = model;
        this.speed = speed;
    }

    // Method to accelerate
    public void accelerate(double increment) {
        this.speed += increment;
        System.out.println("  After accelerating by " + increment + " km/h: " + this.speed + " km/h");
    }

    // Method to display status
    public void displayStatus() {
        System.out.println("  Brand: " + brand);
        System.out.println("  Model: " + model);
        System.out.println("  Speed: " + speed + " km/h");
    }
}

/**
 * 🏦 Class for Activity 4: Bank Account
 */
class BankAccount {
    // Attributes (made private for good practice)
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Getter for account holder (used in main)
    public String getAccountHolder() { return accountHolder; }
    
    // Method to deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("  Deposited: " + amount);
            displayBalance();
        } else {
            System.out.println("  Deposit amount must be positive.");
        }
    }

    // Method to withdraw
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("  Withdrawn: " + amount);
            displayBalance();
        } else if (amount > balance) {
            System.out.println("  Insufficient funds. Withdrawal failed.");
        } else {
            System.out.println("  Withdrawal amount must be positive.");
        }
    }

    // Method to display balance
    public void displayBalance() {
        System.out.println("  Current Balance: " + balance);
    }
}

/**
 * 📐 Class for Activity 5: Circle
 */
class Circle {
    // Attribute (made private for good practice)
    private double radius;

    // Constructor
    public Circle(double radius) {
        this.radius = radius;
    }

    // Method to get Area
    public double getArea() { return Math.PI * radius * radius; }

    // Method to get Circumference
    public double getCircumference() { return 2 * Math.PI * radius; }

    // Method to display all details
    public void displayDetails() {
        System.out.println("  Radius: " + radius);
        // Use printf to format to 2 decimal places
        System.out.printf("  Area: %.2f\n", getArea());
        System.out.printf("  Circumference: %.2f\n", getCircumference());
    }
}

// Notice there is NO closing "}" for ActivityClasses