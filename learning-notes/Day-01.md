Java Backend Developer Journey

Day 01 – Java Fundamentals

1. Programming Fundamentals

1.1 Introduction to Programming

Programming is the process of writing instructions that tell a computer how to perform specific tasks.

A program is a set of instructions written using a programming language.

1.2 Types of Programming Languages

Programming languages are commonly classified into three categories:

Machine Language

- The lowest-level programming language.
- Uses binary digits (0 and 1).
- Directly understood by computer hardware.

Assembly Language

- Uses short instructions called mnemonics.
- Examples: "ADD", "SUB", "MOV".
- Requires an assembler to translate instructions into machine code.

High-Level Language

- Uses syntax that is easier for humans to read and write.
- Examples: Java, Python, C, C++.
- Requires translation into a form that the computer can execute.

1.3 Compiler and Interpreter

Compiler

- Translates source code into another form that can be executed.
- In Java, the compiler ("javac") converts ".java" source files into ".class" files containing bytecode.

Interpreter

- Executes instructions by reading and processing them.
- The JVM uses an interpreter to execute Java bytecode.

2. Introduction to Java

2.1 Overview of Java

Java is a high-level, class-based, object-oriented programming language.

It is widely used to develop web applications, enterprise applications, desktop applications, and backend systems.

2.2 History of Java

- Java was developed at Sun Microsystems.
- James Gosling led the development team, known as the Green Team.
- The project originally used the name Oak.
- The language was publicly introduced as Java in 1995.
- Oracle acquired Sun Microsystems in 2010.

2.3 Key Features of Java

- Simple: Designed with a relatively easy-to-understand syntax.
- Object-Oriented: Organizes programs using classes and objects.
- Platform Independent: Java bytecode can run on systems with a compatible JVM.
- Secure: Provides features such as bytecode verification and controlled access.
- Robust: Supports exception handling and automatic memory management.
- Multithreaded: Supports multiple threads running concurrently.
- High Performance: Uses Just-In-Time (JIT) compilation to improve execution speed.
- Distributed: Supports network-based application development.
- Dynamic: Supports loading classes and libraries at runtime.
- Architecture Neutral: Bytecode is not tied to a specific processor architecture.
- Portable: Java programs can run across compatible platforms.

2.4 Applications of Java

Java is used in:

- Banking applications
- Web applications
- Enterprise applications
- Desktop applications
- Cloud-based applications

3. Java Development Architecture

3.1 JDK (Java Development Kit)

- Provides tools required to develop Java applications.
- Includes the Java compiler ("javac") and other development tools.
- Includes the runtime components required to run Java programs.

3.2 JRE (Java Runtime Environment)

- Provides the environment required to run Java applications.
- Includes the JVM and supporting libraries.

3.3 JVM (Java Virtual Machine)

- Executes Java bytecode.
- Provides a runtime environment for Java applications.
- Helps Java programs run on different platforms through compatible JVM implementations.

3.4 Java Compilation and Execution Process

The Java program follows this process:

Java Source Code (.java)
|
v
Java Compiler
(javac)
|
v
Bytecode (.class)
|
v
JVM
|
v
Program Execution

4. Java Virtual Machine Architecture

The JVM consists of major components responsible for loading, storing, and executing Java bytecode.

4.1 Class Loader

The Class Loader loads compiled ".class" files into the JVM.

Its main phases are:

- Loading: Loads class files.
- Linking: Verifies and prepares class information.
- Initialization: Initializes static variables and executes static initialization blocks.

4.2 Runtime Data Areas

Runtime Data Areas are memory areas used by the JVM during program execution.

Heap

- Stores objects and their instance data.
- Garbage Collection manages memory occupied by objects that are no longer reachable.

Java Stack

- Stores method call information and local variables.
- Each method call creates a Stack Frame.
- The Stack Frame is removed when the method finishes execution.

Method Area

- Stores class-related information, method information, and runtime constant pool data.

PC Register

- Each thread has its own PC Register.
- Keeps track of the current JVM instruction being executed by that thread.

Native Method Stack

- Supports execution of native methods written in languages such as C or C++.

4.3 Execution Engine

The Execution Engine executes Java bytecode.

Its main components include:

- Interpreter: Reads and executes bytecode instructions.
- JIT Compiler: Compiles frequently executed bytecode into native machine code to improve performance.

4.4 Garbage Collection

Garbage Collection automatically manages memory by identifying and removing objects that are no longer reachable by the application.

5. Java Project Structure

A Java project uses folders and packages to organize source code.

5.1 src Folder

- The "src" folder contains Java source files.
- It is commonly used as the source directory in a Java project.

5.2 Package

- A package groups related Java classes.
- It helps organize code and avoid naming conflicts.

Example:

package fundamentals;

5.3 Import

- The "import" statement allows a Java program to use classes from other packages.

Example:

import java.util.Scanner;

5.4 Class

- A class is a basic building block of Java programs.
- It defines the structure and behavior of objects.

6. Java Program Structure

6.1 Basic Java Program

public class HelloWorld {
public static void main(String[] args) {
System.out.println("Hello World!");
}
}

6.2 Components of a Java Program

- "public": An access modifier.
- "class": A keyword used to declare a class.
- "HelloWorld": The class name.
- "static": Allows the method to be called without creating an object of the class.
- "void": Indicates that the method does not return a value.
- "main": The entry-point method of a Java application.
- "String[] args": An array parameter used to receive command-line arguments.

6.3 Curly Braces

Curly braces "{ }" define the beginning and end of a block of code.

6.4 Semicolon

A semicolon ";" marks the end of a Java statement.

6.5 Print and Println

System.out.print()

- Displays output without moving to a new line.

System.out.println()

- Displays output and moves to a new line.

6.6 Comments in Java

Comments are used to explain code and are ignored during program execution.

Single-Line Comment

// This is a single-line comment

Multi-Line Comment

/*
This is a multi-line comment
*/

Documentation Comment

/**
* This is a documentation comment
  */

6.7 Keywords and Identifiers

Keywords

- Reserved words that have predefined meanings in Java.
- Examples: "class", "public", "static", "void".

Identifiers

- Names given to classes, methods, and variables.
- Must follow Java naming rules.
- Cannot contain spaces.
- Cannot start with a number.
- Java identifiers are case-sensitive.

6.8 Naming Conventions

- PascalCase: Used for class names. Example: "HelloWorld".
- camelCase: Used for method and variable names. Example: "studentName".
- UPPER_SNAKE_CASE: Commonly used for constants. Example: "MAX_VALUE".

7. Practical Implementation

7.1 Create a Java Class

File Name: "HelloWorld.java"

Package: "fundamentals"

7.2 Java Program

package fundamentals;

public class HelloWorld {
public static void main(String[] args) {
System.out.println("Hello World!");
}
}

7.3 Program Output

Hello World!