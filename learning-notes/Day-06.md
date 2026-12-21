Java Backend Developer Journey

Day 06 – Java Fundamentals: Operators

1. Introduction to Operators

मराठी: Operators म्हणजे विशेष चिन्हे (Symbols) जी Variables किंवा Values वर वेगवेगळ्या Operations करण्यासाठी वापरली जातात.

English: Operators are special symbols used to perform different operations on variables and values in a Java program.

Example:

int a = 10;
int b = 20;

int result = a + b;

System.out.println(result);

Output:

30

2. Types of Operators in Java

मराठी: Java मध्ये वेगवेगळ्या Operations करण्यासाठी विविध प्रकारचे Operators वापरले जातात.

English: Java provides different types of operators to perform arithmetic, comparison, logical, assignment, and bit-level operations.

Main Types:

1. Arithmetic Operators
2. Unary Operators
3. Assignment Operators
4. Relational Operators
5. Logical Operators
6. Bitwise Operators
7. Shift Operators
8. Ternary Operator

3. Arithmetic Operators

मराठी: Arithmetic Operators चा उपयोग गणिती क्रिया करण्यासाठी केला जातो.

English: Arithmetic Operators are used to perform mathematical operations on numeric values.

Operator| Name| Meaning
+| Addition| बेरीज
-| Subtraction| वजाबाकी
*| Multiplication| गुणाकार
/| Division| भागाकार
%| Modulus| बाकी

Example:

int a = 20;
int b = 10;

System.out.println(a + b);
System.out.println(a - b);
System.out.println(a * b);
System.out.println(a / b);
System.out.println(a % 3);

Output:

30
10
200
2
2

4. Unary Operators

मराठी: Unary Operators फक्त एका Operand वर Operation करतात.

English: Unary Operators perform operations on only one operand.

Operator| Name
+| Unary Plus
-| Unary Minus
++| Increment
--| Decrement
!| Logical Complement

4.1 Pre-Increment

मराठी: Variable ची value आधी 1 ने वाढवली जाते आणि नंतर वापरली जाते.

English: The variable value is increased by 1 before it is used.

int number = 10;
int result = ++number;

Output: "result = 11"

4.2 Post-Increment

मराठी: आधी सध्याची value वापरली जाते आणि नंतर 1 ने वाढवली जाते.

English: The current value is used first and then increased by 1.

int number = 10;
int result = number++;

Output: "result = 10", "number = 11"

4.3 Pre-Decrement

मराठी: Value आधी 1 ने कमी केली जाते.

English: The value is decreased by 1 before it is used.

int number = 10;
int result = --number;

Output: "result = 9"

4.4 Post-Decrement

मराठी: आधी जुनी value वापरली जाते आणि नंतर 1 ने कमी केली जाते.

English: The current value is used first and then decreased by 1.

int number = 10;
int result = number--;

Output: "result = 10", "number = 9"

4.5 Unary Plus and Unary Minus

मराठी: Unary Plus positive value दर्शवतो आणि Unary Minus value चे चिन्ह उलट करतो.

English: Unary Plus indicates a positive value, while Unary Minus changes the sign of a value.

int number = 10;

System.out.println(+number);
System.out.println(-number);

Output:

10
-10

4.6 Logical Complement

मराठी: Boolean value उलट करण्यासाठी Logical Complement वापरला जातो.

English: Logical Complement reverses a Boolean value.

boolean result = true;

System.out.println(!result);

Output:

false

5. Assignment Operators

मराठी: Assignment Operators चा उपयोग Variable मध्ये Value Assign करण्यासाठी किंवा त्याची Value Update करण्यासाठी केला जातो.

English: Assignment Operators are used to assign values to variables or update their existing values.

Operator| Example| Equivalent
=| a = 10| Assign value
+=| a += 5| a = a + 5
-=| a -= 5| a = a - 5
*=| a *= 5| a = a * 5
/=| a /= 5| a = a / 5
%=| a %= 5| a = a % 5

Example:

int number = 10;

number += 5;

System.out.println(number);

Output:

15

6. Relational Operators

