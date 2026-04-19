import java.util.*;

public class Dashboard {

    public static void main(String[] args) {
        String filePath = "students.csv";

        ArrayList<Student> students = DataLoader.loadStudents(filePath);
        if (students == null || students.isEmpty()) {
            System.out.println("No students loaded from file: " + filePath);
            return;
        }

        HashMap<String, Double> weights = new HashMap<>();
        weights.put("attendance", 0.3);
        weights.put("marks", 0.5);
        weights.put("assignment", 0.2);

        for (Student student : students) {
            PerformanceCalculator.assignPerformanceScore(student, weights);
        }

        Collections.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return Double.compare(s2.getPerformanceScore(), s1.getPerformanceScore());
            }
        });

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

        ArrayList<Student> atRiskStudents = AlertEngine.flagAtRiskStudents(students);
        AlertEngine.printAlerts(atRiskStudents);
    }
}
