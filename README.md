# Non-Primitive Type Casting - Java Project

## Overview
This project demonstrates **inheritance, polymorphism, and type casting** in Java through two practical examples:
1. **Cab Management System** - Showcasing type casting with different cab types
2. **Employee Management System** - Demonstrating inheritance with different employee roles

## Project Structure

### Cab System Classes
- **`Cab.java`** - Base class for all cab types
- **`Mini.java`** - Extends Cab (price: 50 per km)
- **`Sedan.java`** - Extends Cab
- **`SUV.java`** - Extends Cab
- **`Luxury.java`** - Extends Cab
- **`CabDriver.java`** - Main driver class for the cab booking system

### Employee System Classes
- **`Employee.java`** - Base class with properties: name, empId, salary
- **`Developer.java`** - Extends Employee with `coding()` method
- **`Tester.java`** - Extends Employee with testing-related functionality
- **`EmployeeDriver.java`** - Main driver class for the employee system

## Key Concepts Demonstrated

### 1. **Polymorphism**
- Different cab types (Mini, Sedan, SUV, Luxury) inherit from the base `Cab` class
- Different employee types inherit from the base `Employee` class
- Methods can accept base class references to work with multiple derived types

### 2. **Type Casting**
- **Upcasting**: Assigning a derived class object to a base class reference (automatic)
  ```java
  Cab c = new Mini();  // Upcasting
  ```
- **Downcasting**: Casting a base class reference back to a derived class (requires explicit cast)
  ```java
  if (c instanceof Mini) {
      System.out.println(((Mini) c).price);  // Explicit downcast
  }
  ```

### 3. **instanceof Operator**
- Used to check if an object is an instance of a specific class
- Prevents ClassCastException by validating type before casting

## How to Run

### Cab Management System
```bash
cd e:\Core Java Program\Non Primivtive TypeCasting
javac -d . CabDriver.java
java typeCasting.CabDriver
```
Follow the menu to select a cab type (Mini, Sedan, SUV, or Luxury) and view the pricing.

### Employee Management System
```bash
java typeCasting.EmployeeDriver
```

## Learning Outcomes
✓ Understand inheritance hierarchy  
✓ Practice upcasting and downcasting  
✓ Use instanceof for safe type checking  
✓ Implement polymorphic behavior  
✓ Work with package structure in Java

## Package
All classes are organized under the `typeCasting` package.
