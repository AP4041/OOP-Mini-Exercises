import java.util.*;

class GradeEntry {
    private String course;
    private String semester;
    private double grade; // 0.0 - 100.0

    public GradeEntry(double grade, String course, String semester) {
        this.grade = grade;
        this.course = course == null ? "" : course;
        this.semester = semester == null ? "" : semester;
    }

    public double getGrade() { return grade; }
    public String getCourse() { return course; }
    public String getSemester() { return semester; }

    @Override
    public String toString() {
        return String.format("%s (%.2f) - %s", course, grade, semester);
    }
}

public class Student {
    private String studentId;
    private String name;
    private String department;
    private ArrayList<GradeEntry> grades;

    public Student(String studentId, String name, String department) {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be empty");
        }
        this.studentId = studentId.trim();
        this.name = name == null ? "" : name;
        this.department = department == null ? "" : department;
        this.grades = new ArrayList<>();
    }
    public String addGrade(double grade) {
        return addGrade(grade, "", "");
    }

    public String addGrade(double grade, String course, String semester) {
        if (grade < 0.0 || grade > 100.0) {
            return "Failure: Grade must be between 0.0 and 100.0";
        }
        grades.add(new GradeEntry(grade, course, semester));
        return "Success: Grade added";
    }

    public String removeGrade(int index) {
        if (grades.isEmpty()) return "Failure: No grades to remove";
        if (index < 0 || index >= grades.size()) return "Failure: Invalid index";
        grades.remove(index);
        return "Success: Grade removed";
    }

    public double calculateAverage() {
        if (grades.isEmpty()) return 0.0;
        double sum = 0.0;
        for (GradeEntry ge : grades) sum += ge.getGrade();
        return sum / grades.size();
    }

    public double getHighestGrade() {
        if (grades.isEmpty()) return 0.0;
        double max = Double.NEGATIVE_INFINITY;
        for (GradeEntry ge : grades) max = Math.max(max, ge.getGrade());
        return max;
    }

    public double getLowestGrade() {
        if (grades.isEmpty()) return 0.0;
        double min = Double.POSITIVE_INFINITY;
        for (GradeEntry ge : grades) min = Math.min(min, ge.getGrade());
        return min;
    }

    public int getGradeCount() {
        return grades.size();
    }

    public String getLetterGrade() {
        double avg = calculateAverage();
        if (avg >= 90.0) return "A";
        if (avg >= 80.0) return "B";
        if (avg >= 70.0) return "C";
        if (avg >= 60.0) return "D";
        return "F";
    }

    public double calculateGPA() {
        if (grades.isEmpty()) return 0.0;
        double totalPoints = 0.0;
        for (GradeEntry ge : grades) {
            totalPoints += numericToGpa(ge.getGrade());
        }
        return totalPoints / grades.size();
    }

    private double numericToGpa(double grade) {
        if (grade >= 90.0) return 4.0;
        if (grade >= 80.0) return 3.0;
        if (grade >= 70.0) return 2.0;
        if (grade >= 60.0) return 1.0;
        return 0.0;
    }

    public String getStudentInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("Student ID: ").append(studentId).append('\n');
        sb.append("Name: ").append(name).append('\n');
        sb.append("Department: ").append(department).append('\n');
        sb.append("Grades (count=").append(getGradeCount()).append("):\n");
        for (int i = 0; i < grades.size(); i++) {
            sb.append("  [").append(i).append("] ").append(grades.get(i).toString()).append('\n');
        }
        sb.append(String.format("Average: %.2f\n", calculateAverage()));
        sb.append(String.format("Highest: %.2f\n", getHighestGrade()));
        sb.append(String.format("Lowest: %.2f\n", getLowestGrade()));
        sb.append("Letter Grade: ").append(getLetterGrade()).append('\n');
        sb.append(String.format("GPA (4.0): %.2f\n", calculateGPA()));
        return sb.toString();
    }

    public List<Double> getRawGrades() {
        List<Double> list = new ArrayList<>();
        for (GradeEntry ge : grades) list.add(ge.getGrade());
        return list;
    }

    public static Map<String, Object> gradeStatistics(List<Double> gradeList) {
        Map<String, Object> stats = new HashMap<>();
        if (gradeList == null || gradeList.isEmpty()) {
            stats.put("average", 0.0);
            stats.put("median", 0.0);
            stats.put("stdDev", 0.0);
            stats.put("count", 0);
            stats.put("distribution", new HashMap<String,Integer>());
            return stats;
        }
        int n = gradeList.size();
        double sum = 0.0;
        for (double g : gradeList) sum += g;
        double avg = sum / n;

        List<Double> sorted = new ArrayList<>(gradeList);
        Collections.sort(sorted);
        double median = (n % 2 == 1) ? sorted.get(n/2) : (sorted.get(n/2 - 1) + sorted.get(n/2))/2.0;

        double variance = 0.0;
        for (double g : gradeList) variance += Math.pow(g - avg, 2);
        variance = variance / n;
        double stdDev = Math.sqrt(variance);

        Map<String, Integer> dist = new LinkedHashMap<>();
        dist.put("A (90-100)", 0);
        dist.put("B (80-89)", 0);
        dist.put("C (70-79)", 0);
        dist.put("D (60-69)", 0);
        dist.put("F (0-59)", 0);
        for (double g : gradeList) {
            if (g >= 90) dist.put("A (90-100)", dist.get("A (90-100)") + 1);
            else if (g >= 80) dist.put("B (80-89)", dist.get("B (80-89)") + 1);
            else if (g >= 70) dist.put("C (70-79)", dist.get("C (70-79)") + 1);
            else if (g >= 60) dist.put("D (60-69)", dist.get("D (60-69)") + 1);
            else dist.put("F (0-59)", dist.get("F (0-59)") + 1);
        }

        stats.put("average", avg);
        stats.put("median", median);
        stats.put("stdDev", stdDev);
        stats.put("count", n);
        stats.put("distribution", dist);
        return stats;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        Student s = new Student(id, name, dept);

        while (true) {
            System.out.println(" --- MENU ---");
                    System.out.println("1. Add Grade");
            System.out.println("2. Remove Grade");
            System.out.println("3. Show Student Info");
            System.out.println("4. Show Grade Statistics");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter grade (0-100): ");
                    double g = Double.parseDouble(sc.nextLine());
                    System.out.print("Course name: ");
                    String course = sc.nextLine();
                    System.out.print("Semester: ");
                    String sem = sc.nextLine();
                    System.out.println(s.addGrade(g, course, sem));
                    break;

                case 2:
                    System.out.print("Enter index to remove: ");
                    int idx = Integer.parseInt(sc.nextLine());
                    System.out.println(s.removeGrade(idx));
                    break;

                case 3:
                    System.out.println(" " + s.getStudentInfo());
                    break;

                case 4:
                    Map<String, Object> stats = Student.gradeStatistics(s.getRawGrades());
                    System.out.println(" Grade Statistics:");
                    System.out.println("Average: " + stats.get("average"));
                    System.out.println("Median: " + stats.get("median"));
                    System.out.println("Std Dev: " + stats.get("stdDev"));
                    System.out.println("Distribution: " + stats.get("distribution"));
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
