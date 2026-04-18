// Jonathan Sonnek
// April 17 2026
// GPA Function

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    static Scanner userInput = new Scanner(System.in);

    static int intTry(String message) {
        int response;
        String dummy;
        while (true) {
            try {
                System.out.println(message);
                response = userInput.nextInt();
                userInput.nextLine();
                return response;
            }
            catch (InputMismatchException e) {
                dummy = userInput.next();
                continue;
            }
        }
    }

    static String stringTry (String input) {
        String response, dummy;
        while (true) {
            try {
                System.out.println(input);
                response = userInput.nextLine();
                return  response;
            }
            catch (InputMismatchException e) {
                dummy = userInput.nextLine();
                continue;
            }
        }
    }

    static double letterToGPA(String letter) {
        String g = letter.trim().toUpperCase();
        if (g.equals("A"))  return 4.00;
        else if (g.equals("A-")) return 3.67;
        else if (g.equals("B+")) return 3.33;
        else if (g.equals("B"))  return 3.00;
        else if (g.equals("B-")) return 2.67;
        else if (g.equals("C+")) return 2.33;
        else if (g.equals("C"))  return 2.00;
        else if (g.equals("C-")) return 1.67;
        else if (g.equals("D+")) return 1.33;
        else if (g.equals("D"))  return 1.00;
        else if (g.equals("D-")) return 0.67;
        else if (g.equals("F"))  return 0.00;
        else throw new IllegalArgumentException("Invalid grade: " + letter);
    }

    static double computeGPA(double[] grades, double[] credits) {
        double totalWeighted = 0;
        double totalCredits = 0;
        for (int i = 0; i < grades.length; i++) {
            totalWeighted += grades[i] * credits[i];
            totalCredits += credits[i];
        }
        return totalWeighted / totalCredits;
    }

    public static void main(String[] args) {
        int numCourses = intTry("How many courses?");

        double[] grades = new double[numCourses];
        double[] credits = new double[numCourses];

        for (int i = 0; i < numCourses; i++) {
            grades[i] = letterToGPA(stringTry("Course " + (i + 1) + " letter grade (e.g. A, B+, C-):" ));
            credits[i] = intTry("Course " + (i + 1) + " credits:");
        }

        double gpa = computeGPA(grades, credits);
        System.out.printf("GPA: %.2f%n", gpa);
        
    }
}
