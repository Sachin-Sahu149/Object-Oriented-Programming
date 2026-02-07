import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

/*
  * This Java file demonstrates the two main types of Polymorphism:
 * 1. Compile-Time Polymorphism (Method Overloading)
 * 2. Run-Time Polymorphism (Method Overriding)
 *
 * You can copy and paste this code into a file named PolymorphismExamples.java
 * and run it directly to see the concepts in action.
 */

// --- SECTION 1: COMPILE-TIME POLYMORPHISM (METHOD OVERLOADING) ---
// This type of polymorphism is also known as static binding.
// The compiler decides which method to call based on the method's signature
// (the number, type, and order of its parameters) at compile time.

/**
 * A class demonstrating Method Overloading.
 * It has multiple methods with the same name but different parameter lists.
 */

class Calculator {

    // Overloaded Method 1: Takes two integer arguments.
    public int add(int a, int b) {
        System.out.println("Executing add(int, int)...");
        return a + b;
    }

    // Overloaded Method 2: Takes three integer arguments.
    // Different number of parameters.
    public int add(int a, int b, int c) {
        System.out.println("Executing add(int, int, int)...");
        return a + b + c;
    }

    // Overloaded Method 3: Takes two double arguments.
    // Different data types of parameters.
    public double add(double a, double b) {
        System.out.println("Executing add(double, double)...");
        return a + b;
    }

    // Overloaded Method 4: Takes an integer and a double.
    // Different order of parameters (compared to a potential add(double, int)).
    public double add(int a, double b) {
        System.out.println("Executing add(int, double)...");
        return a + b;
    }
}

// --- SECTION 2: RUN-TIME POLYMORPHISM (METHOD OVERRIDING) ---
// This type of polymorphism is also known as dynamic binding.
// The JVM (Java Virtual Machine) decides which method to call at run time,
// based on the actual object type, not the reference type.
// It requires an inheritance relationship.

/**
 * The Parent/Superclass. It defines a generic behavior.
 */

class Animal {
    public void makeSound() {
        System.out.println("The animal makes a generic sound.");
    }
}

/**
 * The Child/Subclass. It inherits from Animal and provides its own
 * specific implementation of the makeSound() method.
 */

class Dog extends Animal {

    // The @Override annotation is a good practice. It tells the compiler
    // to check that this method correctly overrides a method in the parent class.
    @Override
    public void makeSound() {
        System.out.println("The dog barks.");
    }
}

class PolymorphismExamples {

    public void example() {

        System.out.println("--- DEMONSTRATING COMPILE-TIME POLYMORPHISM ---");
        Calculator calc = new Calculator();

        // The compiler determines which 'add' method to call by matching the
        // parameters.
        System.out.println("Result of add(5, 10): " + calc.add(5, 10)); // Calls Method 1 (int, int)

        // The compiler sees three integers and selects the appropriate method.
        System.out.println("Result of add(5, 10, 15): " + calc.add(5, 10, 15)); // Calls Method 2 (int, int, int)

        // The compiler sees two doubles and selects the appropriate method.
        System.out.println("Result of add(2.5, 3.5): " + calc.add(2.5, 3.5)); // Calls Method 3 (double, double)

        // The compiler sees an int and a double.
        System.out.println("Result of add(5, 7.5): " + calc.add(5, 7.5)); // Calls Method 4 (int, double)

        System.out.println("\n--- DEMONSTRATING RUN-TIME POLYMORPHISM ---");

        // This is the key line for run-time polymorphism.
        // The reference variable 'myAnimal' is of type Animal (the parent class),
        // but the actual object it holds is of type Dog (the child class).
        Animal myAnimal = new Dog(); // A Dog IS-A Animal.

        // At compile time, the compiler sees 'myAnimal' is an Animal, so it assumes
        // it will call Animal's makeSound() method.
        //
        // At run time, the JVM looks at the actual object type, which is a Dog.
        // It then performs 'dynamic method dispatch' to call the overridden
        // makeSound() method from the Dog class.
        myAnimal.makeSound(); // Output will be "The dog barks."

        // For comparison: an Animal reference holding an Animal object.
        Animal anotherAnimal = new Animal();
        anotherAnimal.makeSound(); // Output will be "The animal makes a generic sound."
    }
}

