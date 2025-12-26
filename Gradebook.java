import java.io.*;
import java.util.ArrayList;

public class Gradebook {
    private ArrayList<Student> students;
    private final String FILE_NAME = "students.txt";

    public Gradebook() {
        students = new ArrayList<>();
        loadData(); // Load data automatically when program starts
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public Student findStudent(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    // SAVE DATA: Writes data to students.txt
    public void saveData() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                // Format: Name,ID,Grade1,Grade2,Grade3...
                writer.write(s.getName() + "," + s.getId());
                for (Double g : s.getGrades()) {
                    writer.write("," + g);
                }
                writer.newLine();
            }
            System.out.println("Data saved to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // LOAD DATA: Reads from students.txt
    public void loadData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return; // Nothing to load yet

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    Student s = new Student(parts[0], parts[1]);
                    // Loop through remaining parts to add grades
                    for (int i = 2; i < parts.length; i++) {
                        s.addGrade(Double.parseDouble(parts[i]));
                    }
                    students.add(s);
                }
            }
            System.out.println("Data loaded successfully.");
        } catch (IOException e) {
            System.out.println("Error loading data.");
        }
    }
}