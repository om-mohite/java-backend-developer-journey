Java Backend Developer Journey

Day 04 – Java Fundamentals: Literals

1. Introduction to Literals

1.1 What is a Literal?

A Literal is a fixed value written directly in a Java program.

Example:

int age = 23;
String name = "Om";

Here, "23" and ""Om"" are Literals.

1.2 Types of Literals in Java

Java has different types of Literals:

1. Integer Literals
2. Floating-Point Literals
3. Character Literals
4. String Literals
5. Boolean Literals
6. Null Literal

2. Integer Literals

2.1 What are Integer Literals?

Integer Literals represent whole numbers without decimal points.

Example:

int age = 23;
int marks = 85;
int temperature = -10;

3. Floating-Point Literals

3.1 What are Floating-Point Literals?

Floating-Point Literals represent numbers containing decimal points.

Example:

float percentage = 85.5f;
double price = 99.99;

3.2 Important Rules

- Decimal values are treated as double by default.
- Use "f" or "F" for float literals.
- Use "d" or "D" for double literals (optional).

4. Character Literals

4.1 What are Character Literals?

Character Literals represent a single character enclosed in Single Quotes.

Example:

char grade = 'A';
char symbol = '@';
char number = '5';

5. String Literals

5.1 What are String Literals?

String Literals represent a sequence of characters enclosed in Double Quotes.

Example:

String name = "Om";
String city = "Mumbai";
String message = "Hello World";

5.2 Character vs String

- Character uses Single Quotes.
- String uses Double Quotes.

Example:

char grade = 'A';
String name = "Om";

6. Boolean Literals

6.1 What are Boolean Literals?

Boolean Literals represent only two values:

- "true"
- "false"

Example:

boolean isPassed = true;
boolean isFailed = false;

7. Null Literal

7.1 What is Null Literal?

The null literal represents the absence of a reference to an object.

Example:

String name = null;

Important Points:

- Null can be assigned to reference variables.
- Null cannot be assigned to primitive variables.
- Null and zero are different.

8. Decimal Literals

8.1 What are Decimal Literals?

Decimal Literals use digits from 0 to 9.

Example:

int number = 100;
int age = 23;

Decimal Number System has Base 10.

9. Binary Literals

9.1 What are Binary Literals?

Binary Literals represent numbers using only 0 and 1.

Binary Number System has Base 2.

Example:

int number = 0b1010;
int value = 0B1100;

10. Octal Literals

10.1 What are Octal Literals?

Octal Literals represent numbers using digits from 0 to 7.

Octal Number System has Base 8.

Example:

int number = 012;
int value = 025;

11. Hexadecimal Literals

11.1 What are Hexadecimal Literals?

Hexadecimal Literals use digits from 0 to 9 and letters A to F.

Hexadecimal Number System has Base 16.

Example:

int number = 0x10;
int value = 0x1A;

11.2 Number Systems Summary

Number System| Prefix| Base
Decimal| No prefix| 10
Binary| 0b or 0B| 2
Octal| 0| 8
Hexadecimal| 0x or 0X| 16

12. Underscore in Numeric Literals

12.1 What is Underscore in Numeric Literals?

Java allows underscores in numeric literals to improve readability.

Example:

int salary = 1_00_000;
int population = 10_00_000;

12.2 Important Rules

- Underscores can be placed between digits.
- They cannot be placed at the beginning or end.
- They cannot be placed immediately before or after a decimal point.

13. Escape Sequences

13.1 What are Escape Sequences?

Escape Sequences are special character combinations used inside String and Character literals.

They begin with a Backslash ("\").

13.2 Types of Escape Sequences

Escape Sequence| Purpose
\n| New Line
\t| Tab
\b| Backspace
\r| Carriage Return
\f| Form Feed
'| Single Quote
"| Double Quote
\| Backslash

13.3 Examples

System.out.println("Hello\nJava");
System.out.println("Hello\tWorld");
System.out.println("My name is \"Om\"");
System.out.println("Java\\Programming");

14. Type Suffixes

14.1 What are Type Suffixes?

Type Suffixes are letters written at the end of numeric literals to indicate their data type.

14.2 Types of Suffixes

Long Suffix:

long population = 100000L;

Float Suffix:

float price = 99.99f;

Double Suffix:

double salary = 25000.50d;

14.3 Important Points

- "L" or "l" represents Long.
- "F" or "f" represents Float.
- "D" or "d" represents Double.
- Long and Float suffixes are important when specifying those literal types.
- Double is the default type for floating-point literals.

15. Character Unicode Literals

15.1 What is Unicode?

Unicode is a standard system that assigns unique codes to characters from different languages and symbol sets.

15.2 Unicode Syntax

Unicode characters can be represented using "\u" followed by four hexadecimal digits.

Example:

char letter = '\u0041';

15.3 Examples

char letter = '\u0041';
char number = '\u0035';
char symbol = '\u20B9';

System.out.println(letter);
System.out.println(number);
System.out.println(symbol);

Output:

A
5
₹

16. Practical Implementation

16.1 Create a Java Class

Create a Java Class named:

"LiteralsPractice.java"

File Location:
"src/fundamentals/LiteralsPractice.java"

16.2 Java Program

package fundamentals;

public class LiteralsPractice {

    public static void main(String[] args) {

        // Integer Literals
        int age = 23;
        int marks = 85;

        // Floating-Point Literals
        float percentage = 85.5f;
        double price = 999.99;

        // Character Literal
        char grade = 'A';

        // String Literal
        String name = "Om";

        // Boolean Literal
        boolean isPassed = true;

        // Decimal Literal
        int decimalNumber = 100;

        // Binary Literal
        int binaryNumber = 0b1010;

        // Octal Literal
        int octalNumber = 012;

        // Hexadecimal Literal
        int hexadecimalNumber = 0x1A;

        // Underscore in Numeric Literals
        int salary = 1_00_000;
        int population = 10_00_000;

        // Escape Sequences
        System.out.println("Hello\nJava");
        System.out.println("Hello\tWorld");
        System.out.println("My name is \"Om\"");
        System.out.println("Java\\Programming");

        // Type Suffixes
        long totalPopulation = 100000L;
        float itemPrice = 99.99f;
        double productPrice = 999.99d;

        // Unicode Literals
        char unicodeLetter = '\u0041';
        char unicodeNumber = '\u0035';
        char unicodeRupee = '\u20B9';

        // Printing Values
        System.out.println(age);
        System.out.println(marks);
        System.out.println(percentage);
        System.out.println(price);
        System.out.println(grade);
        System.out.println(name);
        System.out.println(isPassed);

        System.out.println(decimalNumber);
        System.out.println(binaryNumber);
        System.out.println(octalNumber);
        System.out.println(hexadecimalNumber);

        System.out.println(salary);
        System.out.println(population);

        System.out.println(totalPopulation);
        System.out.println(itemPrice);
        System.out.println(productPrice);

        System.out.println(unicodeLetter);
        System.out.println(unicodeNumber);
        System.out.println(unicodeRupee);
    }
}

16.3 Program Output

Hello
Java
Hello   World
My name is "Om"
Java\Programming
23
85
85.5
999.99
A
Om
true
100
10
10
26
100000
1000000
100000
99.99
999.99
A
5
₹

Process finished with exit code 0