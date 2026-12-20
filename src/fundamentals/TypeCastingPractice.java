package fundamentals;

public class TypeCastingPractice {
    public static void main(String[]args){

        // 1. Implicit Type Casting (Widening)
        int number=100;
        double convertedNumber=number;

        System.out.println("Integer value:" + number);
        System.out.println("Double Value:"+convertedNumber);

        // 2.Explicit Type Casting (Narrowing)
        double price=99.99;
        int convertedPrice=(int) price;

        System.out.println("Original Double Value:"+price);
        System.out.println("Converted Integer Value:"+convertedPrice);

        // 3. Type Promotion
        Byte firstNumber=10;
        byte secondNumber=20;
        int result=firstNumber+secondNumber;
        System.out.println("First Number:"+firstNumber);
        System.out.println("Second Number:"+secondNumber);
        System.out.println("Addition Result:"+result);

        // 4.Character to Integer Conversion
        char  letter ='A';
        int asciiValue=letter;

        System.out.println("Character:"+ letter);
        System.out.println("Integer Value:"+asciiValue);

        // 5.Integer to Character Conversion
        int characterNumber=65;
        char convertedCharacter=(char) characterNumber;

        System.out.println("Ineger Number:"+characterNumber);
        System.out.println("Converted Character:"+convertedCharacter);

        // 6. type Conversion with Expressions
        int firstValue=10;
        int secondValue=20;
        double expressionResult=firstValue+secondValue;

        System.out.println("First Value:"+firstValue);
        System.out.println("Second value:"+ secondValue);
        System.out.println("Expression Result:"+expressionResult);


    }
}
