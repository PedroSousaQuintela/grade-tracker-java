# Academic Grade Tracker (Java)

### The Problem
In many basic console applications, data is lost the moment the program is closed. This makes it impossible to track progress over time or maintain records between sessions.

### The Solution
I built a Java application that utilizes **File I/O** to persist data. The system allows users to create student objects, calculate GPAs dynamically, and save all records to a local text file (`students.txt`). When the program relaunches, it automatically reloads the previous state.

### Tech Stack
* **Language:** Java
* **Concepts:** OOP (Classes/Objects), ArrayLists, File I/O (BufferedReader/BufferedWriter), Exception Handling.
* **IDE:** VS Code

### How to Run
1.  Compile the source files: `javac *.java`
2.  Run the main class: `java Main`