/**
 * ----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * 
 * 
 * /**
 * This Java file is designed to teach you about the different types of
 * inheritance.
 * It provides a working example for each type, with detailed explanations
 * in the form of comments.
 *
 * Inheritance is a core OOP concept where one class acquires the properties
 * and behaviors of another class. The class that inherits is called the
 * 'child' or 'subclass', and the class being inherited from is the 'parent'
 * or 'superclass'.
 *
 * The five main types of inheritance are:
 * 1. Single Inheritance
 * 2. Multilevel Inheritance
 * 3. Hierarchical Inheritance
 * 4. Multiple Inheritance (Not directly supported in Java with classes)
 * 5. Hybrid Inheritance (Combination of multiple types)
 *
 * You can copy this code into a file named InheritanceExamples.java and run it.
 */

// --- 1. SINGLE INHERITANCE ---
// A subclass inherits from a single superclass.
// Properties: Simple and easy to understand. Creates a single parent-child
// relationship.
// Example: A 'Car' IS-A 'Vehicle'.

// Parent Class (Superclass)
class Vehicle {
    String brand = "General Motors";
    void drive() {
        System.out.println("The vehicle is being driven.");
    }
}

// Child Class (Subclass) inheriting from Vehicle
class Car extends Vehicle {
    String model = "Sedan";

    void honk() {
        System.out.println("The car is honking.");
    }
}

// --- 2. MULTILEVEL INHERITANCE ---
// A child class inherits from a parent class, which in turn inherits from
// another class.
// A chain of inheritance is formed: Grandparent -> Parent -> Child.
// Properties: The child class gets properties from its direct parent AND its
// grandparent.
// Example: A 'SportsCar' IS-A 'Car', and a 'Car' IS-A 'Vehicle'.

// Grandparent Class
// (We reuse the 'Vehicle' class from the single inheritance example)

// Parent Class
// (We reuse the 'Car' class from the single inheritance example)

// Child Class (inheriting from Car)
class SportsCar extends Car {
    void turboBoost() {
        System.out.println("The sports car is getting a turbo boost!");
    }
}

// --- 3. HIERARCHICAL INHERITANCE ---
// Multiple child classes inherit from a single parent class.
// Properties: One parent class has several direct children.
// Example: A 'Car' IS-A 'Vehicle', and a 'Bike' IS-A 'Vehicle'.

// Parent Class
// (We reuse the 'Vehicle' class)

// Child Class 1 (We reuse the 'Car' class)

// Child Class 2 (inheriting from Vehicle)
class Bike extends Vehicle {
    void pedal() {
        System.out.println("The bike is being pedaled.");
    }
}

// --- 4. MULTIPLE INHERITANCE ---
// A class inherits from multiple superclasses.
// Properties: A single child class would have two or more parent classes.
//
// Java DOES NOT support multiple inheritance with classes to avoid the "Diamond
// Problem"
// (ambiguity about which parent's method to use).
// However, it can be achieved using Interfaces.
// A class can implement multiple interfaces, allowing it to inherit behaviors
// from many sources.

// Interface 1 (defines a contract for behavior)
interface Flyable {
    void fly();
}

// Interface 2
interface Swimmable {
    void swim();
}

// Class implementing multiple interfaces
class Duck implements Flyable, Swimmable {
    @Override
    public void fly() {
        System.out.println("The duck is flying.");
    }

    @Override
    public void swim() {
        System.out.println("The duck is swimming.");
    }
}

// --- 5. HYBRID INHERITANCE ---
// A combination of two or more types of inheritance.
// For example, combining Hierarchical and Multilevel inheritance.
// Properties: Highly complex, often requires using interfaces to avoid Java's
// class-based limitations.
//
// Example: Hierarchical inheritance with classes, combined with multiple
// inheritance via interfaces.

// (We reuse the Vehicle, Car, Bike classes for the hierarchical part)
// We introduce new interfaces for the multi-inheritance part.

interface Electric {
    void charge();
}

