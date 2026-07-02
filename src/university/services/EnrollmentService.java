package university.services;

import university.entities.Course;
import university.entities.Enrollment;
import university.entities.Student;
import university.enums.Grade;

public class EnrollmentService {
    private final Enrollment[] enrollments = new Enrollment[200];
    private int count = 0;

    public void addEnrollment(Student student, Course course, String semester) {
        if (count >= enrollments.length) throw new IllegalStateException("Array is full");
        enrollments[count++] = new Enrollment(student, course, semester);
    }

    public Enrollment getEnrollmentById(int id) {
        for (int i = 0; i < count; i++) {
            if (enrollments[i].getId() == id) return enrollments[i];
        }
        return null;
    }

    public boolean setGrade(int id, Grade grade) {
        Enrollment enrollment = getEnrollmentById(id);
        if (enrollment != null) {
            enrollment.setGrade(grade);
            return true;
        }
        return false;
    }

    public boolean markAsPaid(int id) {
        Enrollment enrollment = getEnrollmentById(id);
        if (enrollment != null) {
            enrollment.pay();
            return true;
        }
        return false;
    }

    public Enrollment[] getStudentEnrollments(int studentId) {
        Enrollment[] temp = new Enrollment[count];
        int c = 0;
        for (int i = 0; i < count; i++) {
            if (enrollments[i].getStudent().getId() == studentId) {
                temp[c++] = enrollments[i];
            }
        }
        Enrollment[] result = new Enrollment[c];
        System.arraycopy(temp, 0, result, 0, c);
        return result;
    }

    public Enrollment[] getUnpaidEnrollments() {
        Enrollment[] temp = new Enrollment[count];
        int c = 0;
        for (int i = 0; i < count; i++) {
            if (!enrollments[i].isPaid()) {
                temp[c++] = enrollments[i];
            }
        }
        Enrollment[] result = new Enrollment[c];
        System.arraycopy(temp, 0, result, 0, c);
        return result;
    }
    public Enrollment[] getEnrollmentsByCourse(int courseId) {
        Enrollment[] temp = new Enrollment[count];
        int c = 0;
        for (int i = 0; i < count; i++) {
            if (enrollments[i].getCourse().getId() == courseId) {
                temp[c++] = enrollments[i];
            }
        }
        Enrollment[] result = new Enrollment[c];
        System.arraycopy(temp, 0, result, 0, c);
        return result;
    }

    public Enrollment[] getEnrollmentsBySemester(String semester) {
        Enrollment[] temp = new Enrollment[count];
        int c = 0;
        for (int i = 0; i < count; i++) {
            if (enrollments[i].getSemester().equalsIgnoreCase(semester)) {
                temp[c++] = enrollments[i];
            }
        }
        Enrollment[] result = new Enrollment[c];
        System.arraycopy(temp, 0, result, 0, c);
        return result;
    }
}
