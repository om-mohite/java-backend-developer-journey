Java Backend Developer Journey

Day 02 – Java Fundamentals: Variables

1. Introduction to Variables

1.1 What is a Variable?

A variable is a named memory location used to store data in a Java program.

A variable allows a program to store, access, and modify data during execution.

Example:

int age = 23;
String name = "om";

1.2 Why Variables are Used

Variables are used to:

- Store data in a program.
- Reuse stored values whenever required.
- Modify values during program execution.
- Make programs easier to manage and understand.

2. Variable Declaration, Initialization and Assignment

2.1 Variable Declaration

Declaration means creating a variable by specifying its data type and name.

Example:

int age;

2.2 Variable Initialization

Initialization means assigning the first value to a variable.

Example:

int age = 22;

2.3 Variable Assignment

Assignment means assigning or updating a value in an already declared variable.

Example:

int age = 22;
age = 23;

3. Variable Naming Rules

Variable names are identifiers used to identify variables in a Java program.

The following rules must be followed:

- A variable name can start with a letter, underscore (_) or dollar sign ($).
- A variable name cannot start with a digit.
- Spaces are not allowed in variable names.
- Java keywords cannot be used as variable names.
- Variable names are case-sensitive.
- Special characters such as @, # and - are not allowed.
- Camel case is recommended for variable naming.

Examples:

Valid Variable Names:

- age
- studentName
- student_age
- $salary
- _number

Invalid Variable Names:

- 1age
- student name
- my-age
- class

4. Types of Variables in Java

Java has three main types of variables:

4.1 Local Variable

- A local variable is declared inside a method, constructor, or block.
- It can be accessed only within its declared scope.
- It must be initialized before use.
- It does not receive a default value.

Example:

public class Example {
public static void main(String[] args) {
int age = 23;
System.out.println(age);
}
}

4.2 Instance Variable

- An instance variable is declared inside a class but outside methods, constructors, and blocks.
- Each object has its own copy of an instance variable.
- It receives a default value if no value is assigned.
- It is accessed using an object.

Example:

public class Student {
int studentAge = 21;
}

4.3 Static Variable

- A static variable is declared inside a class using the static keyword.
- It belongs to the class rather than individual objects.
- It is shared among all objects of that class.
- It receives a default value if no value is assigned.
- It can be accessed using the class name.

Example:

public class Student {
static int collegeCode = 101;
}

5. Default Values of Variables

Instance and static variables receive default values automatically when no value is assigned.

Default Values of Primitive Data Types:

- byte = 0
- short = 0
- int = 0
- long = 0L
- float = 0.0f
- double = 0.0d
- char = '\u0000'
- boolean = false

Default Value of Reference Types:

- String = null
- Other reference types = null

Note:

- Local variables do not receive default values.
- Instance and static variables receive default values automatically.

6. Constants in Java

6.1 Introduction to Constants

A constant is a variable whose value cannot be reassigned after initialization.

6.2 final Keyword

- The final keyword is used to declare constants.
- Once a final variable is initialized, its value cannot be changed.
- Constant names are commonly written using uppercase letters.

Example:

final int MAX_MARKS = 100;

7. Variable Scope and Lifetime

7.1 Variable Scope

Scope defines the area of a program where a variable can be accessed.

Example:

{
int number = 50;
System.out.println(number);
}

The variable number can be accessed only inside the block where it is declared.

7.2 Variable Lifetime

Lifetime defines how long a variable exists during program execution.

- Local Variable: Exists during the execution of its method or block.
- Instance Variable: Associated with the lifetime of its object.
- Static Variable: Associated with the class lifecycle.

8. Practical Implementation

8.1 Create a Java Class

File Name: VariablesPractice.java

Package: fundamentals

8.2 Java Program

package fundamentals;

public class VariablesPractice {

int studentAge = 21;
static int collegeCode = 101;

int defaultAge;
static int defaultMarks;

double defaultPrice;
float defaultPercentage;
char defaultGrade;
boolean isPassed;
String studentName;

final int MAX_MARKS = 100;

public static void main(String[] args) {

    int age = 23;
    String name = "om";
    int marks = 100;

    VariablesPractice obj = new VariablesPractice();

    {
        int number = 50;
        System.out.println(number);
    }

    System.out.println(age);
    System.out.println(name);
    System.out.println(marks);

    System.out.println(obj.studentAge);
    System.out.println(VariablesPractice.collegeCode);

    System.out.println(obj.defaultAge);
    System.out.println(VariablesPractice.defaultMarks);

    System.out.println(obj.defaultPrice);
    System.out.println(obj.defaultPercentage);
    System.out.println(obj.defaultGrade);
    System.out.println(obj.isPassed);
    System.out.println(obj.studentName);

    System.out.println(obj.MAX_MARKS);

    System.out.println("Main method completed");
}

}

8.3 Program Output

50
23
om
100
21
101
0
0
0.0
0.0

false
null
100
Main method completeds