// The 'ElectricCar' inherits from 'Car' (multilevel) AND implements 'Electric'
// (multiple)
class ElectricCar extends Car implements Electric {
    @Override
    public void charge() {
        System.out.println("The electric car is charging.");
    }
}

// --- MAIN CLASS TO DEMONSTRATE ALL EXAMPLES ---
class InheritanceExamples {

    public void example() {

        System.out.println("--- 1. SINGLE INHERITANCE DEMO ---");
        Car myCar = new Car();
        myCar.drive(); // Inherited method from Vehicle
        myCar.honk(); // Own method of Car
        System.out.println("My car is a " + myCar.brand + " " + myCar.model + ".\n");

        System.out.println("--- 2. MULTILEVEL INHERITANCE DEMO ---");
        SportsCar mySportsCar = new SportsCar();
        mySportsCar.drive(); // Inherited from Vehicle
        mySportsCar.honk(); // Inherited from Car
        mySportsCar.turboBoost();// Own method of SportsCar
        System.out.println("My sports car is a " + mySportsCar.brand + ".\n");

        System.out.println("--- 3. HIERARCHICAL INHERITANCE DEMO ---");
        // We have two different subclasses of Vehicle.
        Car anotherCar = new Car();
        Bike myBike = new Bike();
        anotherCar.drive(); // 'drive' method is shared
        myBike.drive(); // 'drive' method is shared
        System.out.println(); // For spacing

        System.out.println("--- 4. MULTIPLE INHERITANCE DEMO (via Interfaces) ---");
        Duck duck = new Duck();
        duck.fly();
        duck.swim();
        System.out.println(); // For spacing

        System.out.println("--- 5. HYBRID INHERITANCE DEMO ---");
        ElectricCar tesla = new ElectricCar();
        tesla.drive(); // Inherited from Vehicle
        tesla.honk(); // Inherited from Car
        tesla.charge(); // Implemented from Electric interface
        System.out.println();
    }
}

/**
 * ----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * 
 * 
 * /**
 * This Java file is designed to teach you about Abstraction, a core OOP
 * concept.
 *
 * Abstraction is the process of hiding the implementation details and showing
 * only the essential features of an object. It allows you to focus on what
 * an object does rather than how it does it.
 *
 * The two main ways to achieve abstraction in Java are:
 * 1. Abstract Classes
 * 2. Interfaces
 *
 * You can copy this code into a file named AbstractionExamples.java and run it.
 */

// --- 1. ABSTRACTION USING ABSTRACT CLASSES ---
// Properties of Abstract Classes:
// - They cannot be instantiated (you cannot create an object of an abstract
// class).
// - They can have both abstract methods (methods without a body) and concrete
// methods.
// - A child class must 'extend' the abstract class and provide implementations
// for all of its abstract methods.

/**
 * An abstract class defining a common blueprint for all shapes.
 * It hides the complex implementation details of how area is calculated
 * for different shapes.
 */

abstract class Shape {

    // A concrete method with a body. This method is inherited normally.
    public void display() {
        System.out.println("This is a shape.");
    }

    // An abstract method. It has no body.
    // Any class that extends 'Shape' MUST implement this method.
    public abstract double calculateArea();
}

/**
 * A concrete class that extends the abstract 'Shape' class.
 * It must provide an implementation for 'calculateArea()'.
 */

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    // This method provides the concrete implementation for the abstract method.
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

/**
 * Another concrete class that extends 'Shape'.
 * It provides its own unique implementation for 'calculateArea()'.
 */

class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }
}

// --- 2. ABSTRACTION USING INTERFACES ---
// Properties of Interfaces:
// - A blueprint of a class. It can only contain abstract methods and constants.
// (Since Java 8, it can also have default and static methods).
// - All methods are implicitly 'public' and 'abstract'.
// - A class must 'implement' an interface.
// - A class can implement multiple interfaces, allowing it to have behaviors
// from multiple sources (a form of multiple inheritance).

/**
 * An interface defining a contract for any food item that can be eaten.
 * Any class that implements this interface promises to provide an
 * implementation for the 'eat()' method.
 */
interface Eatable {
    void eat();
}

