/**
 * ?? STUDENT GRADE MANAGEMENT SYSTEM
 * 
 * ?? DESCRIPTION:
 * Build a system to manage student information and grades.
 * 
 * ?? LEARNING OBJECTIVES:
 * - Work with ArrayList and collections
 * - Implement calculation methods
 * - Practice data validation
 * - Learn to organize related data
 * 
 * ?? REQUIREMENTS:
 * 
 * Student Class:
 * ? Private fields:
 *    - studentId (String): unique identifier
 *    - name (String): full name
 *    - grades (ArrayList<Double>): list of grade scores
 *    - department (String): major department
 * 
 * ? Constructor:
 *    - Student(studentId, name, department)
 *    - Initialize empty grades list
 * 
 * ? Public Methods:
 *    - addGrade(grade): Add a grade to student record
 *      ? Validate: grade between 0.0 and 100.0
 *    
 *    - removeGrade(index): Remove grade at specific position
 *    - calculateAverage(): Return average of all grades
 *    - getHighestGrade(): Return highest grade
 *    - getLowestGrade(): Return lowest grade
 *    - getLetterGrade(): Return overall letter grade
 *    - getStudentInfo(): Return formatted student information
 * 
 * ?? EXTRA CHALLENGE:
 * - Add course names for each grade
 * - Implement GPA calculation
 * - Add semester/year for each grade
 * 
 * ?? IMPLEMENTATION TIPS:
 * 1. Create Student class with basic fields
 * 2. Initialize ArrayList in constructor
 * 3. Implement addGrade() with validation
 * 4. Create calculation methods
 * 5. Test with various grade scenarios
 */

import java.util.Scanner;
public class HowToDo {
    // This file contains the exercise description and requirements
    // Use this as a guide to implement your solution
    
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number of students:");
        int n = sc.nextInt();
        sc.nextLine();

        Student[] students = new Student[n];

        for(int i = 0; i < n; i++){
            System.out.println("\nstudent" + (i+1));

            System.out.println("ID: ");
            String id = sc.nextLine();

            System.out.println("Name: ");
            String name = sc.nextLine();

            System.out.println("Department: ");
            String department = sc.nextLine();

            students[i] = new Student(id, name, department);

            System.out.println("Enter number of grade: ");
            int num = sc.nextInt();
            sc.nextLine();

            for(int j = 0; j < num; j++){
                System.out.println("grade" + (j+1) + ": ");
                double grade = sc.nextDouble();
                students[i].addGrade(grade);
            }
            sc.nextLine();
        }

        System.out.println("-----STUDENT INFO-----");
        for(Student s : students){
        System.out.println(s.getStudentInfo());
        System.out.println("Highest Grade: " + s.getHighestGrade());
        System.out.println("Lowest Grade: " + s.getLowestGrade());
        System.out.println("Letter Grade: " + s.getLetterGrade());
        System.out.println();
        }
        sc.close();
    }
}

