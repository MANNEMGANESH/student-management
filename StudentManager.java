import java.io.*;
import java.util.*;

public class StudentManager {
    private List<Student> students;
    private final String CSV_FILE = "students.csv";

    public StudentManager() {
        students = new ArrayList<>();
        loadStudentsFromCSV();
    }

    private void loadStudentsFromCSV() {
        File file = new File(CSV_FILE);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    students.add(Student.fromCSV(line));
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading students: " + e.getMessage());
        }
    }

    private void saveStudentsToCSV() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CSV_FILE))) {
            for (Student student : students) {
                writer.write(student.toCSV() + "\n");
            }
        } catch (IOException e) {
            System.err.println("Error saving students: " + e.getMessage());
        }
    }

    public void addStudent(Student student) {
        students.add(student);
        saveStudentsToCSV();
    }

    public boolean deleteStudent(String id) {
        boolean removed = students.removeIf(student -> student.getId().equals(id));
        if (removed) {
            saveStudentsToCSV();
        }
        return removed;
    }

    public Student getStudent(String id) {
        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public boolean updateStudent(String id, Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                students.set(i, updatedStudent);
                saveStudentsToCSV();
                return true;
            }
        }
        return false;
    }
}