/**
 * A class that implements the 'Eatable' interface.
 * It fulfills the contract by providing a concrete 'eat()' method.
 */
class Apple implements Eatable {
    @Override
    public void eat() {
        System.out.println("Eating a crispy apple.");
    }
}

/**
 * Another class that implements the 'Eatable' interface.
 * It provides a different implementation for the 'eat()' method.
 */
class Bread implements Eatable {
    @Override
    public void eat() {
        System.out.println("Eating a piece of bread.");
    }
}

/**
 * The main class to run the examples.
 */
class AbstractionExamples {

    public void example(String[] args) {

        System.out.println("--- DEMO OF ABSTRACT CLASSES ---");
        // We cannot instantiate the abstract class 'Shape'.
        // Shape myShape = new Shape(); // This line would cause a compilation error.

        // We can create objects of the concrete subclasses.
        Shape circle = new Circle(5.0);
        Shape rectangle = new Rectangle(4.0, 6.0);

        // We can use the parent class reference to call the methods.
        // This is a form of polymorphism enabled by abstraction.
        circle.display();
        System.out.println("Area of Circle: " + circle.calculateArea());

        rectangle.display();
        System.out.println("Area of Rectangle: " + rectangle.calculateArea());
        System.out.println();

        System.out.println("--- DEMO OF INTERFACES ---");
        // We can create objects of the classes that implement the interface.
        Eatable apple = new Apple();
        Eatable bread = new Bread();

        // The interface provides a common 'eat' behavior, but the implementation
        // is different for each object. This hides the specifics of how each
        // item is eaten.
        apple.eat();
        bread.eat();
    }
}

/**
 * ----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * 
 * 
 * /**
 * This Java file is designed to teach you about Encapsulation, a core OOP
 * principle.
 *
 * Encapsulation is the mechanism of bundling the data (variables) and the
 * methods (functions) that operate on the data into a single unit, a class.
 *
 * The key to encapsulation is to restrict direct access to some of an object's
 * components. This is typically done by making the fields (instance variables)
 * 'private'. You then provide public 'getter' and 'setter' methods to allow
 * controlled access and modification of the data.
 *
 * Why is this important?
 * - **Data Hiding:** It prevents outside code from directly changing the
 * object's state in an uncontrolled way.
 * - **Data Integrity:** You can add validation logic inside your setter methods
 * to ensure the data is always in a valid state.
 * - **Flexibility:** You can change the internal implementation of the class
 * without affecting the code that uses it.
 *
 * You can copy this code into a file named EncapsulationDemo.java and run it.
 */

/**
 * The BankAccount class is a perfect example of encapsulation.
 * It encapsulates an account's data and the operations that can be performed on
 * it.
 */
class BankAccount {

    // --- Data Hiding: Making fields private ---
    // These fields are private, so they cannot be accessed or modified directly
    // from outside this class. This protects the data's integrity.
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    // A constructor to initialize the object in a controlled manner.
    public BankAccount(String accountNumber, String accountHolderName) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = 0.0; // Initial balance is always zero.
    }

    // --- Public methods for controlled access ---

    // Getter method: Allows reading the private accountNumber.
    public String getAccountNumber() {
        return accountNumber;
    }

    // Getter method: Allows reading the private accountHolderName.
    public String getAccountHolderName() {
        return accountHolderName;
    }

    // Getter method: Allows reading the private balance.
    public double getBalance() {
        return balance;
    }

    // Setter method: Allows controlled modification of the accountHolderName.
    public void setAccountHolderName(String accountHolderName) {
        // We can add validation logic here if needed.
        this.accountHolderName = accountHolderName;
        System.out.println("Account holder name updated to: " + this.accountHolderName);
    }

    // A behavioral method that encapsulates the deposit logic.
    // It controls how the private 'balance' is changed.
    public void deposit(double amount) {
        // --- Data Integrity: Validation logic inside the method ---
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Deposit of " + amount + " successful. New balance: " + this.balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // Another behavioral method that encapsulates the withdrawal logic.
    public void withdraw(double amount) {
        // --- Data Integrity: Validation logic inside the method ---
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            System.out.println("Withdrawal of " + amount + " successful. New balance: " + this.balance);
        } else if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else {
            System.out.println("Insufficient balance for withdrawal.");
        }
    }
}

