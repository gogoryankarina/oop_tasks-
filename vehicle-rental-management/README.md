
# Vehicle Rental Management System

## Goal

Complete all unfinished methods and make `MainVehicle.java` produce the correct console output.

Do not redesign the project. Use the existing classes, methods, and structure.

## Student Tasks

Complete all TODO methods in the following classes:

- Car
- Motorcycle
- Van
- RentalService

## Methods to Complete

### Vehicle Subclasses

Complete these methods in `Car`, `Motorcycle`, and `Van`:

- `getVehicleDetails()`
- `calculateRentalPrice(int days)`
- `rent()`
- `returnVehicle()`

### RentalService

Complete the following methods:

- `addVehicle(Vehicle vehicle)`
- `addCustomer(Customer customer)`
- `findVehicleById(int id)`
- `findCustomerById(int id)`
- `getAvailableVehicles()`
- `rentVehicle(int customerId, int vehicleId, int days)`
- `returnVehicle(int vehicleId)`
- `findRentalsByCustomer(int customerId)`
- `calculateTotalRevenue()`
- `printVehicleInformation()`

## Rental Price Rules

Implement different pricing behaviors using polymorphism.

### Car

Base rental price:

`pricePerDay * days`

### Motorcycle

Apply a 10% discount.

Example:

- Base price: 100 × 5 = 500
- Discount: 10%
- Final price: 450

### Van

Add 15% to the base price.

Example:

- Base price: 100 × 5 = 500
- Additional charge: 15%
- Final price: 575

Do not use:

`if (vehicle instanceof Car)`

Use polymorphism:

`vehicle.calculateRentalPrice(days);`

## OOP Concepts to Identify

Students should be able to explain where each OOP concept is used.

### Class

- Customer
- Rental
- Car
- Motorcycle
- Van

### Abstract Class

- Vehicle

### Interface

- Rentable

### Inheritance

- Car extends Vehicle
- Motorcycle extends Vehicle
- Van extends Vehicle

### Encapsulation

All fields should remain private.

### Enum

- VehicleStatus
- VehicleType

### Association

- Rental has a Customer.
- Rental has a Vehicle.

### Aggregation

RentalService contains:

- Vehicles
- Customers
- Rentals

### Polymorphism

Example:

```java
Vehicle car = new Car(...);
Vehicle van = new Van(...);

car.calculateRentalPrice(5);
van.calculateRentalPrice(5);
```

The same method call produces different behavior depending on the actual object type.

### Abstraction

Students work with:

- Vehicle
- Rentable

without needing to know every implementation detail.

## Restrictions

Do not use:

- Stream API
- Spring
- Database
- Hibernate
- Lombok
- External frameworks

## Required Java Concepts

Use:

- Classes
- Objects
- Constructors
- Getters and Setters
- ArrayList
- Loops
- If statements
- Method Overriding
- Polymorphism

## Project Structure

The project uses the existing Java classes and structure. Do not redesign the application.

## Expected Result

The application should successfully execute `MainVehicle.java` and produce the correct console output.