मराठी: Relational Operators चा उपयोग दोन Values ची तुलना करण्यासाठी केला जातो. यांचा Result Boolean म्हणजे true किंवा false असतो.

English: Relational Operators are used to compare two values. Their result is always a Boolean value: true or false.

Operator| Meaning
==| Equal to
!=| Not equal to
>| Greater than
<| Less than
>=| Greater than or equal to
<=| Less than or equal to

Example:

int a = 20;
int b = 10;

System.out.println(a > b);
System.out.println(a == b);

Output:

true
false

7. Logical Operators

मराठी: Logical Operators चा उपयोग दोन किंवा अधिक Boolean Conditions तपासण्यासाठी केला जातो.

English: Logical Operators are used to combine or reverse two or more Boolean conditions.

Operator| Name| Meaning
&&| Logical AND| दोन्ही Conditions true असणे
||| Logical OR| किमान एक Condition true असणे
!| Logical NOT| Condition उलट करणे

Example:

int age = 20;
boolean hasLicense = true;

System.out.println(age >= 18 && hasLicense);

Output:

true

Note: "&&" आणि "||" हे Short-Circuit Operators आहेत. पहिल्या Condition वरून Result निश्चित झाल्यास दुसरी Condition evaluate केली जात नाही.

8. Bitwise Operators

मराठी: Bitwise Operators हे Integer Values च्या Binary Bits वर Operation करतात.

English: Bitwise Operators perform operations on individual binary bits of integer values.

Operator| Name
&| Bitwise AND
|| Bitwise OR
^| Bitwise XOR
~| Bitwise Complement

Example:

int a = 5;
int b = 3;

System.out.println(a & b);
System.out.println(a | b);
System.out.println(a ^ b);
System.out.println(~a);

Output:

1
7
6
-6

9. Shift Operators

मराठी: Shift Operators Binary Bits ला Left किंवा Right बाजूला Shift करण्यासाठी वापरले जातात.

English: Shift Operators are used to move binary bits to the left or right.

Operator| Name
<<| Left Shift
>>| Signed Right Shift
>>>| Unsigned Right Shift

Example:

int number = 8;

System.out.println(number << 1);
System.out.println(number >> 1);
System.out.println(number >>> 1);

Output:

16
4
4

10. Ternary Operator

मराठी: Ternary Operator हा तीन Operands वापरून Condition नुसार दोन Values पैकी एक निवडतो.

English: The Ternary Operator uses three operands to select one of two values based on a condition.

Syntax:

condition ? value1 : value2;

Example:

int age = 20;

String result = (age >= 18) ? "Eligible" : "Not Eligible";

System.out.println(result);

Output:

Eligible

11. Operator Precedence and Associativity

मराठी: Operator Precedence म्हणजे Expression मध्ये कोणत्या Operator ला आधी Priority मिळते. Associativity म्हणजे समान Priority असलेल्या Operators चे Evaluation कोणत्या दिशेने होते.

English: Operator Precedence determines which operator is evaluated first. Associativity determines the evaluation direction when operators have the same precedence.

Example:

int result = 10 + 5 * 2;

System.out.println(result);

Output:

20

Multiplication ला Addition पेक्षा जास्त Precedence आहे.

Associativity Example:

int result = 20 - 5 - 3;

System.out.println(result);

Output:

12

Subtraction uses Left-to-Right Associativity.

12. Operators with Expressions and Practical Examples

मराठी: Expressions मध्ये एकापेक्षा जास्त Operators वापरून वेगवेगळ्या Operations करता येतात.

English: Expressions can contain multiple operators to perform different operations together.

Example:

int marks = 75;
int attendance = 85;

boolean isEligible = marks >= 40 && attendance >= 75;

System.out.println(isEligible);

Output:

true

13. Practical Implementation

13.1 Create a Java Class

File Name: "OperatorsPractice.java"

Location: "src/fundamentals/OperatorsPractice.java"

13.2 Java Program

package fundamentals;

public class OperatorsPractice {

