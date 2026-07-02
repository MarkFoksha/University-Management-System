package university.util;

import university.entities.Enrollment;
import university.entities.Student;
import university.enums.Grade;

/**
 * Утилітарний клас для допоміжних математичних обчислень та сортування.
 * Включає підрахунок GPA та алгоритми сортування масивів.
 */
public class GPAUtils {
    
    public static double getGradePoints(Grade grade) {
        if (grade == null) return 0.0;
        return switch (grade) {
            case A -> 4.0;
            case B -> 3.0;
            case C -> 2.0;
            case D -> 1.0;
            case F, NA -> 0.0;
        };
    }

    // Обчислює середній бал (GPA) для масиву зарахувань
    public static double calculateStudentGPA(Enrollment[] enrollments, int count) {
        if (count == 0) return 0.0;
        double totalPoints = 0;
        int totalCredits = 0;
        for (int i = 0; i < count; i++) {
            if (enrollments[i].getGrade() != Grade.NA) {
                int credits = enrollments[i].getCourse().getCredits();
                totalPoints += getGradePoints(enrollments[i].getGrade()) * credits;
                totalCredits += credits;
            }
        }
        return totalCredits == 0 ? 0.0 : totalPoints / totalCredits;
    }

    // Сортування масиву студентів за їх іменем (алфавітний порядок)
    public static void sortStudentsByName(Student[] students, int count) {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                // Порівняння рядків без урахування регістру
                if (students[j].getName().compareToIgnoreCase(students[j + 1].getName()) > 0) {
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }
    }

    public static class StudentGPA {
        public Student student;
        public double gpa;
        
        public StudentGPA(Student student, double gpa) {
            this.student = student;
            this.gpa = gpa;
        }
    }

    // Сортування масиву студентів за їхнім GPA за спаданням (від найбільшого до найменшого)
    public static void sortStudentsByGPA(StudentGPA[] students, int count) {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (students[j].gpa < students[j + 1].gpa) { // Descending
                    StudentGPA temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }
    }
}
