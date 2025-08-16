import java.util.Scanner;
import java.util.List;

public class Main {
    // ANSI color codes
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String BOLD = "\u001B[1m";
    public static final String UNDERLINE = "\u001B[4m";

    private static StudentManager manager = new StudentManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        showWelcomeMessage();
        boolean running = true;

        while (running) {
            showMenu();
            System.out.print("\n" + YELLOW + "Enter your choice (1-6): " + RESET);
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addStudent();
                    break;
                case "2":
                    viewAllStudents();
                    break;
                case "3":
                    updateStudent();
                    break;
                case "4":
                    deleteStudent();
                    break;
                case "5":
                    searchStudent();
                    break;
                case "6":
                    System.out.println("\n" + GREEN + "Thank you for using Student Management System!" + RESET);
                    running = false;
                    break;
                default:
                    System.out.println(RED + "\nInvalid choice! Please try again." + RESET);
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void showWelcomeMessage() {
        System.out.println("\n" + BOLD + PURPLE + "*" + "*".repeat(60));
        System.out.println("*" + " ".repeat(22) + "STUDENT MANAGEMENT SYSTEM" + " ".repeat(21) + "*");
        System.out.println("*" + "*".repeat(60) + RESET + "\n");
    }

    private static void showMenu() {
        System.out.println(BLUE + BOLD + "\nMAIN MENU" + RESET);
        System.out.println(CYAN + "1. " + RESET + "Add New Student");
        System.out.println(CYAN + "2. " + RESET + "View All Students");
        System.out.println(CYAN + "3. " + RESET + "Update Student Details");
        System.out.println(CYAN + "4. " + RESET + "Delete Student");
        System.out.println(CYAN + "5. " + RESET + "Search Student");
        System.out.println(CYAN + "6. " + RESET + "Exit");
    }

    private static void addStudent() {
        System.out.println("\n" + GREEN + BOLD + "=== ADD NEW STUDENT ===" + RESET);
        
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();
        
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter Course: ");
        String course = scanner.nextLine();
        
        int age = 0;
        boolean validAge = false;
        while (!validAge) {
            try {
                System.out.print("Enter Age: ");
                age = Integer.parseInt(scanner.nextLine());
                if (age > 0) {
                    validAge = true;
                } else {
                    System.out.println(RED + "Age must be a positive number!" + RESET);
                }
            } catch (NumberFormatException e) {
                System.out.println(RED + "Please enter a valid number for age!" + RESET);
            }
        }

        Student student = new Student(id, name, email, course, age);
        manager.addStudent(student);
        System.out.println(GREEN + "\nStudent added successfully!" + RESET);
    }

    private static void viewAllStudents() {
        System.out.println("\n" + BLUE + BOLD + "=== ALL STUDENTS ===" + RESET);
        List<Student> students = manager.getAllStudents();
        
        if (students.isEmpty()) {
            System.out.println(YELLOW + "No students found in the system!" + RESET);
            return;
        }

        System.out.println(PURPLE + String.format("%-10s %-20s %-25s %-15s %s", 
            "ID", "NAME", "EMAIL", "COURSE", "AGE") + RESET);
        System.out.println("-".repeat(90));
        
        for (Student student : students) {
            System.out.println(String.format("%-10s %-20s %-25s %-15s %d",
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getCourse(),
                student.getAge()));
        }
    }

    private static void updateStudent() {
        System.out.print("\nEnter Student ID to update: ");
        String id = scanner.nextLine();
        
        Student student = manager.getStudent(id);
        if (student == null) {
            System.out.println(RED + "Student not found with ID: " + id + RESET);
            return;
        }

        System.out.println("\nCurrent Student Details:");
        System.out.println(student);
        
        System.out.println("\nEnter new details (press Enter to keep current value):");
        
        System.out.print("Name (" + student.getName() + "): ");
        String name = scanner.nextLine();
        if (!name.isEmpty()) student.setName(name);
        
        System.out.print("Email (" + student.getEmail() + "): ");
        String email = scanner.nextLine();
        if (!email.isEmpty()) student.setEmail(email);
        
        System.out.print("Course (" + student.getCourse() + "): ");
        String course = scanner.nextLine();
        if (!course.isEmpty()) student.setCourse(course);
        
        System.out.print("Age (" + student.getAge() + "): ");
        String ageInput = scanner.nextLine();
        if (!ageInput.isEmpty()) {
            try {
                int age = Integer.parseInt(ageInput);
                if (age > 0) {
                    student.setAge(age);
                } else {
                    System.out.println(RED + "Age must be a positive number! Keeping current age." + RESET);
                }
            } catch (NumberFormatException e) {
                System.out.println(RED + "Invalid age format! Keeping current age." + RESET);
            }
        }

        if (manager.updateStudent(id, student)) {
            System.out.println(GREEN + "\nStudent details updated successfully!" + RESET);
        } else {
            System.out.println(RED + "\nFailed to update student!" + RESET);
        }
    }

    private static void deleteStudent() {
        System.out.print("\nEnter Student ID to delete: ");
        String id = scanner.nextLine();
        
        System.out.print(RED + "Are you sure you want to delete this student? (y/n): " + RESET);
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("y")) {
            if (manager.deleteStudent(id)) {
                System.out.println(GREEN + "Student deleted successfully!" + RESET);
            } else {
                System.out.println(RED + "Student not found with ID: " + id + RESET);
            }
        } else {
            System.out.println(YELLOW + "Deletion cancelled." + RESET);
        }
    }

    private static void searchStudent() {
        System.out.print("\nEnter Student ID to search: ");
        String id = scanner.nextLine();
        
        Student student = manager.getStudent(id);
        if (student != null) {
            System.out.println("\n" + GREEN + BOLD + "=== STUDENT FOUND ===" + RESET);
            System.out.println(student);
        } else {
            System.out.println(RED + "\nNo student found with ID: " + id + RESET);
        }
    }
}
