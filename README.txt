import java.util.HashMap;

public class PerformanceCalculator {

    /**
     * Calculates a weighted performance score out of 100.
     * Uses 'attendance', 'marks', and 'assignment' weights.
     * Assignment is normalized from 0-10 to 0-100 scale.
     */
    public static double calculateScore(Student student, HashMap<String, Double> weights) {
        double attendance = student.getAttendancePercent() * weights.get("attendance");
        double marks = student.getMarksOutOf100() * weights.get("marks");
        double assignment = (student.getAssignmentScoreOutOf10() * 10.0) * weights.get("assignment");
        return attendance + marks + assignment;
    }

    /**
     * Calculates the performance score and sets it on the student.
     */
    public static void assignPerformanceScore(Student student, HashMap<String, Double> weights) {
        double score = calculateScore(student, weights);
        student.setPerformanceScore(score);
    }
}
