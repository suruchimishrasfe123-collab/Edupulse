import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

public class Main {

    public static void main(String[] args) {
        String filePath = "students.csv";

        // Step 1: Load students from CSV
        ArrayList<Student> students = DataLoader.loadStudents(filePath);
        if (students == null || students.isEmpty()) {
            System.out.println("No students loaded from file: " + filePath);
            return;
        }

        // Step 2: Define weights for performance score
        HashMap<String, Double> weights = new HashMap<>();
        weights.put("attendance", 0.3);
        weights.put("marks", 0.5);
        weights.put("assignment", 0.2);

        // Step 3: Calculate performance score for each student
        for (Student student : students) {
            PerformanceCalculator.assignPerformanceScore(student, weights);
        }

        // Step 4: Sort students by score (highest first)
        Collections.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return Double.compare(s2.getPerformanceScore(), s1.getPerformanceScore());
            }
        });

        // Step 5: Print leaderboard
        System.out.println("=== Student Performance Leaderboard ===");
        System.out.printf("%-5s %-20s %-10s %-10s %-10s%n",
                "Rank", "Name", "Roll No", "Score", "Status");
        System.out.println("-----------------------------------------------------------");

        int rank = 1;
        for (Student s : students) {
            String status = s.getPerformanceScore() < 50.0 ? "AT RISK" : "Good";
            System.out.printf("%-5d %-20s %-10s %-10.2f %-10s%n",
                    rank++,
                    s.getName(),
                    s.getRollNumber(),
                    s.getPerformanceScore(),
                    status);
        }

        System.out.println();

        // Step 6: Flag and print at-risk students
        ArrayList<Student> atRiskStudents = AlertEngine.flagAtRiskStudents(students);
        AlertEngine.printAlerts(atRiskStudents);
    }
}
