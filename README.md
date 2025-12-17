# travel-booking-system-spring-boot
A Spring Boot REST API for managing hotels, rooms, bookings, travel packages, and discounts using 3-tier architecture, JPA/Hibernate, and MySQL. Implements real-world booking logic, availability checks, and transactional operations.

## Overview
The Travel & Booking Management System is a backend REST API developed using Spring Boot.
It allows management of hotels, rooms, bookings, travel packages, and seasonal discounts.
The application follows a 3-tier architecture and implements real-world business rules related to booking and availability.

## Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven

## Architecture
The project follows a standard 3-tier architecture:

- Controller Layer – Handles HTTP requests and responses
- Service Layer – Contains business logic and validations
- Repository Layer (DAO) – Handles database operations
- DTOs are used for request and response mapping

## Features
- Hotel CRUD operations with validation
- Room management with availability tracking
- Booking creation with availability checks
- Prevention of overlapping bookings
- Booking cancellation with business rules
- City-wise hotel search
- Price range filtering for rooms
- Travel package management
- Package booking with total amount calculation
- Seasonal discount application
- Customer booking history tracking

## Business Rules Implemented
- Hotel name must be unique within a city
- Hotel rating must be between 1 and 5
- Soft delete using `isActive` flag
- Room price must be greater than zero
- Room availability updated after booking and cancellation
- Booking allowed only if room is available
- Cancellation allowed only before check-in date
- Discount applied only within valid date range
- Maximum discount limit enforced

## API Design
- RESTful endpoint conventions followed
- Proper HTTP status codes returned
- Request and response handled using DTOs
- Validation and exception handling implemented

## Database Design
Tables:
- hotels
- rooms
- bookings
- packages
- package_bookings
- discounts

Relationships:
- One Hotel → Many Rooms
- One Room → Many Bookings
- One Package → Many Package Bookings

## How to Run the Project
1. Clone the repository
2. Configure MySQL database details in `application.properties`
3. Create the required database tables
4. Run the Spring Boot application
5. Test APIs using Postman or any REST client

## Note
This project was developed as part of backend learning and assignments with guidance and references.
The focus was on understanding REST API design, business logic implementation, and backend architecture.
