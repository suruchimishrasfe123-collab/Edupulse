import java.util.ArrayList;

public class AlertEngine {

    /**
     * Returns a new ArrayList containing only students whose performanceScore is below 50.
     */
    public static ArrayList<Student> flagAtRiskStudents(ArrayList<Student> students) {
        ArrayList<Student> atRisk = new ArrayList<>();
        for (Student s : students) {
            if (s.getPerformanceScore() < 50) {
                atRisk.add(s);
            }
        }
        return atRisk;
    }

    /**
     * Prints each at-risk student's name, roll number, and performance score with a warning symbol.
     */
    public static void printAlerts(ArrayList<Student> atRiskStudents) {
        if (atRiskStudents == null || atRiskStudents.isEmpty()) {
            System.out.println("No at-risk students.");
            return;
        }
        System.out.println("--- At-Risk Students ---");
        for (Student s : atRiskStudents) {
            System.out.printf("  [!] %s (Roll: %s) - Performance: %.2f%n",
                    s.getName(),
                    s.getRollNumber(),
                    s.getPerformanceScore());
        }
        System.out.println("------------------------");
    }
}
