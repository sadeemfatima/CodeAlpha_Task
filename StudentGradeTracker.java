import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> studentNames = new ArrayList<>();
        ArrayList<Integer> studentGrades = new ArrayList<>();

        System.out.println("=== Welcome to Student Grade Tracker ===");

        while (true) {
            System.out.println("\nOptions:");
            System.out.println("1. Add Student and Grade");
            System.out.println("2. Display All Students");
            System.out.println("3. Show Average Grade");
            System.out.println("4. Show Highest and Lowest Grade");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter student grade: ");
                    int grade = sc.nextInt();
                    sc.nextLine(); // consume newline
                    studentNames.add(name);
                    studentGrades.add(grade);
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    System.out.println("\n--- Student List ---");
                    for (int i = 0; i < studentNames.size(); i++) {
                        System.out.println((i + 1) + ". " + studentNames.get(i) + " - " + studentGrades.get(i));
                    }
                    break;

                case 3:
                    if (studentGrades.isEmpty()) {
                        System.out.println("No grades available.");
                    } else {
                        double sum = 0;
                        for (int g : studentGrades) {
                            sum += g;
                        }
                        double average = sum / studentGrades.size();
                        System.out.println("Average Grade of the Class: " + average);
                    }
                    break;

                case 4:
                    if (studentGrades.isEmpty()) {
                        System.out.println("No grades available.");
                    } else {
                        int highest = studentGrades.get(0);
                        int lowest = studentGrades.get(0);
                        String highStudent = studentNames.get(0);
                        String lowStudent = studentNames.get(0);

                        for (int i = 1; i < studentGrades.size(); i++) {
                            if (studentGrades.get(i) > highest) {
                                highest = studentGrades.get(i);
                                highStudent = studentNames.get(i);
                            }
                            if (studentGrades.get(i) < lowest) {
                                lowest = studentGrades.get(i);
                                lowStudent = studentNames.get(i);
                            }
                        }

                        System.out.println("Highest Grade: " + highest + " (" + highStudent + ")");
                        System.out.println("Lowest Grade: " + lowest + " (" + lowStudent + ")");
                    }
                    break;

                case 5:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