class EncapsulationDemo {

    public void example(String[] args) {

        System.out.println("--- DEMONSTRATING ENCAPSULATION ---");

        // 1. Creating a BankAccount object.
        BankAccount myAccount = new BankAccount("1234567890", "John Doe");

        System.out.println("Initial account details:");
        // Using public getter methods to access the private data.
        System.out.println("Account Number: " + myAccount.getAccountNumber());
        System.out.println("Account Holder: " + myAccount.getAccountHolderName());
        System.out.println("Balance: " + myAccount.getBalance());

        // 2. We cannot access the private fields directly.
        // The following lines would cause a compilation error.
        // myAccount.balance = 10000; // Error: balance has private access.
        // System.out.println(myAccount.accountHolderName); // Error: accountHolderName
        // has private access.

        System.out.println("\n--- Performing Encapsulated Operations ---");

        // 3. Using public methods to perform operations.
        myAccount.deposit(500.0);
        myAccount.withdraw(200.0);
        myAccount.deposit(-100.0); // This will be rejected by our validation logic.
        myAccount.withdraw(1000.0); // This will be rejected due to insufficient balance.

        System.out.println("\n--- Accessing Final State ---");
        System.out.println("Final balance for " + myAccount.getAccountHolderName() + ": " + myAccount.getBalance());

        // 4. Using a setter to modify the data in a controlled way.
        myAccount.setAccountHolderName("John P. Doe");
        System.out.println("Updated account holder name: " + myAccount.getAccountHolderName());
    }
}

/**
 * ----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * 
 * This is the single-file implementation of the Library Management System.
 * It demonstrates core OOP concepts:
 * - Classes & Objects
 * - Encapsulation
 * - Inheritance
 * - Polymorphism
 * - Abstraction
 *
 * You can copy and paste this entire code into a file named LibrarySystem.java
 * and run it directly.
 */

// --- Abstraction & Inheritance ---
// An abstract class defining a common blueprint for a person.
// It cannot be instantiated directly.

abstract class Person {
    // Encapsulation: Fields are private to protect data.
    private String name;
    private int id;

    // A static variable to automatically generate unique IDs.
    private static int nextId = 1;

    public Person(String name) {
        this.name = name;
        this.id = nextId++;
    }

    public String getName() {
        return this.name;
    }

    public int getID() {
        return this.id;
    }

    // Abstract method: forces subclasses to provide their own implementation.
    public abstract void displayDetails();
}

// --- Inheritance & Polymorphism ---
// Member class extends Person, inheriting its properties.

class Member extends Person {

    // Encapsulation: A private list to store borrowed books.
    private List<Book> borrowedBooks;

    public Member(String name) {
        super(name);
        this.borrowedBooks = new ArrayList<>();
    }

    public void borrowBook(Book book) {

        if (book.isBookAailable()) {
            this.borrowedBooks.add(book);

            book.setAvailable(false);
            System.out.println(
                    this.getName() + " has successfully borrowed books with title ' " + book.getTitle() + " '");
        } else {
            System.out.println("Sorry,  '" + book.getTitle() + "' is currently unavailable ");
        }
    }

    public void returnBook(Book book) {

        if (this.borrowedBooks.remove(book)) {

            book.setAvailable(true);
            System.out.println(this.getName() + " has successfully returned book '" + book.getTitle() + "' ");
        } else {
            System.out.println("'" + this.getName() + "' did not borrow '" + book.getTitle() + "'.");
        }
    }

    public List<Book> getBorrwedBooks() {
        return borrowedBooks;
    }

    // Polymorphism: This method overrides the abstract method in the Person class.
    // The specific implementation for a Member is defined here.
    @Override
    public void displayDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Member Details:");
        System.out.println("ID : " + this.getID());
        System.out.println("Name : " + this.getName());
        System.out.println("Books currently borrowed : " + this.borrowedBooks.size());
        System.out.println("-----------------------------------------");
    }

}

// --- Encapsulation ---
// A class representing a Book with encapsulated data.

class Book {

