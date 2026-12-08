import java.io.IOException;
import java.util.Scanner;

public class StudentManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    runProgram("AddStudent");
                    break;

                case "2":
                    runProgram("ViewStudents");
                    break;

                case "3":
                    runProgram("UpdateStudent");
                    break;

                case "4":
                    runProgram("DeleteStudent");
                    break;

                case "5":
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void runProgram(String className) {

        try {
            ProcessBuilder pb = new ProcessBuilder(
                "java", "-cp", ".;lib/*", className
            );

            pb.inheritIO();
            pb.start().waitFor();

        } catch (IOException e) {
            System.out.println(e.getMessage());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}