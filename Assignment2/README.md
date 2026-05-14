Product Management & Order Processing System
Project Overview

This project is a Product Management & Order Processing System developed using Spring Boot, Spring Security, Hibernate, JPA, and MySQL.

The system supports role-based access control with the following roles:

USER
ADMIN
SUPER_ADMIN

The application includes:

Product Management
Category Management
Cart Management
Address Management
Checkout & Order Processing
Inventory Validation
Role-Based Authorization
Validation


Tech Stack
Backend
Spring Boot
Spring Security
Spring Data JPA
Hibernate
MySQL
Maven
Tools
Postman
IntelliJ IDEA / VS Code
MySQL Workbench
Git & GitHub
Project Architecture

The project follows layered architecture.

Controller Layer
↓
Service Layer
↓
Repository Layer
↓
Database

Project Packages:

config
controller
dto
entity
exception
repository
service
security
Database Schema
Tables
user
category
product
cart
cart_item
address
orders
order_item
Entity Relationships
User
↓
Cart
↓
CartItems
↓
Products


Category
↓
Products


Orders
↓
OrderItems
Role-Based Access
USER
View products by category
Add/update/remove cart items
Add address
Checkout and place order
ADMIN
Add/update products
Manage inventory
Enable/Disable products
Assign categories
SUPER_ADMIN
All ADMIN permissions
Manage categories
Manage users and roles
View all orders
Setup Instructions
1. Clone Repository
   git clone <YOUR_GITHUB_REPOSITORY_LINK>
2. Open Project

Open the project in:

IntelliJ IDEA OR
VS Code
3. Configure Database

Create MySQL database:

CREATE DATABASE assignment2;
4. Configure application.properties
   spring.datasource.url=jdbc:mysql://localhost:3306/assignment2
   spring.datasource.username=root
   spring.datasource.password=YOUR_PASSWORD


spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
5. Run Application

Run:

Assignment2Application.java

Server runs on:

http://localhost:8080
Authentication

The application uses:

Spring Security
Basic Authentication
BCrypt Password Encoding
API LIST
Authentication APIs
Register User
Endpoint
POST /api/auth/register
Request
{
"username": "amit",
"email": "amit@gmail.com",
"password": "12345",
"confirmPassword": "12345"
}
Login User
Endpoint
POST /api/auth/login
Category APIs
Add Category (SUPER_ADMIN)
Endpoint
POST /api/categories
Request
{
"name": "Electronics"
}
Get Categories
Endpoint
GET /api/categories
Product APIs
Add Product (ADMIN / SUPER_ADMIN)
Endpoint
POST /api/products
Request
{
"name": "Samsung TV",
"description": "4K Smart TV",
"price": 45000,
"quantity": 10,
"enabled": true,
"imageUrl": "tv.jpg",
"category": {
"id": 1
}
}
Get Products
Endpoint
GET /api/products
Get Product By Id
Endpoint
GET /api/products/{id}
Cart APIs
Create Cart
Endpoint
POST /api/cart
Request
{
"userId": 1
}
Add Cart Item
Endpoint
POST /api/cart/items
Request
{
"cartId": 1,
"productId": 1,
"quantity": 2
}
Get Cart Items
Endpoint
GET /api/cart/{cartId}
Remove Cart Item
Endpoint
DELETE /api/cart/items/{id}
Address APIs
Add Address
Endpoint
POST /api/address
Request
{
"userId": 1,
"fullName": "Amit Rajbhar",
"mobile": "9876543210",
"street": "Andheri East",
"city": "Mumbai",
"state": "Maharashtra",
"pincode": "400001"
}
Get User Addresses
Endpoint
GET /api/address/{userId}
Order APIs
Checkout Order
Endpoint
POST /api/orders/checkout?cartId=1&userId=1
Inventory Validation Logic

During checkout:

1. Fetch cart items
2. Check product inventory
3. Validate stock availability
4. Create order
5. Create order items
6. Reduce inventory
7. Clear cart

If inventory is insufficient:

Checkout fails
Validation

The application uses validation annotations:

@NotBlank
@NotNull
@Email
@Size
Exception Handling

Global exception handling is implemented using:

@RestControllerAdvice

Custom exceptions:

ProductNotFoundException
Security

Role-based authorization implemented using:

@PreAuthorize

Example:

@PreAuthorize("hasRole('ADMIN')")
Sample Roles
USER
ROLE_USER
ADMIN
ROLE_ADMIN
SUPER_ADMIN