# Library Management System – Initial Version

## Project Overview
This repository contains the initial implementation of a Library Management System developed using Java.

The system was designed to manage basic library operations, including book management, member registration, borrowing books, returning books, fine calculation, and notifications.

## Main Features
- Add, update, and delete books.
- Register and manage library members.
- Borrow and return books.
- Calculate overdue fines.
- Display notifications.

## Initial Design
The initial implementation uses a centralized `LibraryManager` class to handle multiple system operations.

## Identified Design Problems
The initial design demonstrates several object-oriented design problems:

- **SRP:** One class handles multiple responsibilities.
- **OCP:** Adding new fine calculation methods requires modifying existing code.
- **LSP:** Member subclasses may not behave consistently when substituted for their parent type.
- **ISP:** Classes may depend on methods they do not need.
- **DIP:** High-level classes depend directly on concrete implementations.

## Technologies Used
- Java
- Object-Oriented Programming
- UML Class Diagrams

## Purpose
This version serves as the starting point for refactoring the system by applying the five SOLID principles.
