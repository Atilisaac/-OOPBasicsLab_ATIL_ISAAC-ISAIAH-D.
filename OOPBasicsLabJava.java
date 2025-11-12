/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package oopbasicslab.java;
import java.util.Scanner;
/**
 *
 * @author ATIL_CPE112
 */
public class OOPBasicsLabJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // --- 🚀 ACTIVITY 1: Create a Class and Object ---
        System.out.println("--- Activity 1: Student Class ---");
        // This uses the "Student" class from your *other* file
        Student student1 = new Student("John", 20, 89.5);
        Student student2 = new Student("Jane", 21, 92.0);
        
        System.out.println("Student 1 Information:");
        student1.displayInfo();
        System.out.println("\nStudent 2 Information:");
        student2.displayInfo();
        System.out.println("\n------------------------------------\n");


        // --- 🔒 ACTIVITY 2: Encapsulation and Getters/Setters ---
        System.out.println("--- Activity 2: Encapsulation ---");
        // This uses the "StudentEncapsulated" class
        StudentEncapsulated student3 = new StudentEncapsulated("Peter", 22, 75.0);
        
        System.out.println("Original Student Info:");
        student3.displayInfo();
        
        // Update info using setters
        student3.setName("Peter Parker");
        student3.setGrade(85.5);
        
        System.out.println("\nUpdated Student Info (using getters):");
        System.out.println("Name: " + student3.getName());
        System.out.println("Age: " + student3.getAge());
        System.out.println("Grade: " + student3.getGrade());
        System.out.println("\n------------------------------------\n");


        // --- 🚗 ACTIVITY 3: Vehicle Class Example ---
        System.out.println("--- Activity 3: Vehicle Class ---");
        Vehicle car = new Vehicle("Toyota", "Vios", 60.0);
        Vehicle motorcycle = new Vehicle("Honda", "Click", 40.0);
        
        System.out.println("Car Status:");
        car.displayStatus();
        car.accelerate(20.0); // Accelerate
        
        System.out.println("\nMotorcycle Status:");
        motorcycle.displayStatus();
        motorcycle.accelerate(15.0); // Accelerate
        System.out.println("\n------------------------------------\n");


        // --- 🏦 ACTIVITY 4: Bank Account Simulation ---
        System.out.println("--- Activity 4: Bank Account Simulation ---");
        Scanner scanner = new Scanner(System.in);
        BankAccount myAccount = new BankAccount("Isaac", 500.0); // Start with 500
        
        System.out.println("Welcome, " + myAccount.getAccountHolder() + "!");
        myAccount.displayBalance();
        
        boolean exit = false;
        while (!exit) {
            System.out.println("\nBank Menu:");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = scanner.nextDouble();
                    myAccount.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = scanner.nextDouble();
                    myAccount.withdraw(withdrawAmount);
                    break;
                case 3:
                    myAccount.displayBalance();
                    break;
                case 4:
                    exit = true;
                    System.out.println("Thank you for banking with us.");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        System.out.println("\n------------------------------------\n");

        
        // --- 📐 ACTIVITY 5: Circle Geometry ---
        System.out.println("--- Activity 5: Circle Geometry ---");
        Circle circle1 = new Circle(5.0);
        Circle circle2 = new Circle(12.5);
        
        System.out.println("Circle 1 Details:");
        circle1.displayDetails();
        
        System.out.println("\nCircle 2 Details:");
        circle2.displayDetails();
        System.out.println("\n-------------------------------------\n");
        
        // Close the scanner at the end of the program
        scanner.close();
        System.out.println("OOP Basics Lab Complete.");
    }
    }
    

