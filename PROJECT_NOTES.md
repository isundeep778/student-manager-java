# Project explanation

Student Manager is a Java command line application that manages student records. It supports adding, listing, searching, updating and deleting records. Changes are saved to a local tab-separated file so records remain available after restarting the program.

The application separates the student model, repository and menu. The `Student` class uses private fields, a constructor and getters to keep record data consistent. It validates IDs, names, courses and CGPA values. The repository uses a `LinkedHashMap` keyed by student ID for lookup and duplicate detection. It sorts records by ID when listing them and uses Java NIO to read and write the data file.

The menu uses `Scanner` for input and a switch statement to select an operation. Invalid input and file errors are handled with exceptions. Deletion asks for confirmation. The repository writes changes to a temporary file before replacing the data file.

This project demonstrates Java classes, encapsulation, collections, exception handling and file I/O. It is a single-user console application. A future improvement could replace the text file with a database and add a graphical interface.
