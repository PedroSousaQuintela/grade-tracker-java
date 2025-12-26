import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Gradebook gradebook = new Gradebook();
        boolean running = true;

        System.out.println("=== Academic Grade Tracker ===");

        while (running) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Enter Grades");
            System.out.println("3. View All Students");
            System.out.println("4. Save & Exit");
            System.out.print("Select an option: ");

            int choice = scanner.nextInt();
            // Consume the newline character left over
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Student ID: ");
                    String id = scanner.nextLine();
                    gradebook.addStudent(new Student(name, id));
                    System.out.println("Student added.");
                    break;
                case 2:
                    System.out.print("Enter Student ID to add grades: ");
                    String searchId = scanner.nextLine();
                    Student s = gradebook.findStudent(searchId);
                    if (s != null) {
                        System.out.print("Enter Grade (0-100): ");
                        double g = scanner.nextDouble();
                        s.addGrade(g);
                        System.out.println("Grade added.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;
                case 3:
                    gradebook.displayAll();
                    break;
                case 4:
                    gradebook.saveData();
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
}