    public static void main(String[] args) {

        // 1. Arithmetic Operators

        int a = 20;
        int b = 10;

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % 3));


        // 2. Unary Operators

        int number = 10;

        System.out.println("Unary Plus: " + (+number));
        System.out.println("Unary Minus: " + (-number));

        int preIncrement = 10;
        System.out.println("Pre Increment: " + (++preIncrement));

        int postIncrement = 10;
        System.out.println("Post Increment: " + (postIncrement++));
        System.out.println("After Post Increment: " + postIncrement);

        int preDecrement = 10;
        System.out.println("Pre Decrement: " + (--preDecrement));

        int postDecrement = 10;
        System.out.println("Post Decrement: " + (postDecrement--));
        System.out.println("After Post Decrement: " + postDecrement);

        boolean isJavaEasy = true;
        System.out.println("Logical Complement: " + (!isJavaEasy));


        // 3. Assignment Operators

        int value = 20;

        value += 5;
        System.out.println("Add Assignment: " + value);

        value -= 5;
        System.out.println("Subtract Assignment: " + value);

        value *= 2;
        System.out.println("Multiply Assignment: " + value);

        value /= 2;
        System.out.println("Divide Assignment: " + value);

        value %= 6;
        System.out.println("Modulus Assignment: " + value);


        // 4. Relational Operators

        int first = 20;
        int second = 10;

        System.out.println("Equal: " + (first == second));
        System.out.println("Not Equal: " + (first != second));
        System.out.println("Greater Than: " + (first > second));
        System.out.println("Less Than: " + (first < second));
        System.out.println("Greater or Equal: " + (first >= second));
        System.out.println("Less or Equal: " + (first <= second));


        // 5. Logical Operators

        boolean condition1 = true;
        boolean condition2 = false;

        System.out.println("Logical AND: " + (condition1 && condition2));
        System.out.println("Logical OR: " + (condition1 || condition2));
        System.out.println("Logical NOT: " + (!condition1));


        // 6. Bitwise Operators

        int x = 5;
        int y = 3;

        System.out.println("Bitwise AND: " + (x & y));
        System.out.println("Bitwise OR: " + (x | y));
        System.out.println("Bitwise XOR: " + (x ^ y));
        System.out.println("Bitwise Complement: " + (~x));


        // 7. Shift Operators

        int shiftNumber = 8;

        System.out.println("Left Shift: " + (shiftNumber << 1));
        System.out.println("Right Shift: " + (shiftNumber >> 1));
        System.out.println("Unsigned Right Shift: " + (shiftNumber >>> 1));


        // 8. Ternary Operator

        int age = 20;

        String result = (age >= 18) ? "Eligible" : "Not Eligible";

        System.out.println("Ternary Result: " + result);


        // 9. Operator Precedence and Associativity

        int precedenceResult = 10 + 5 * 2;

        System.out.println("Precedence Result: " + precedenceResult);

        int associativityResult = 20 - 5 - 3;

        System.out.println("Associativity Result: " + associativityResult);


        // 10. Operators with Expressions

        int marks = 75;
        int attendance = 85;

        boolean isEligible = marks >= 40 && attendance >= 75;

        System.out.println("Student Eligible: " + isEligible);

    }
}

13.3 Program Output

Addition: 30
Subtraction: 10
Multiplication: 200
Division: 2
Modulus: 2
Unary Plus: 10
Unary Minus: -10
Pre Increment: 11
Post Increment: 10
After Post Increment: 11
Pre Decrement: 9
Post Decrement: 10
After Post Decrement: 9
Logical Complement: false
Add Assignment: 25
Subtract Assignment: 20
Multiply Assignment: 40
Divide Assignment: 20
Modulus Assignment: 2
Equal: false
Not Equal: true
Greater Than: true
Less Than: false
Greater or Equal: true
Less or Equal: false
Logical AND: false
Logical OR: true
Logical NOT: false
Bitwise AND: 1
Bitwise OR: 7
Bitwise XOR: 6
Bitwise Complement: -6
Left Shift: 16
Right Shift: 4
Unsigned Right Shift: 4
Ternary Result: Eligible
Precedence Result: 20
Associativity Result: 12
Student Eligible: true