# Library Management System

## Project Description
This is a **Library Management System** built in Java using **Object-Oriented Programming (OOP)**.  

It allows users to:
1. Add new library members  
2. Add new books  
3. Borrow and return books  
4. View details of members, books, librarians, and transactions  

The system demonstrates **OOP concepts** like classes, inheritance, and interfaces.

---

## Classes Used
- **Member** – stores member information and handles borrowing  
- **Book** – stores book information and handles borrow/return  
- **Librarian** – stores librarian information  
- **LoanTransaction** – keeps track of borrowing and returning dates  
- **LibraryItem** – parent class for library items  
- **Loanable** – interface for borrowable items  

---

## Exceptions Implemented
- **InputMismatchException** – happens if the user enters wrong data type (e.g., text instead of numbers)  
- **General Exception** – happens if borrowing/returning is invalid or fails  

These exceptions make the program **safe and prevent crashes**.

---

## How to Run
1. Open **terminal** (Windows) or **command prompt** (Mac/Linux)  
2. Go to your **project folder** containing all `.java` files:  
