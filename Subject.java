public class Student {

    private String name;
    private String rollNumber;
    private double attendancePercent;
    private double marksOutOf100;
    private double assignmentScoreOutOf10;
    private double performanceScore;

    public Student(String name,
                   String rollNumber,
                   double attendancePercent,
                   double marksOutOf100,
                   double assignmentScoreOutOf10,
                   double performanceScore) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.attendancePercent = attendancePercent;
        this.marksOutOf100 = marksOutOf100;
        this.assignmentScoreOutOf10 = assignmentScoreOutOf10;
        this.performanceScore = performanceScore;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public double getAttendancePercent() {
        return attendancePercent;
    }

    public void setAttendancePercent(double attendancePercent) {
        this.attendancePercent = attendancePercent;
    }

    public double getMarksOutOf100() {
        return marksOutOf100;
    }

    public void setMarksOutOf100(double marksOutOf100) {
        this.marksOutOf100 = marksOutOf100;
    }

    public double getAssignmentScoreOutOf10() {
        return assignmentScoreOutOf10;
    }

    public void setAssignmentScoreOutOf10(double assignmentScoreOutOf10) {
        this.assignmentScoreOutOf10 = assignmentScoreOutOf10;
    }

    public double getPerformanceScore() {
        return performanceScore;
    }

    public void setPerformanceScore(double performanceScore) {
        this.performanceScore = performanceScore;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", rollNumber=" + rollNumber +
                ", attendancePercent=" + attendancePercent +
                ", marksOutOf100=" + marksOutOf100 +
                ", assignmentScoreOutOf10=" + assignmentScoreOutOf10 +
                ", performanceScore=" + performanceScore +
                '}';
    }
}
