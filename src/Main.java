import java.util.*;

/*
    IMPORTANT TO READ!
    this file contains data types, the hello world of the java,
    arithmetic operators, the if statement, switch and a little
    example of a function, and data input and output

 */

public class Main {
    public static void main(String[] args) {
        // hello world in java
        System.out.println("Hello World!");

        // here we are gonna to show examples of data types in JAVA
        int number = 0;
        char letter = 'a';
        boolean isTrue = true;
        boolean isFalse = false;
        float decimal = 3.14f;
        double bigDecimal = 3.16123413;
        String text = "How are u?";
        System.out.println(
                text + " These are examples of data types:\n" +
                number + "," + letter + "," + isFalse + "," + isTrue + "," + decimal + "," +
                bigDecimal
        );
        
        /*
        arithmetic operators:
        Arithmetics: +, -, *, /, %
        Relational: ==, !=, >, <, >=, <=
        logical: &&, ||, !
         */

        // >> DATA INPUT AND OUTPUT
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number");
        int numberExample = input.nextInt();
        
        if ( numberExample < 0 )
        {
            System.out.println("The number is negative");
        }
        else if (numberExample == 0) {
            System.out.println("The number is zero");
        }
        else {
            System.out.println("The number is positive");
        }

        // Calling de function
        String day = weekDay(numberExample);
        System.out.println("The day of the week is: " + day);
    }
    public static String weekDay(int day){
        switch (day){
            case 1:
                return "Monday";
            case 2:
                return "Tuesday";
            case 3:
                return "Wednesday";
            case 4:
                return "Thursday";
            case 5:
                return "Friday";
            case 6:
                return "Saturday";
            case 7:
                return "Sunday";
            default:
                return "That is not a day of the week";
        }
    }
}
