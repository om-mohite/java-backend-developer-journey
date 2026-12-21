package fundamentals;

public class OperatorsPractice {
    public static void main(String[]args){
        // 1.Arthmetic Operators

        int a=20;
        int b=10;

        System.out.println("Addition:"+(a+b));
        System.out.println("Subtraction:"+(a-b));
        System.out.println("Multiplication:"+(a*b));
        System.out.println("Division:"+(a/b));
        System.out.println("Modulus:"+(a%3));

        // 2.Unary Operators
        int number=10;

        System.out.println("Unary Plus:"+(+number));
        System.out.println("unary Minus:"+(-number));

        int preIncrement=10;
        System.out.println("Pre Increment:"+(++preIncrement));

        int postIncrement=10;
        System.out.println("Post Increment:"+(postIncrement++));
        System.out.println("After Post Increment:"+postIncrement);

        int preDecrement=10;
        System.out.println("Pre Decrement:"+(--preDecrement));

        int postDecrement=10;
        System.out.println("Post Decrement"+(postDecrement--));
        System.out.println("After Post Decrement:"+postDecrement);

        boolean isJavaEasy=true;
        System.out.println("Logical Complement:"+(!isJavaEasy));

        // 3.Assignment Operators

        int value=20;
        value += 5;
        System.out.println("Add Assignment:"+value);

        value -= 5;
        System.out.println("Subtract Assignment:"+value);

        value *= 2;
        System.out.println("Multiply Assignment: "+value);

        value /=2;
        System.out.println("Divide Assignment:"+value);

        value %=6;
        System.out.println("Modulus Assignment"+value);

        // 4.Relational  Operators

        int first=20;
        int second=10;

        System.out.println("Equal:"+(first==second));
        System.out.println("Not Equal:"+(first!=second));
        System.out.println("Greater Than:"+(first>second));
        System.out.println("Less Than:"+(first<second));
        System.out.println("Greater or Equal:"+(first>=second));
        System.out.println("Less or Equal:"+(first<=second));

        // 5.logical Operators

        boolean condition1=true;
        boolean condition2=false;

        System.out.println("logical AND:"+(condition1 && condition2));
        System.out.println("Logical OR:"+(condition1 || condition2));
        System.out.println("Logical NOT:"+(!condition1));

        // 6.Bitwise Operators

        int x=5;
        int y=3;

        System.out.println("Bitwise AND:"+(x & y));
        System.out.println("Bitwise OR:"+(x | y));
        System.out.println("Bitwise XOR:"+(x^y));
        System.out.println("Bitwise Complement:"+(-x));

        // 7. Shift Operators

        int shiftNumber =8;
        System.out.println("Left Shift:"+(shiftNumber<<1));
        System.out.println("Right Shift:"+(shiftNumber>>1));
        System.out.println("Unsigned Right Shift:"+(shiftNumber>>>1));

        // 8. Ternary Operator

        int age=20;
        String result=(age>=18) ? "Eligible" : "Not Eligible";

        System.out.println("Ternary Result:"+result);

        // 9.Operator Precedence and Associativity

        int precedenceResult =10+5*2;

        System.out.println("Precedence Result:"+precedenceResult);

        int associativityResult=20-5-3;

        System.out.println("Associativity Result:"+associativityResult);

        // 10. Operators with Expressions

        int marks =75;
        int attendance=85;

        boolean isEligible=marks>=40 && attendance>=75;
        System.out.println("Studnet Eligible:"+isEligible);

    }
}