    // Private fields to hide the internal state of the object.
    private String title;
    private String author;
    private String isbn;
    private boolean isAvailable;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = true;
    }

    // Public getter methods for controlled access to private fields.

    public String getTitle() {
        return this.title;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getIsbn() {
        return this.isbn;
    }

    public boolean isBookAailable() {
        return this.isAvailable;
    }

    // Public setter method to modify the state in a controlled way.
    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public String toString() {
        return "Title: '" + title + "', Author: '" + author + "'";
    }
}

// --- Classes & Objects ---
// The main class that manages all the other objects.
class Library {

    // Encapsulation: The book and member lists are private.
    private List<Book> books;
    private List<Member> members;

    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public void addBook(Book book) {
        this.books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    public void addMember(Member member) {
        if (!members.contains(member)) {
            this.members.add(member);
            System.out.println("Member registered: " + member.getName());
        } else {
            System.out.println("Already registered: " + member.getName());
        }
    }

    public Book findBookByTitle(String title) {

        for (Book book : books) {

            if (book.getTitle().equals(title)) {
                return book;
            }
        }
        System.out.println("Book not found!");
        return null;
    }

    public Member findMemberByName(String name) {

        for (Member member : members) {

            if (member.getName().equals(name)) {
                return member;
            }
        }

        System.out.println("Member not found!");

        return null;
    }

    public void displayAllMembers() {

        for (Member member : members) {

            // Polymorphism in action: The displayDetails() method of the Member
            // class is called, even though it's an inherited method.
            member.displayDetails();
        }
    }

}

// The main class containing the entry point of the program.
public class LibraryManagementSystem {
    public static void main(String[] args) {
        System.out.println("Main method or entry point");

        System.out.println("--- Initializing Library System ---");
        // Creating an object of the Library class.
        Library myLibrary = new Library();

        // Creating Book objects.
        Book book1 = new Book("The Lord of the Rings", "J.R.R. Tolkien", "978-0-618-05326-7");
        Book book2 = new Book("The Hitchhiker's Guide to the Galaxy", "Douglas Adams", "978-0-345-39180-3");
        Book book3 = new Book("1984", "George Orwell", "978-0-452-28423-4");

        // Adding books to the library.
        myLibrary.addBook(book1);
        myLibrary.addBook(book2);
        myLibrary.addBook(book3);

        System.out.println("\n--- Library Operations ---");

        // Creating Member objects.
        Member member1 = new Member("Alice");
        Member member2 = new Member("Bob");

        // Registering members.
        myLibrary.addMember(member1);
        myLibrary.addMember(member2);

        // Trying to borrow an available book.
        System.out.println("\n--- Attempting to borrow an available book ---");
        member1.borrowBook(book1);

        // Member returning a book.
        System.out.println("\n--- Returning a book ---");
        member1.returnBook(book1);

        // Member trying to borrow the now-available book.
        System.out.println("\n--- Re-attempting to borrow the book ---");
        member2.borrowBook(book1);

        // Displaying all member details using a polymorphic method call.
        System.out.println("\n--- Displaying all members ---");
        myLibrary.displayAllMembers();

    }
}

/**
 * ----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * /**----------------------------------------------------------------------
 * 
 * 
 * 
 * /**
 * This file teaches you about Exception Handling in Java using `try`, `catch`,
 * `finally`,
 * and other related keywords like `throw` and `throws`.
 *
 * What is an Exception?
 * An exception is an event that occurs during the execution of a program that
 * disrupts the normal flow of instructions. It's Java's way of signaling that
 * an error has occurred.
 *
 * The goal of exception handling is to deal with these errors gracefully,
 * preventing your program from crashing.
 *
 * You can copy this code into a file named AdvancedExceptionHandling.java and
 * run it.
 */

// import java.io.FileWriter;
// import java.io.IOException;

// A custom exception class is a professional way to handle specific errors.
// It typically extends `Exception` or a subclass like `RuntimeException`.
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        // Calls the constructor of the parent Exception class.
        super(message);
    }
}

class AdvancedExceptionHandling {

    // --- 1. THE CORE `try-catch-finally` BLOCK ---

