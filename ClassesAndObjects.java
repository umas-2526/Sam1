/**
 * Classes and Objects Explanation
 * 
 * A Class is a blueprint for creating objects
 * An Object is an instance of a class
 */

public class ClassesAndObjects {
    
    // Example 1: Simple Class Definition
    static class Car {
        // Attributes (properties of the object)
        String color;
        String model;
        int year;
        
        // Constructor - Initializes the object
        Car(String color, String model, int year) {
            this.color = color;
            this.model = model;
            this.year = year;
        }
        
        // Method - Action the object can perform
        void displayInfo() {
            System.out.println("Car: " + model + ", Color: " + color + ", Year: " + year);
        }
    }
    
    // Example 2: Student Class
    static class Student {
        // Attributes
        String name;
        int rollNumber;
        double gpa;
        
        // Constructor
        Student(String name, int rollNumber, double gpa) {
            this.name = name;
            this.rollNumber = rollNumber;
            this.gpa = gpa;
        }
        
        // Methods
        void displayStudentInfo() {
            System.out.println("Name: " + name + ", Roll: " + rollNumber + ", GPA: " + gpa);
        }
        
        boolean isTopStudent() {
            return gpa >= 3.5;
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Classes and Objects Example ===\n");
        
        // Creating objects from the Car class
        System.out.println("--- Car Objects ---");
        Car car1 = new Car("Red", "Tesla", 2023);
        Car car2 = new Car("Blue", "BMW", 2022);
        
        // Accessing objects and calling methods
        car1.displayInfo();
        car2.displayInfo();
        
        System.out.println("\n--- Student Objects ---");
        // Creating objects from the Student class
        Student student1 = new Student("Alice", 101, 3.8);
        Student student2 = new Student("Bob", 102, 3.2);
        
        // Accessing objects and calling methods
        student1.displayStudentInfo();
        if (student1.isTopStudent()) {
            System.out.println("Alice is a top student!");
        }
        
        student2.displayStudentInfo();
        if (student2.isTopStudent()) {
            System.out.println("Bob is a top student!");
        } else {
            System.out.println("Bob is not a top student.");
        }
    }
}
