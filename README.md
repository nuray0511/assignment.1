# Assignment 1: Student Management System

## A. Project Overview
In this assignment, I created a simple Student Management System in Java. The program has two classes (`Student` and `Course`) and a `Main` file to run the code and check the output. In this project, I used basic Java features like variables, `if-else`, loops, arrays, constructors, getters and setters, and private fields.

## B. Class Descriptions
* **`Student`**: This class keeps information about a student: `name`, `id`, `major`, `gpa`, and `credits`. All fields are private. When a new student is created, `gpa` starts at `0.0` and `credits` starts at `0`. It also has getters, setters, and methods like `addCredits()`, `updateGPA()`, `isHonors()`, and `toString()`.
* **`Course`**: This class represents a course and has `courseName`, `instructor`, and an array of `Student` objects. It has methods to add a student (`addStudent`), calculate the average GPA (`courseAverageGPA`), find the student with the highest credits (`highestCreditStudent`), and print the course info (`toString`).
* **`Main`**: Here I created 5 students, updated their GPA and credits, added them to a course, and wrote 3 static methods (`getTopStudent`, `countHonors`, and `totalCredits`) to test everything and print the results in the console.

## C. Instructions to Compile and Run
Open the terminal inside the `src` folder and run:

javac *.java
java Main



## D. Screenshots
![Program Output](docs/screenshots/output.png)[]
## E. Reflection Section
Working on this assignment helped me understand how classes, objects, and arrays work together. At first, I had some trouble with NullPointerException when looping through empty spots in the array and with organizing the files in IntelliJ IDEA. Making fields private and using getters and setters showed me how to keep data safe in OOP.