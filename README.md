# Assignment 1: Object-Oriented Student Management System

## A. Project Overview

This project is a simple **Student Management System** written in Java. It stores information about students, groups them into a course and performs basic calculations on their data (average GPA, highest GPA, number of honors students, total credits).

The program consists of three classes:

| Class | Purpose |
|---|---|
| `Student` | Stores data about one student: name, ID, major, GPA and earned credits |
| `Course` | Represents a course with an instructor and an array of `Student` objects |
| `Main` | Driver program that creates objects, modifies them and prints the results |

**How the project uses the learned topics:**

- **Data types and variables:** `String`, `int`, `double`, `boolean`, constants (`static final`)
- **Conditions:** validation in setters, `isHonors()`, search for maximum values
- **Loops:** `for` and for-each loops over arrays of students
- **Arrays of objects:** `Student[]` in `Main` and inside `Course`
- **Classes, objects, constructors, methods:** `Student` and `Course` classes with their own constructors and methods
- **Encapsulation and data hiding:** all fields are `private` and accessible only through getters and setters
- **Composition:** a `Course` object contains an array of `Student` objects
- **Error handling:** invalid indexes and invalid data (negative credits, GPA outside 0.0–4.0, empty names) are detected and reported

## B. Class Descriptions

### Student

**Fields (all `private`):**

| Field | Type | Description |
|---|---|---|
| `name` | `String` | Full name of the student |
| `id` | `String` | Student ID |
| `major` | `String` | Academic program |
| `gpa` | `double` | Current GPA (0.0–4.0) |
| `credits` | `int` | Total earned credits |

**Constructor:** `Student(String name, String id, String major)` sets the name, ID and major. GPA is initialized to `0.0` and credits to `0`. The constructor uses setters, so the input data is validated already when the object is created.

**Methods:**

- **Getters and setters** for all five fields. Setters check the data before saving it: name, ID and major cannot be empty, GPA must be between 0.0 and 4.0, credits cannot be negative. Invalid values throw an `IllegalArgumentException`.
- `addCredits(int c)` adds credits to the current total (only positive values are accepted).
- `updateGPA(double newGPA)` sets a new GPA (validated through `setGpa`).
- `isHonors()` returns `true` if GPA is 3.5 or higher.
- `toString()` (overridden from `Object`) returns a readable text representation of the student.

### Course

**Fields (all `private`):** `courseName`, `instructor` and `students` — an array of `Student` objects.

**Composition:** `Course` *has* students. The array of `Student` objects is a part of the course object, which is a "has-a" relationship between the two classes.

**Constructor:** `Course(String courseName, String instructor, int size)` creates the course and an empty array of the given size.

**Methods:**

- `addStudent(Student s, int index)` puts a student into the array at the given index. If the index is out of range or the student is `null`, an error message is printed and the method returns `false` instead of crashing the program.
- `courseAverageGPA()` calculates the average GPA of all enrolled students. Empty slots (`null`) are skipped.
- `highestCreditStudent()` returns the student with the most credits.
- `toString()` returns a summary of the course: name, instructor, list of students and average GPA.
- Getters and setters for `courseName` and `instructor`.

### Main

The driver program:

1. Creates an array of five `Student` objects.
2. Updates their GPAs and credits using `updateGPA()` and `addCredits()`.
3. Prints all students using `toString()`.
4. Creates a `Course`, adds the students to it and prints the course summary.
5. Prints the highest-credit student and the course average GPA.
6. Processes the student array with three static methods:
   - `Student getTopStudent(Student[] arr)` — student with the highest GPA
   - `int countHonors(Student[] arr)` — number of honors students
   - `int totalCredits(Student[] arr)` — sum of all credits
7. Demonstrates getters and setters (a student transfers to another program, the course title is updated).
8. Demonstrates error handling (invalid index, invalid GPA, negative credits).

## C. Instructions to Compile and Run

Requirements: Java JDK 17 or newer.

```bash
cd src
javac *.java
java Main
```

The project can also be opened in IntelliJ IDEA: open the project folder, mark `src` as *Sources Root* and run `Main.main()`.

## D. Screenshots

### Students, course and array processing
![Program output part 1](docs/screenshots/output1.png)

### Getters/setters demo and error handling
![Program output part 2](docs/screenshots/output2.png)

**Results of the program:**

| Calculation | Result |
|---|---|
| Course average GPA | 3.36 |
| Highest-credit student | Olzhas Tolen (60 credits) |
| Highest GPA student | Olzhas Tolen (3.80) |
| Number of honors students | 3 |
| Total credits earned | 200 |

## E. Reflection

While working on this assignment I practiced the main ideas of object-oriented programming in Java. I learned how to design a class with private fields, a constructor and methods, and how one class can contain objects of another class (composition). I also practiced working with arrays of objects: going through them with loops, finding maximum values, counting elements that meet a condition and calculating sums and averages. Using Git with separate commits for each step helped me keep the work organized.

The main challenge was handling incorrect data and empty array slots. At first it was easy to forget that an array of objects contains `null` values until students are added, which can cause a `NullPointerException`, so I added checks in every loop. Encapsulation turned out to be very useful here: since all fields are private and can only be changed through setters, the validation is written in one place, and the object can never get an invalid state such as a negative number of credits or a GPA above 4.0. This makes the code safer, easier to maintain and easier to change later.