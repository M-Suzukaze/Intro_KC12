import java.util.Scanner;

public class StudentInformation {
    public static void main(String[] args){ //Syntax Correction: Brackets

        Scanner input = new Scanner(System.in); //Syntax Correction: Semi-colon

        System.out.println("Enter your full name: "); //Syntax Correction: Semi-colon
        String fullname = input.nextLine(); //Syntax Correction: Capitalization

        System.out.println("Enter your age: ");
        int age = input.nextInt();//Syntax Correction: Parenthesis and Capitalization
        input.nextLine(); //This puts another line for the int, so the program accepts course

        System.out.println("Enter your course of study: "); //Syntax Correction: Semi-colon
        String course = input.nextLine(); //Syntax Correction: Capitalization

        System.out.println("Hello " + fullname + "!"); //Syntax Correction: Capitalization
        System.out.println("You are " + age + " years old and studying " + course + ".");//Syntax Correction: Capitalization

        input.close(); //Syntax Correction: Parenthesis
    }
}
