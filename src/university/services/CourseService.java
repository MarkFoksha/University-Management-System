package university.services;

import university.entities.Course;
import university.entities.Teacher;

public class CourseService {
    private final Course[] courses = new Course[50];
    private int count = 0;

    public void addCourse(String title, int credits, Teacher teacher) {
        if (count >= courses.length) throw new IllegalStateException("Array is full");
        courses[count++] = new Course(title, credits, teacher);
    }

    public Course[] getAllCourses() {
        Course[] result = new Course[count];
        System.arraycopy(courses, 0, result, 0, count);
        return result;
    }

    public Course getCourseById(int id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId() == id) return courses[i];
        }
        return null;
    }

    public boolean updateCourse(int id, String title, int credits, Teacher teacher) {
        Course course = getCourseById(id);
        if (course != null) {
            course.setTitle(title);
            course.setCredits(credits);
            course.setTeacher(teacher);
            return true;
        }
        return false;
    }

    public boolean deleteCourse(int id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                courses[--count] = null;
                return true;
            }
        }
        return false;
    }
    public Course[] filterByTeacher(int teacherId) {
        Course[] temp = new Course[count];
        int c = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].getTeacher().getId() == teacherId) {
                temp[c++] = courses[i];
            }
        }
        Course[] result = new Course[c];
        System.arraycopy(temp, 0, result, 0, c);
        return result;
    }

    public Course[] filterByCredits(int credits) {
        Course[] temp = new Course[count];
        int c = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].getCredits() == credits) {
                temp[c++] = courses[i];
            }
        }
        Course[] result = new Course[c];
        System.arraycopy(temp, 0, result, 0, c);
        return result;
    }
}
