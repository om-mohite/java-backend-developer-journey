Java Backend Developer Journey

Day 05 – Java Fundamentals: Type Casting and Type Conversion

1. Introduction to Type Conversion

Type Conversion म्हणजे एका data type मधील value दुसऱ्या data type मध्ये convert करणे.

Java मध्ये एका data type मधील value दुसऱ्या data type मध्ये convert करण्यासाठी Type Conversion वापरले जाते.

Example:

int number = 100;
double convertedNumber = number;

2. What is Type Casting?

Type Casting म्हणजे एका data type मधील value दुसऱ्या data type मध्ये convert करण्याची प्रक्रिया.

Java मध्ये Type Casting चे दोन मुख्य प्रकार आहेत:

- Implicit Type Casting (Widening)
- Explicit Type Casting (Narrowing)

3. Implicit Type Casting (Widening)

Implicit Type Casting मध्ये Java automatically छोट्या data type मधील value मोठ्या data type मध्ये convert करते.

याला Widening Type Casting असे म्हणतात.

Example:

int number = 100;
double convertedNumber = number;

System.out.println(convertedNumber);

Output:

100.0

4. Explicit Type Casting (Narrowing)

Explicit Type Casting मध्ये programmer स्वतः casting operator वापरून मोठ्या data type मधील value छोट्या data type मध्ये convert करतो.

याला Narrowing Type Casting असे म्हणतात.

Example:

double price = 99.99;
int convertedPrice = (int) price;

System.out.println(convertedPrice);

Output:

99

5. Difference Between Widening and Narrowing

Widening| Narrowing
Smaller data type to larger data type| Larger data type to smaller data type
Automatic conversion| Explicit conversion
Casting operator आवश्यक नाही| Casting operator आवश्यक आहे
Value साधारणपणे जशीच्या तशी राहते| Data loss होऊ शकतो

6. Type Promotion

Java मध्ये arithmetic operations करताना "byte", "short" आणि "char" सारखे data types automatically "int" मध्ये promote होतात.

याला Type Promotion म्हणतात.

Example:

byte firstNumber = 10;
byte secondNumber = 20;

int result = firstNumber + secondNumber;

System.out.println(result);

Output:

30

7. Data Loss in Type Casting

एका मोठ्या data type मधील value छोट्या data type मध्ये convert करताना काही माहिती किंवा अचूकता कमी होऊ शकते.

याला Data Loss म्हणतात.

Example:

double price = 99.99;
int convertedPrice = (int) price;

System.out.println(convertedPrice);

Output:

99

येथे decimal part काढला जातो.

8. Casting Between Numeric Data Types

एका numeric data type मधील value दुसऱ्या numeric data type मध्ये convert करता येते.

Example:

int number = 100;
double convertedNumber = number;

System.out.println(convertedNumber);

Output:

100.0

Explicit Casting Example:

double value = 50.75;
int result = (int) value;

System.out.println(result);

Output:

50

9. Character to Integer Conversion

Java मध्ये "char" data type मधील character चे numeric Unicode value "int" मध्ये convert करता येते.

Example:

char letter = 'A';
int asciiValue = letter;

System.out.println(asciiValue);

Output:

65

येथे character "A" चे Unicode value 65 आहे.

10. Integer to Character Conversion

Java मध्ये "int" मधील numeric value ला "char" मध्ये convert करता येते.

यासाठी Explicit Type Casting वापरले जाते.

Example:

int number = 65;
char letter = (char) number;

System.out.println(letter);

Output:

A

11. Type Conversion with Expressions

Java मध्ये expressions मधील values वर arithmetic operations केले जातात.

Expression चा result दुसऱ्या data type च्या variable मध्ये store करता येतो.

Example:

int firstValue = 10;
int secondValue = 20;

double result = firstValue + secondValue;

System.out.println(result);

Output:

30.0

येथे addition आधी "int" मध्ये होते आणि नंतर result "double" variable मध्ये store होतो.

12. Practical Examples

12.1 Implicit Type Casting

int number = 100;
double convertedNumber = number;

System.out.println(convertedNumber);

12.2 Explicit Type Casting

double price = 99.99;
int convertedPrice = (int) price;

System.out.println(convertedPrice);

12.3 Type Promotion

byte firstNumber = 10;
byte secondNumber = 20;

int result = firstNumber + secondNumber;

System.out.println(result);

12.4 Character to Integer Conversion

char letter = 'A';
int asciiValue = letter;

System.out.println(asciiValue);

12.5 Integer to Character Conversion

int number = 65;
char letter = (char) number;

System.out.println(letter);

12.6 Type Conversion with Expressions

int firstValue = 10;
int secondValue = 20;

double result = firstValue + secondValue;

System.out.println(result);

13. Practical Implementation

13.1 Create a Java Class

File Name: "TypeCastingPractice.java"

Location: "src/fundamentals/TypeCastingPractice.java"

13.2 Java Program

package fundamentals;

public class TypeCastingPractice {

    public static void main(String[] args) {

        // 1. Implicit Type Casting (Widening)

        int number = 100;
        double convertedNumber = number;

        System.out.println("Integer Value: " + number);
        System.out.println("Double Value: " + convertedNumber);


        // 2. Explicit Type Casting (Narrowing)

        double price = 99.99;
        int convertedPrice = (int) price;

        System.out.println("Original Double Value: " + price);
        System.out.println("Converted Integer Value: " + convertedPrice);


        // 3. Type Promotion

        byte firstNumber = 10;
        byte secondNumber = 20;

        int result = firstNumber + secondNumber;

        System.out.println("First Number: " + firstNumber);
        System.out.println("Second Number: " + secondNumber);
        System.out.println("Addition Result: " + result);


        // 4. Character to Integer Conversion

        char letter = 'A';
        int asciiValue = letter;

        System.out.println("Character: " + letter);
        System.out.println("Integer Value: " + asciiValue);


        // 5. Integer to Character Conversion

        int characterNumber = 65;
        char convertedCharacter = (char) characterNumber;

        System.out.println("Integer Number: " + characterNumber);
        System.out.println("Converted Character: " + convertedCharacter);


        // 6. Type Conversion with Expressions

        int firstValue = 10;
        int secondValue = 20;

        double expressionResult = firstValue + secondValue;

        System.out.println("First Value: " + firstValue);
        System.out.println("Second Value: " + secondValue);
        System.out.println("Expression Result: " + expressionResult);

    }
}

13.3 Program Output

Integer Value: 100
Double Value: 100.0
Original Double Value: 99.99
Converted Integer Value: 99
First Number: 10
Second Number: 20
Addition Result: 30
Character: A
Integer Value: 65
Integer Number: 65
Converted Character: A
First Value: 10
Second Value: 20
Expression Result: 30.0

Process finished with exit code 0