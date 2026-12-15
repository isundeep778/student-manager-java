# Student Manager (Java)

A command-line application for adding, listing, searching, updating and deleting student records. Data is saved locally between runs. Built with the Java standard library; no external dependencies are needed.

## Run locally

Install a JDK (Java 11 or later), then open a terminal in this project folder.

```sh
mkdir -p out
javac -d out *.java
java -cp out Main
```

Choose a menu number. To add a record, enter a positive ID, name, course and CGPA from 0 to 10. Deletion requires typing `yes`. Records are stored in `data/students.tsv` relative to the folder where you run the program.

## How the code works

- `Student.java` models a student using private fields, a constructor, validation and getters. Its `toString()` formats the record.
- `StudentRepository.java` uses a map keyed by ID for lookup, returns a sorted list, and writes records to a local file. It rejects duplicate IDs and missing records.
- `Main.java` reads console input using `Scanner`, routes menu choices with a switch, and handles invalid input and file errors.

Topics to explain include encapsulation, constructors, final fields, collections, `Optional`, exceptions, file I/O, and the difference between searching a map and scanning a list.

## Project notes

This is a single-user learning project. It uses a local text file instead of a database and does not include a graphical interface or authentication. Use fictional student data in public repositories.
