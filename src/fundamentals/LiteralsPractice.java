package fundamentals;

public class LiteralsPractice {
    public static void main (String[]args){
        // Integer literals
        int age=23;
        int marks=85;

        //Flaoting-Point Literals
        float percentage=85.5f;
        double price=999.9;

        // Character Literal
        char grade ='A';

        // String Literal
        String name="om";

        // Boolean Literal
        boolean isPassed=true;

        // Decimal Literal
        int decimalNumber=100;

        // Binary literal
        int binaryNumber=0b1010;

        // Octal Literal
        int octalNumber=012;

        // Hexadecimal Literal
        int hexadecimalNumber=0x1A;

        // Underscore in Numeric Literals
        int salary=1_00_000;
        int population=10_00_000;

        //Escape Sequences
        System.out.println("Hello\njava");
        System.out.println("Hello\tWorld");
        System.out.println("My name is\"om\"");
        System.out.println("Java\\Programming");

        //Type Suffixes
        long totalPopulation=100000l;
        float itemPrice=99.99f;
        double productPrice=999.99d;

        //Unicode Literals
        char unicodeLetter='\u0041';
        char unicodeNumber='\u0035';
        char unicodeRupee='\u20B9';



        //Printing values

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
