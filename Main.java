import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Repository repo = new Repository();
        Scanner scanner = new Scanner(System.in);

        try {
            // Ensure the table exists (won't overwrite existing data)
            repo.createTable();

            int choice;
            do {
                printMenu();
                System.out.print("Enter your choice: ");
                while (!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.next();
                    System.out.print("Enter your choice: ");
                }
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        viewStudents(repo);
                        break;
                    case 2:
                        addStudent(repo, scanner);
                        break;
                    case 3:
                        System.out.println("Exiting program. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please select 1, 2, or 3.");
                }
            } while (choice != 3);

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Student Database Menu ---");
        System.out.println("1. View all students");
        System.out.println("2. Add a new student");
        System.out.println("3. Exit");
    }

    private static void viewStudents(Repository repo) throws SQLException {
        List<Student> students = repo.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found in the database.");
        } else {
            System.out.println("\n=== Master List of Students ===");
            for (Student s : students) {
                System.out.printf("ID: %s | %s %s %s | Age: %d | H: %.1f | W: %.1f | Course: %s | Section: %s | Email: %s%n",
                        s.getStudentID(),
                        s.getFirstName(), s.getMiddleName(), s.getLastName(),
                        s.getAge(),
                        s.getHeight(), s.getWeight(),
                        s.getCourse(), s.getSection(),
                        s.getEmailAdd());
            }
        }
    }

    private static void addStudent(Repository repo, Scanner scanner) throws SQLException {
        System.out.println("\n--- Add New Student ---");
        
        System.out.print("Student ID: ");
        String id = scanner.nextLine().trim();

        // Check if ID already exists (optional, but good practice)
        List<Student> existing = repo.getAllStudents();
        for (Student s : existing) {
            if (s.getStudentID().equalsIgnoreCase(id)) {
                System.out.println("Error: A student with ID " + id + " already exists.");
                return;
            }
        }

        System.out.print("First Name: ");
        String firstName = scanner.nextLine().trim();

        System.out.print("Middle Name: ");
        String middleName = scanner.nextLine().trim();

        System.out.print("Last Name: ");
        String lastName = scanner.nextLine().trim();

        System.out.print("Age: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next();
            System.out.print("Age: ");
        }
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Height (in cm): ");
        while (!scanner.hasNextDouble()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next();
            System.out.print("Height (in cm): ");
        }
        double height = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Weight (in kg): ");
        while (!scanner.hasNextDouble()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next();
            System.out.print("Weight (in kg): ");
        }
        double weight = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Course: ");
        String course = scanner.nextLine().trim();

        System.out.print("Section: ");
        String section = scanner.nextLine().trim();

        System.out.print("Email Address: ");
        String email = scanner.nextLine().trim();

        Student newStudent = new Student(id, firstName, middleName, lastName,
                                         age, height, weight, course, section, email);
        repo.insertStudent(newStudent);
        System.out.println("Student added successfully!");
    }
}