    public static void basicTryCatchFinally() {
        System.out.println("--- 1. DEMONSTRATING `try-catch-finally` ---");
        try {
            // The `try` block contains the code that might throw an exception.
            System.out.println("Entering the try block...");
            int result = 10 / 0; // This will throw an ArithmeticException.
            System.out.println("Result: " + result); // This line will be skipped.
        } catch (ArithmeticException e) {
            // The `catch` block catches a specific exception type.
            // It runs ONLY if an exception of the specified type occurs in the `try` block.
            System.out.println("Caught an exception: " + e.getMessage());
        } finally {
            // The `finally` block runs ALWAYS, whether an exception was thrown or not.
            // It's used for cleanup code, like closing a file or a database connection.
            System.out.println("Executing the finally block (always runs).");
        }
        System.out.println("Program continues to run after the try-catch block.\n");
    }

    // --- 2. THE `throws` AND `throw` KEYWORDS ---

    /**
     * The `throws` keyword in the method signature declares that this method
     * might throw one or more specified exceptions.
     * The method that calls this must either handle the exception with a
     * `try-catch`
     * block or re-declare it with `throws`.
     */
    public static void validateAgeWithThrows(int age) throws InvalidAgeException {
        // The `throw` keyword is used to explicitly throw a new exception instance.
        if (age < 0) {
            throw new InvalidAgeException("Age cannot be negative.");
        }
        if (age < 18) {
            throw new InvalidAgeException("You must be at least 18 years old.");
        }
        System.out.println("Age is valid: " + age);
    }

    public static void validateAgeDemo() {
        System.out.println("--- 2. DEMONSTRATING `throw` AND `throws` ---");
        try {
            validateAgeWithThrows(25); // This will succeed.
            validateAgeWithThrows(15); // This will throw an exception.
        } catch (InvalidAgeException e) {
            System.out.println("Caught a custom exception: " + e.getMessage());
        }
        System.out.println("Age validation complete.\n");
    }

    // --- 3. MULTIPLE `catch` BLOCKS ---

    public static void multipleCatchBlocksDemo() {
        System.out.println("--- 3. DEMONSTRATING MULTIPLE `catch` BLOCKS ---");
        try {
            String[] names = { "Alice", "Bob" };
            int index = Integer.parseInt("2"); // Will throw ArrayIndexOutOfBoundsException
            System.out.println("Name at index " + index + ": " + names[index]);
            int result = 10 / Integer.parseInt("0"); // Will throw NumberFormatException first
        } catch (ArrayIndexOutOfBoundsException e) {
            // Catching a specific exception type.
            System.out.println("Error: You tried to access an invalid array index.");
        } catch (NumberFormatException e) {
            // Catching a different, specific exception.
            System.out.println("Error: The input was not a valid number.");
        } catch (Exception e) {
            // A general `Exception` catch block should always be the last one,
            // as it can catch any exception not caught by the specific blocks above.
            System.out.println("An unexpected error occurred.");
        } finally {
            System.out.println("Multiple catch blocks demo finished.\n");
        }
    }

    // --- 4. `try-with-resources` (Best Practice for Cleanup) ---
    // This is a more modern feature (Java 7+). It automatically closes
    // resources like files, network connections, etc., making the `finally` block
    // often unnecessary for cleanup.

    public static void tryWithResourcesDemo() {
        System.out.println("--- 4. DEMONSTRATING `try-with-resources` ---");
        String fileName = "output.txt";

        try (FileWriter fileWriter = new FileWriter(fileName)) {
            // The resource (FileWriter) is declared in the 'try' statement.
            // It will be automatically closed at the end of the block.
            fileWriter.write("This is a line of text.\n");
            fileWriter.write("This line is written inside the try block.");
            System.out.println("Successfully wrote to " + fileName);
        } catch (IOException e) {
            // Only a catch block for the specific error is needed.
            System.out.println("An I/O error occurred: " + e.getMessage());
        }
        System.out.println("The file writer was automatically closed. No need for a `finally` block.\n");
    }

    public static void main(String[] args) {
        basicTryCatchFinally();
        validateAgeDemo();
        multipleCatchBlocksDemo();
        tryWithResourcesDemo();
    }
}