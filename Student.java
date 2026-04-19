EduPulse - Student Performance Analytics Dashboard
==================================================

1. Project Description
----------------------

EduPulse is a simple Java console application that reads student records from a CSV file, 
calculates a weighted performance score for each student, and displays a performance 
leaderboard along with alerts for at-risk students.

Each student is evaluated based on:
- Attendance percentage
- Exam marks (out of 100)
- Assignment score (out of 10)

The app:
- Loads student data from `students.csv`
- Computes a performance score out of 100 for each student
- Sorts students by performance (highest to lowest)
- Marks students with low performance as "AT RISK"
- Prints a separate list of at-risk students


2. How to Run the Project
-------------------------

Prerequisites:
- Java JDK 8 or higher installed
- `javac` and `java` available on your system PATH

Files required in the same directory:
- `Student.java`
- `Subject.java`          (if/when implemented)
- `PerformanceCalculator.java`
- `AlertEngine.java`
- `DataLoader.java`
- `Dashboard.java`
- `students.csv`

Steps (from the `Edupulse` directory):

1. Compile all Java files:

   Windows (PowerShell or Command Prompt):
   javac *.java

2. Run the dashboard (main class):

   java Dashboard

3. Make sure `students.csv` is in the same folder as the `.java` and `.class` files, 
   or update the file path in `Dashboard.java` (the `filePath` variable in `main`).


3. Classes Overview
-------------------

3.1 Student
-----------

Represents a single student and their academic data.

Key responsibilities:
- Stores student attributes:
  - `name`
  - `rollNumber`
  - `attendancePercent`
  - `marksOutOf100`
  - `assignmentScoreOutOf10`
  - `performanceScore`
- Provides getters and setters for all fields
- Provides a `toString()` implementation for debugging/printing

Typical usage:
- Created from parsed CSV data
- Passed to `PerformanceCalculator` to compute and set `performanceScore`
- Used by `Dashboard` and `AlertEngine` to display and analyze performance


3.2 Subject
-----------

Represents a course or subject associated with a student (or set of students).

Typical responsibilities (conceptual, may vary by implementation):
- Store basic metadata about a subject (e.g., `subjectName`, `subjectCode`, etc.)
- Potentially act as a grouping element if extended in the future
- Allow future expansion towards multiple subjects per student

(In the current simple version of EduPulse, the core pipeline focuses 
on student-level performance, but `Subject` is provided as a building block 
for future enhancements.)


3.3 PerformanceCalculator
-------------------------

Responsible for calculating the weighted performance score for each student.

Key methods:
- `calculateScore(Student student, HashMap<String, Double> weights)`  
  - Returns a `double` performance score out of 100.
- `assignPerformanceScore(Student student, HashMap<String, Double> weights)`  
  - Calculates the score and sets it directly on the `Student` object.

Inputs:
- `Student` object with:
  - Attendance percentage (0–100)
  - Marks out of 100
  - Assignment score out of 10
- `weights` map containing:
  - `"attendance"` weight
  - `"marks"` weight
  - `"assignment"` weight

It also normalizes the assignment score from a 0–10 scale to a 0–100 scale 
before applying the weight.


3.4 AlertEngine
---------------

Identifies and reports students who are at risk based on their performance score.

Key methods:
- `flagAtRiskStudents(ArrayList<Student> students)`  
  - Returns a new list containing only students whose `performanceScore` is below 50.
- `printAlerts(ArrayList<Student> atRiskStudents)`  
  - Prints an alert for each at-risk student, including name, roll number, and score.

Behavior:
- If there are no at-risk students, it prints `"No at-risk students."`
- If there are at-risk students, it prints them under the header:
  `--- At-Risk Students ---`


3.5 DataLoader
--------------

Handles reading student data from a CSV file and converting it into `Student` objects.

