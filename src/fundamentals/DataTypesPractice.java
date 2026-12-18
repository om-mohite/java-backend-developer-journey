package fundamentals;

public class DataTypesPractice {
    public static void main(String[] args) {
        //Primitive Data types

        byte age = 22;
        short year = 2026;
        int salary = 50000;
        long population = 10000010l;
        float percentage = 100.0f;
        double price = 999.99;
        char grade = 'A';
        boolean ispassed = true;
        System.out.println(age);
        System.out.println(year);
        System.out.println(salary);
        System.out.println(population);
        System.out.println(percentage);
        System.out.println(price);
        System.out.println(grade);
        System.out.println(ispassed);

        //Non-Primitive Data types
        String name = "om";
        String city = "mumbai";
        System.out.println(name);
        System.out.println(city);

        // Array Practical

        int[] marks = {80, 85, 90, 95, 100};
        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println(marks[3]);
        System.out.println(marks[4]);

        // Array Default Values

        int []numbers=new int[3];
        System.out.println(numbers[0]);
        System.out.println(numbers[1]);
        System.out.println(numbers[2]);

    }
}