import java.io.*;
import java.util.ArrayList;

public class DataLoader {

    public static ArrayList<Student> loadStudents(String filePath) {
        ArrayList<Student> students = new ArrayList<>();
        BufferedReader reader = null;

        try {
            reader = new BufferedReader(new FileReader(filePath));
            String line;
            boolean isFirstLine = true;

            while ((line = reader.readLine()) != null) {
                if (isFirstLine) {
                    // skip header row
                    isFirstLine = false;
                    continue;
                }

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length < 5) {
                    continue;
                }

                String name = parts[0].trim();
                String rollNumber = parts[1].trim();
                double attendancePercent = Double.parseDouble(parts[2].trim());
                double marksOutOf100 = Double.parseDouble(parts[3].trim());
                double assignmentScoreOutOf10 = Double.parseDouble(parts[4].trim());

                Student student = new Student(
                        name,
                        rollNumber,
                        attendancePercent,
                        marksOutOf100,
                        assignmentScoreOutOf10,
                        0.0
                );
                students.add(student);
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        return students;
    }
}