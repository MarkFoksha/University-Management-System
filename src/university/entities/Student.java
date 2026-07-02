package university.entities;

import university.enums.StudentStatus;

public class Student extends Person {
    private static int counter = 1;
    
    private StudentStatus status;
    private int enrollmentYear;

    public Student(String name, String email, int enrollmentYear) {
        super(counter++, name, email);
        this.status = StudentStatus.ACTIVE; // default status
        this.enrollmentYear = enrollmentYear;
    }

    public StudentStatus getStatus() {
        return status;
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
    }

    public int getEnrollmentYear() {
        return enrollmentYear;
    }

    public void setEnrollmentYear(int enrollmentYear) {
        this.enrollmentYear = enrollmentYear;
    }

    @Override
    public String toString() {
        return String.format("Student[ID=%d, Name='%s', Email='%s', Status=%s, Year=%d]", 
                             id, name, email, status, enrollmentYear);
    }
}
