
import java.util.ArrayList;

public class Student {
    private String studentId;
    private String name;
    private ArrayList<Double> grades;
    private String department;

    public Student(String studentId,String name,String department){
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.grades = new ArrayList<> ();
    }

    public void addGrade(Double grade) {
        if(grade > 0 && grade <= 100){
            grades.add(grade);
        }else{
            System.out.println("wrong grade!");
        }
    }

    public double calculateAverage() {
        if(grades.isEmpty()){
            return 0;
        }
        Double sum = 0.0;
        for(int i =0; i < grades.size(); i++){
            Double g = grades.get(i);
            sum += g;
        }
        return sum / grades.size();
    }

    public double getHighestGrade() {
        if(grades.isEmpty()){
            return 0;
        }
        double max = grades.get(0);
        for(int i = 0; i < grades.size(); i++){
            if(grades.get(i) > max)
            max = grades.get(i);
        }
        return max;
    }

    public double getLowestGrade() {
        if(grades.isEmpty()){
            return 0;
        }
        double min = grades.get(0);
        for(int i = 0; i < grades.size(); i++){
            if(grades.get(i) < min)
            min = grades.get(i);
        }
        return min; 
    }

    public String getLetterGrade(){
        double avg = calculateAverage();
        if(avg >= 90)
            return "A";
        else if(avg >= 80)
            return "B";
        else if(avg >= 70)
            return "C";
        else if(avg >= 60)
            return "D";
        else return "F";
    }

    public String getStudentInfo() {
        return name + "\t" + studentId + "\t" + department + "average grade : " +  calculateAverage();
    } 
}
