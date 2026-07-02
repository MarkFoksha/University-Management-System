package university.entities;

import university.enums.Grade;
import university.interfaces.Payable;

public class Enrollment implements Payable {
    private static int counter = 1;

    private final int id;
    private final Student student;
    private final Course course;
    private final String semester;
    private Grade grade;
    private boolean paid;

    public Enrollment(Student student, Course course, String semester) {
        this.id = counter++;
        this.student = student;
        this.course = course;
        this.semester = semester;
        this.grade = Grade.NA;
        this.paid = false;
    }

    public int getId() {
        return id;
    }

    public Student getStudent() {
        return student;
    }


    public Course getCourse() {
        return course;
    }


    public String getSemester() {
        return semester;
    }


    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    @Override
    public boolean isPaid() {
        return paid;
    }

    @Override
    public void pay() {
        this.paid = true;
    }

    @Override
    public String toString() {
        return String.format("Enrollment[ID=%d, Student='%s', Course='%s', Semester='%s', Grade=%s, Paid=%b]",
                id, student.getName(), course.getTitle(), semester, grade, paid);
    }
}
