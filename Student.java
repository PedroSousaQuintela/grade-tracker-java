import java.util.ArrayList;

public class Student {
    private String name;
    private String id;
    private ArrayList<Double> grades;

    // Constructor
    public Student(String name, String id) {
        this.name = name;
        this.id = id;
        this.grades = new ArrayList<>();
    }

    // Add a numerical grade (0-100)
    public void addGrade(double grade) {
        grades.add(grade);
    }

    /**
     * Helper method to convert a 0-100 score to the 4.0 scale.
     * Logic: 90+ = 4.0, 80+ = 3.0, 70+ = 2.0, 60+ = 1.0, <60 = 0.0
     */
    private double convertTo4Point(double score) {
        if (score >= 90) return 4.0;
        if (score >= 80) return 3.0;
        if (score >= 70) return 2.0;
        if (score >= 60) return 1.0;
        return 0.0;
    }

    // Calculates the average and then converts it to the 4.0 scale
    public double getGPA() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        
        double sum = 0;
        for (double g : grades) {
            sum += g;
        }
        double averageScore = sum / grades.size();
        
        return convertTo4Point(averageScore);
    }

    // Getters needed for saving data
    public String getName() { return name; }
    public String getId() { return id; }
    public ArrayList<Double> getGrades() { return grades; }
    
    @Override
    public String toString() {
        // Formats the GPA to 2 decimal places (e.g., 4.00)
        return id + ": " + name + " (GPA: " + String.format("%.2f", getGPA()) + ")";
    }
}