Key method:
- `loadStudents(String filePath)`  
  - Reads the CSV at `filePath`
  - Skips the header row
  - Ignores empty lines
  - Parses each row into:
    - `name`
    - `rollNumber`
    - `attendancePercent`
    - `marksOutOf100`
    - `assignmentScoreOutOf10`
  - Creates and returns an `ArrayList<Student>` with initial `performanceScore` set to 0.0

Expected CSV format (header + rows):
name,rollNumber,attendancePercent,marksOutOf100,assignmentScoreOutOf10


3.6 Dashboard
-------------

Main entry point of the application.

Key responsibilities:
- Defines `public static void main(String[] args)`
- Sets the CSV path (by default: `students.csv`)
- Calls `DataLoader.loadStudents(...)` to load all students
- Defines the weights for performance calculation:
  - `"attendance"` -> 0.3
  - `"marks"`      -> 0.5
  - `"assignment"` -> 0.2
- Invokes `PerformanceCalculator.assignPerformanceScore(...)` for each student
- Sorts students by `performanceScore` in descending order
- Prints a leaderboard table showing:
  - Rank
  - Name
  - Roll number
  - Score
  - Status (`"AT RISK"` or `"Good"`)
- Uses `AlertEngine` to:
  - Filter at-risk students
  - Print detailed alerts for them


4. Performance Score Formula
----------------------------

EduPulse uses a weighted formula to compute a performance score out of 100.

Let:
- `A` = attendance percentage (0–100)
- `M` = marks out of 100 (0–100)
- `As` = assignment score out of 10 (0–10)

The final performance score `Score` is:

Score = (A × 0.3) + (M × 0.5) + ((As × 10) × 0.2)

Explanation:
- Attendance contributes 30% of the final score.
- Marks contribute 50% of the final score.
- Assignment contributes 20% of the final score, but is first scaled from 0–10 to 0–100:
  - `As × 10` converts it to a 0–100 scale.
  - Then it is multiplied by the assignment weight `0.2`.


5. Sample Input (students.csv)
------------------------------

Example `students.csv` used by the project:

name,rollNumber,attendancePercent,marksOutOf100,assignmentScoreOutOf10
Rahul Sharma,BT2025001,85.0,78.0,8.0
Priya Singh,BT2025002,92.0,88.0,9.0
Aman Verma,BT2025003,60.0,45.0,5.0
Neha Gupta,BT2025004,45.0,38.0,3.0
Rohan Mehta,BT2025005,78.0,72.0,7.0
Ananya Sharma,BT2025006,30.0,25.0,2.0
Vikram Singh,BT2025007,88.0,91.0,9.5
Sneha Patel,BT2025008,55.0,42.0,4.0
Karan Malhotra,BT2025009,95.0,94.0,10.0
Divya Rawat,BT2025010,40.0,35.0,3.5


6. Sample Output
----------------

Running:

java Dashboard

Produces output similar to:

=== Student Performance Leaderboard ===
Rank  Name                 Roll No    Score      Status    
-----------------------------------------------------------
1     Karan Malhotra       BT2025009  95.50      Good      
2     Vikram Singh         BT2025007  90.90      Good      
3     Priya Singh          BT2025002  89.60      Good      
4     Rahul Sharma         BT2025001  80.50      Good      
5     Rohan Mehta          BT2025005  73.40      Good      
6     Aman Verma           BT2025003  50.50      Good      
7     Sneha Patel          BT2025008  45.50      AT RISK   
8     Neha Gupta           BT2025004  38.50      AT RISK   
9     Divya Rawat          BT2025010  36.50      AT RISK   
10    Ananya Sharma        BT2025006  25.50      AT RISK   


--- At-Risk Students ---
  [!] Sneha Patel (Roll: BT2025008) - Performance: 45.50
  [!] Neha Gupta (Roll: BT2025004) - Performance: 38.50
  [!] Divya Rawat (Roll: BT2025010) - Performance: 36.50
  [!] Ananya Sharma (Roll: BT2025006) - Performance: 25.50
------------------------

(Note: Exact spacing/formatting may vary slightly depending on the console, 
but the content and ordering will be similar.)