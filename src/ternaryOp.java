import java.util.Scanner;

public class ternaryOp {
    // The ternary operator allows to take simple decisions
    // in a single line of code
    // Syntax --> variable = (condition) ? value_if_true : value_if_false;
    public static void main(String[] args) {
        /* Write a program that tells us  whether a student
        approved or not based on the average
         */
        double avg;
        String finalCondition;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter in the average grade of the student: ");
        avg = input.nextDouble();

        finalCondition = (avg >= 6) ? "Approved" : "Disapproved";

        System.out.println("The student is " + finalCondition + ", The average grade was " + avg);

    }
}
