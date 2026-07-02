package university.services;

import university.entities.Student;
import university.enums.StudentStatus;
import university.util.GPAUtils;


// Сервіс для керування студентами (CRUD операції, фільтрація, пошук)
public class StudentService {
    private final Student[] students = new Student[100];
    private int count = 0;

    public void addStudent(String name, String email, int year) {
        if (count >= students.length) throw new IllegalStateException("Array is full");
        students[count++] = new Student(name, email, year);
    }

    public Student[] getAllStudents() {
        Student[] result = new Student[count];
        System.arraycopy(students, 0, result, 0, count);
        return result;
    }

    public Student getStudentById(int id) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == id) return students[i];
        }
        return null;
    }

    public boolean updateStudent(int id, String name, String email, int year) {
        Student student = getStudentById(id);
        if (student != null) {
            student.setName(name);
            student.setEmail(email);
            student.setEnrollmentYear(year);
            return true;
        }
        return false;
    }

    public boolean deleteStudent(int id) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }
                students[--count] = null;
                return true;
            }
        }
        return false;
    }

    public boolean changeStatus(int id, StudentStatus status) {
        Student student = getStudentById(id);
        if (student != null) {
            student.setStatus(status);
            return true;
        }
        return false;
    }

    public Student[] filterByStatus(StudentStatus status) {
        Student[] temp = new Student[count];
        int c = 0;
        for (int i = 0; i < count; i++) {
            if (students[i].getStatus() == status) {
                temp[c++] = students[i];
            }
        }
        Student[] result = new Student[c];
        System.arraycopy(temp, 0, result, 0, c);
        return result;
    }

    public Student[] searchByNameOrEmail(String query) {
        Student[] temp = new Student[count];
        int c = 0;
        for (int i = 0; i < count; i++) {
            if (students[i].getName().toLowerCase().contains(query.toLowerCase()) || 
                students[i].getEmail().toLowerCase().contains(query.toLowerCase())) {
                temp[c++] = students[i];
            }
        }
        Student[] result = new Student[c];
        System.arraycopy(temp, 0, result, 0, c);
        return result;
    }

    public Student[] getStudentsSortedByName() {
        Student[] result = getAllStudents();
        GPAUtils.sortStudentsByName(result, result.length);
        return result;
    }
    public Student[] filterByEnrollmentYear(int year) {
        Student[] temp = new Student[count];
        int c = 0;
        for (int i = 0; i < count; i++) {
            if (students[i].getEnrollmentYear() == year) {
                temp[c++] = students[i];
            }
        }
        Student[] result = new Student[c];
        System.arraycopy(temp, 0, result, 0, c);
        return result;
    }
}
