
import java.util.Scanner;

public class Marks {

    // Method to calculate grade
    public static String getGrade(double percentage) {

        if (percentage >= 90) {
            return "A+";
        } else if (percentage >= 80) {
            return "A";
        } else if (percentage >= 70) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 50) {
            return "D";
        } else {
            return "F";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] subjects = {
            "Maths", "Science", "English",
            "Computer Science", "Social Science"
        };

        int[] marks = new int[5];
        int total = 0;

        // Get marks from the user
        for (int i = 0; i < 5; i++) {

            while (true) {

                System.out.print("Enter marks for "
                        + subjects[i] + ": ");

                if (sc.hasNextInt()) {

                    int mark = sc.nextInt();

                    if (mark >= 0 && mark <= 100) {
                        marks[i] = mark;
                        total += mark;
                        break;
                    } else {
                        System.out.println(
                            "Marks must be between 0 and 100. Try again."
                        );
                    }

                } else {
                    System.out.println(
                        "Invalid input! Enter a number."
                    );
                    sc.next();
                }
            }
        }

        // Calculate percentage
        double percentage = total / 5.0;

        // Calculate grade
        String grade = getGrade(percentage);

        // Display report card
        System.out.println("\n===== STUDENT REPORT CARD =====");

        for (int i = 0; i < 5; i++) {
            System.out.println(subjects[i] + ": " + marks[i]);
        }

        System.out.println("-------------------------------");
        System.out.println("Total       : " + total + " / 500");
        System.out.printf("Percentage  : %.2f%%%n", percentage);
        System.out.println("Grade       : " + grade);

        System.out.println("===============================");

        sc.close();
    }
}
