package fundamentals;

public class VariablesPractice {
    int studentAge=21;
    static int collegecode=101;

    int defaultAge;
    static int defaultMarks;

    double defaultPrice;
    float defaultPercentage;
    char defaultGrade;
    boolean isPassed;
    String studnetName;
    final int MAX_MARKS=100;
    public static void main(String[]args){
        int age=23;
        String name="om";
        int marks=100;
        VariablesPractice obj=new VariablesPractice();
        {
        int number=50;
            System.out.println(number);}

        System.out.println(age);
        System.out.println(name);
        System.out.println(marks);
        System.out.println(obj.studentAge);
        System.out.println(VariablesPractice.collegecode);
        System.out.println(obj.defaultAge);
        System.out.println(VariablesPractice.defaultMarks);
        System.out.println(obj.defaultPrice);
        System.out.println(obj.defaultPercentage);
        System.out.println(obj.defaultGrade);
        System.out.println(obj.isPassed);
        System.out.println(obj.studnetName);
        System.out.println(obj.MAX_MARKS);
        System.out.println("Main method completed");



    }
}
