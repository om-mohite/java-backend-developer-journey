Java Backend Developer Journey

Day 03 – Java Fundamentals: Data Types

1. Introduction to Data Types

1.1 What is a Data Type?

A Data Type specifies the type of value that a variable can store in a Java program.

It defines the kind of data, memory requirements, and valid operations for a variable.

Example:

int age = 23;
String name = "om";

1.2 Why Data Types are Used

Data Types are used to:

- Specify the type of data stored in a variable.
- Define the memory requirements for primitive values.
- Perform valid operations on stored data.
- Maintain data correctness in a program.

1.3 Types of Data Types

Java Data Types are mainly divided into two categories:

- Primitive Data Types
- Non-Primitive Data Types

2. Primitive Data Types

2.1 What are Primitive Data Types?

Primitive Data Types are the basic built-in data types in Java used to store simple values.

Java provides 8 Primitive Data Types.

2.2 Integer Data Types

Integer Data Types are used to store whole numbers.

byte:

- Size: 1 byte
- Range: -128 to 127

short:

- Size: 2 bytes
- Range: -32,768 to 32,767

int:

- Size: 4 bytes
- Used to store integer values.

long:

- Size: 8 bytes
- Used to store large integer values.
- The L suffix is used for long literals when required.

Examples:

byte age = 22;
short year = 2026;
int salary = 25000;
long population = 100000L;

2.3 Floating-Point Data Types

Floating-Point Data Types are used to store decimal numbers.

float:

- Size: 4 bytes
- Provides approximately 6–7 significant decimal digits.
- The f suffix is used for float literals.

double:

- Size: 8 bytes
- Provides approximately 15–16 significant decimal digits.
- It is the default type for decimal literals.

Examples:

float percentage = 85.5f;
double price = 999.99;

2.4 Character Data Type

The char data type is used to store a single UTF-16 code unit.

- Size: 2 bytes
- Uses single quotation marks.
- Range: '\u0000' to '\uffff'.

Example:

char grade = 'A';

2.5 Boolean Data Type

The boolean data type is used to store logical values.

It has two possible values:

- true
- false

Example:

boolean isPassed = true;

Note:
Java does not specify a fixed storage size for boolean.

2.6 Summary of Primitive Data Types

Data Type| Size
byte| 1 byte
short| 2 bytes
int| 4 bytes
long| 8 bytes
float| 4 bytes
double| 8 bytes
char| 2 bytes
boolean| Not specified

3. Non-Primitive Data Types

3.1 What are Non-Primitive Data Types?

Non-Primitive Data Types are also known as Reference Data Types.

They are used to refer to objects and more complex data structures.

Examples:

- String
- Array
- Class
- Object
- Interface

4. String Data Type

4.1 What is String?

String is a non-primitive data type used to store a sequence of characters.

- String is a class in Java.
- Text values are written inside double quotation marks.
- String variables can store names, cities, and other text.

Syntax:

String variableName = "value";

Example:

String name = "Om";
String city = "Mumbai";

System.out.println(name);
System.out.println(city);

Output:

Om
Mumbai

5. Array Introduction

5.1 What is an Array?

An Array is used to store multiple values of the same data type in a single variable.

Example:

int[] marks = {80, 85, 90, 75, 95};

5.2 Why Arrays are Used

Arrays are used to:

- Store multiple values in one variable.
- Avoid declaring many separate variables.
- Access elements using their index.

5.3 Array Index

- Array indexing starts from 0.
- The first element has index 0.
- The second element has index 1.
- The third element has index 2.

Example:

int[] marks = {80, 85, 90};

System.out.println(marks[0]);

Output:

80

5.4 Different Data Types of Arrays

Arrays can store values of different component types.

Examples:

int[] marks = {80, 85, 90};

String[] names = {"Om", "Rahul", "Amit"};

double[] prices = {99.5, 150.75};

char[] grades = {'A', 'B', 'C'};

boolean[] results = {true, false, true};

6. Array Declaration, Creation and Initialization

6.1 Array Declaration

Declaration means declaring an array variable by specifying its data type and name.

Example:

int[] marks;

6.2 Array Creation

Creation means allocating memory for an array using the new keyword.

Example:

marks = new int[5];

Here, 5 represents the number of elements in the array.

6.3 Array Initialization

Initialization means assigning values to array elements.

Example:

marks[0] = 80;
marks[1] = 85;
marks[2] = 90;
marks[3] = 75;
marks[4] = 95;

6.4 Declaration vs Creation vs Initialization

- Declaration: int[] marks;
- Creation: marks = new int[5];
- Initialization: marks[0] = 80;

7. Array Default Values

7.1 What are Array Default Values?

When an array is created using the new keyword, Java automatically assigns default values to its elements.

7.2 Default Values of Array Elements

Data Type| Default Value
byte| 0
short| 0
int| 0
long| 0
float| 0.0
double| 0.0
char| '\u0000'
boolean| false
Reference Types| null

Example:

int[] numbers = new int[3];

System.out.println(numbers[0]);
System.out.println(numbers[1]);
System.out.println(numbers[2]);

Output:

0
0
0

Note:

Default values apply to array elements. They are different from uninitialized local variables.

8. Practical Implementation

8.1 Create a Java Class

File Name: DataTypesPractice.java

Package: fundamentals

File Location: src/fundamentals/DataTypesPractice.java

8.2 Java Program

package fundamentals;

public class DataTypesPractice {

public static void main(String[] args) {

    // Primitive Data Types

    byte age = 22;
    short year = 2026;
    int salary = 25000;
    long population = 100000L;

    float percentage = 85.5f;
    double price = 999.99;

    char grade = 'A';
    boolean isPassed = true;

    System.out.println(age);
    System.out.println(year);
    System.out.println(salary);
    System.out.println(population);
    System.out.println(percentage);
    System.out.println(price);
    System.out.println(grade);
    System.out.println(isPassed);

    // String Data Type

    String name = "Om";
    String city = "Mumbai";

    System.out.println(name);
    System.out.println(city);

    // Array Practical

    int[] marks = {80, 85, 90, 75, 95};

    System.out.println(marks[0]);
    System.out.println(marks[1]);
    System.out.println(marks[2]);
    System.out.println(marks[3]);
    System.out.println(marks[4]);

    // Array Default Values

    int[] numbers = new int[3];

    System.out.println(numbers[0]);
    System.out.println(numbers[1]);
    System.out.println(numbers[2]);
}

}

8.3 Program Output

22
2026
25000
100000
85.5
999.99
A
true
Om
Mumbai
80
85
90
75
95
0
0
0