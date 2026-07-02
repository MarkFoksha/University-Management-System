package university.services;

import university.entities.Teacher;
import university.enums.TeacherPosition;

public class TeacherService {
    private final Teacher[] teachers = new Teacher[50];
    private int count = 0;

    public void addTeacher(String name, String email, TeacherPosition position) {
        if (count >= teachers.length) throw new IllegalStateException("Array is full");
        teachers[count++] = new Teacher(name, email, position);
    }

    public Teacher[] getAllTeachers() {
        Teacher[] result = new Teacher[count];
        System.arraycopy(teachers, 0, result, 0, count);
        return result;
    }

    public Teacher getTeacherById(int id) {
        for (int i = 0; i < count; i++) {
            if (teachers[i].getId() == id) return teachers[i];
        }
        return null;
    }

    public boolean updateTeacher(int id, String name, String email, TeacherPosition position) {
        Teacher teacher = getTeacherById(id);
        if (teacher != null) {
            teacher.setName(name);
            teacher.setEmail(email);
            teacher.setPosition(position);
            return true;
        }
        return false;
    }

    public boolean deleteTeacher(int id) {
        for (int i = 0; i < count; i++) {
            if (teachers[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    teachers[j] = teachers[j + 1];
                }
                teachers[--count] = null;
                return true;
            }
        }
        return false;
    }
}
