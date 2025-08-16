public class Student {
    private String id;
    private String name;
    private String email;
    private String course;
    private int age;

    public Student(String id, String name, String email, String course, int age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.age = age;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }
    public int getAge() { return age; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setCourse(String course) { this.course = course; }
    public void setAge(int age) { this.age = age; }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %-20s | Email: %-25s | Course: %-15s | Age: %d",
                id, name, email, course, age);
    }

    // Convert student to CSV format
    public String toCSV() {
        return String.format("%s,%s,%s,%s,%d", id, name, email, course, age);
    }

    // Create student from CSV line
    public static Student fromCSV(String csvLine) {
        String[] data = csvLine.split(",");
        return new Student(
            data[0],
            data[1],
            data[2],
            data[3],
            Integer.parseInt(data[4])
        );
    }
}
