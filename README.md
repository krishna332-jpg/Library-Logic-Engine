Library Logic Engine (Core Java)

A high-performance backend logic engine showcasing enterprise-level architecture, design patterns, and clean object-oriented design.



Project Overview

Library Logic Engine is a modular backend system designed to model the core business logic of a Library Management System.
Rather than focusing on UI or basic CRUD operations, this project emphasizes clean architecture, decoupled components, and scalable design, reflecting real-world backend engineering practices.

The project demonstrates strong fundamentals in Object-Oriented Analysis and Design (OOAD) and industry-standard Java patterns.



Architectural Design and Patterns
Singleton Pattern

Implemented in LibraryManager

Ensures a single, consistent source of truth for inventory management

Prevents state inconsistency in multi-threaded environments

Factory Method Pattern

Implemented using ResourceFactory

Decouples object creation from business logic

Allows seamless extension to support new resource types such as DVDs or magazines without modifying existing code

Interface-Driven Design

Uses the Borrowable interface to enforce strict behavioral contracts

Promotes consistency and flexibility across all library resources



Technical Highlights

O(1) Search Performance
Uses Java HashMap for constant-time lookup of resources by unique ID, ensuring scalability as inventory size grows.

Encapsulation and Abstraction
Abstract base class (Resource) protects internal state and minimizes duplication through inheritance.

Robust Error Handling
Defensive state validation using exceptions such as IllegalStateException to prevent invalid operations like double borrowing.

Maven Project Structure
Built with Maven to ensure standardized project layout, dependency management, and a clean build lifecycle.



Getting Started

Clone the Repository
git clone https://github.com/YOUR_USERNAME/Library-Logic-Engine.git

Requirements

Java JDK 17 or higher

IntelliJ IDEA (recommended)

Run the Application

Execute:

com.ibm.library.services.MainApp


This runs a simulation of library transactions and demonstrates the internal logic flow of the engine.




Purpose of This Project

This project focuses on backend design thinking—how systems are structured, extended, and protected—rather than simple data storage. It highlights architectural decision-making, performance considerations, and clean Java design suitable for real-world backend roles.
