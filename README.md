# Assignment 1: Student Management System

## 1. Project Overview

This project is a simple Student Management System written
in Java using Object-Oriented Programming (OOP).

The program stores student information, manages GPA and
credits, and calculates student and course statistics.

The project consists of three classes: Student, Course,
and Main.

The main Java concepts used in this project are:

- Classes and objects
- Constructors
- Encapsulation(to hide internal data)
- Getters and setters
- Arrays of objects
- Composition(one class contain another class)
- Loops and conditions
- Static methods
## 2. Class Descriptions

### Student Class

The Student class represents an individual student.

Private fields:

- name - student's full name
- id - student's identification number
- major - academic program
- gpa - current GPA
- credits - total earned credits

The constructor accepts name, id, and major.
The initial GPA and credits are set to zero.

Methods:

- Getters and setters - access and update private fields.
- addCredits() - adds credits to the student.
- updateGPA() - updates the student's GPA.
- isHonors() - checks if the GPA is at least 3.5.
- toString() - returns student information as a string.

//Encapsulation is used to protect student data through
private fields and public methods.(СКРЫВАТЬ ВНУТРЕНИНИЕ ДАННЫЕ)

### Course Class

The Course class represents an academic course.

Private fields:

- courseName - name of the course
- instructor - instructor's name
- students - an array of Student objects

The constructor accepts the course name, instructor name,
and the size of the student array.

Methods:

- addStudent() - adds a student to a specified index.
- courseAverageGPA() - calculates the average GPA.
- highestCreditStudent() - finds the student with
  the highest number of credits.
- toString() - returns course information.

Composition is demonstrated by storing Student objects
in an array inside the Course class.

### Main Class
It creates five Student objects, updates their GPA
and credits, and adds them to a Course object.

Additional static methods:

- getTopStudent() - finds the student with the highest GPA.
- countHonors() - counts the number of honors students.
- totalCredits() - calculates the total earned credits.

## 4. Screenshots

The following screenshot demonstrates the program output
(student information, average GPA, the top
student, honors students, and total credits).

![Program Output](docs/screenshots/screenshots.png)

## 5. Reflection

During this assignment, I learned how to create classes,
objects, constructors, getters, and setters in Java.
I also learned how to work with arrays of objects and
connect different classes. I also learned
how encapsulation protects data through private fields
and public methods. This assignment helped me improve
my Java and OOP skills.