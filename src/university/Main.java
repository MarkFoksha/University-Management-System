package university;

import university.entities.*;
import university.enums.*;
import university.services.*;
import university.util.GPAUtils;
import university.util.GPAUtils.StudentGPA;

import java.util.Scanner;

// Головний клас програми
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();
    private static final TeacherService teacherService = new TeacherService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService();

    static void main() {
        // Ініціалізація початкових даних для тестування
        seedData();
        
        // Головний цикл програми
        while (true) {
            System.out.println("\n--- ГОЛОВНЕ МЕНЮ ---");
            System.out.println("1. Студенти");
            System.out.println("2. Викладачі");
            System.out.println("3. Курси");
            System.out.println("4. Зарахування");
            System.out.println("5. Звіти/Пошук");
            System.out.println("0. Вихід");
            System.out.print("Оберіть опцію: ");
            
            String choice = scanner.nextLine();
            
            // Глобальний блок try-catch перехоплює всі помилки валідації
            try {
                switch (choice) {
                    case "1": manageStudents(); break;
                    case "2": manageTeachers(); break;
                    case "3": manageCourses(); break;
                    case "4": manageEnrollments(); break;
                    case "5": manageReports(); break;
                    case "0":
                        System.out.println("Вихід з програми. До побачення!");
                        return;
                    default:
                        System.out.println("Невірний вибір. Спробуйте ще раз.");
                }
            } catch (Exception e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }

    private static void seedData() {
        studentService.addStudent("Іван Франко", "ivan@uni.edu", 2023);
        studentService.addStudent("Леся Українка", "lesya@uni.edu", 2022);
        
        teacherService.addTeacher("Тарас Шевченко", "taras@uni.edu", TeacherPosition.PROFESSOR);
        
        Teacher t1 = teacherService.getTeacherById(1);
        courseService.addCourse("Українська література", 5, t1);
        courseService.addCourse("Історія", 4, t1);
    }

    // Меню керування студентами
    private static void manageStudents() {
        System.out.println("\n--- Студенти ---");
        System.out.println("1. Додати");
        System.out.println("2. Показати всіх");
        System.out.println("3. Оновити");
        System.out.println("4. Видалити");
        System.out.println("5. Змінити статус");
        System.out.println("6. Фільтр за статусом");
        System.out.println("7. Фільтр за роком навчання");
        System.out.print("Оберіть опцію: ");
        String choice = scanner.nextLine();

        switch (choice) {
            case "1" -> {
                System.out.print("Ім'я: ");
                String name = scanner.nextLine();
                System.out.print("Email: ");
                String email = scanner.nextLine();
                System.out.print("Рік вступу: ");
                int year = Integer.parseInt(scanner.nextLine());
                if (year < 2000 || year > 2100) throw new IllegalArgumentException("Некоректний рік");
                if (!email.contains("@")) throw new IllegalArgumentException("Неправильний формат email");
                studentService.addStudent(name, email, year);
                System.out.println("Студента додано успішно.");
            }
            case "2" -> {
                for (Student s : studentService.getAllStudents()) System.out.println(s);
            }
            case "3" -> {
                System.out.print("ID студента: ");
                int id = Integer.parseInt(scanner.nextLine());
                System.out.print("Нове ім'я: ");
                String name = scanner.nextLine();
                System.out.print("Новий email: ");
                String email = scanner.nextLine();
                System.out.print("Новий рік: ");
                int year = Integer.parseInt(scanner.nextLine());
                if (studentService.updateStudent(id, name, email, year)) {
                    System.out.println("Оновлено.");
                } else {
                    System.out.println("Студента не знайдено.");
                }
            }
            case "4" -> {
                System.out.print("ID студента: ");
                int id = Integer.parseInt(scanner.nextLine());
                if (studentService.deleteStudent(id)) System.out.println("Видалено.");
                else System.out.println("Не знайдено.");
            }
            case "5" -> {
                System.out.print("ID студента: ");
                int id = Integer.parseInt(scanner.nextLine());
                System.out.print("Новий статус (ACTIVE, ON_LEAVE, EXPELLED, GRADUATED): ");
                StudentStatus status = StudentStatus.valueOf(scanner.nextLine().toUpperCase());
                if (studentService.changeStatus(id, status)) System.out.println("Статус змінено.");
                else System.out.println("Не знайдено.");
            }
            case "6" -> {
                System.out.print("Статус (ACTIVE, ON_LEAVE, EXPELLED, GRADUATED): ");
                StudentStatus status = StudentStatus.valueOf(scanner.nextLine().toUpperCase());
                for (Student s : studentService.filterByStatus(status)) System.out.println(s);
            }
            case "7" -> {
                System.out.print("Рік вступу: ");
                int year = Integer.parseInt(scanner.nextLine());
                for (Student s : studentService.filterByEnrollmentYear(year)) System.out.println(s);
            }
        }
    }

    // Меню керування викладачами
    private static void manageTeachers() {
        System.out.println("\n--- Викладачі ---");
        System.out.println("1. Додати");
        System.out.println("2. Показати всіх");
        System.out.println("3. Оновити");
        System.out.println("4. Видалити");
        System.out.print("Оберіть опцію: ");
        String choice = scanner.nextLine();
        
        switch (choice) {
            case "1" -> {
                System.out.print("Ім'я: "); String name = scanner.nextLine();
                System.out.print("Email: "); String email = scanner.nextLine();
                System.out.print("Посада (ASSISTANT, LECTURER, PROFESSOR): ");
                TeacherPosition pos = TeacherPosition.valueOf(scanner.nextLine().toUpperCase());
                teacherService.addTeacher(name, email, pos);
                System.out.println("Додано.");
            }
            case "2" -> {
                for (Teacher t : teacherService.getAllTeachers()) System.out.println(t);
            }
            case "3" -> {
                System.out.print("ID викладача: "); int id = Integer.parseInt(scanner.nextLine());
                System.out.print("Нове ім'я: "); String name = scanner.nextLine();
                System.out.print("Новий email: "); String email = scanner.nextLine();
                System.out.print("Нова посада (ASSISTANT, LECTURER, PROFESSOR): ");
                TeacherPosition pos = TeacherPosition.valueOf(scanner.nextLine().toUpperCase());
                if (teacherService.updateTeacher(id, name, email, pos)) System.out.println("Оновлено.");
                else System.out.println("Викладача не знайдено.");
            }
            case "4" -> {
                System.out.print("ID викладача: "); int id = Integer.parseInt(scanner.nextLine());
                if (teacherService.deleteTeacher(id)) System.out.println("Видалено.");
                else System.out.println("Не знайдено.");
            }
        }
    }

    // Меню керування курсами
    private static void manageCourses() {
        System.out.println("\n--- Курси ---");
        System.out.println("1. Додати");
        System.out.println("2. Показати всіх");
        System.out.println("3. Оновити");
        System.out.println("4. Видалити");
        System.out.println("5. Фільтр за викладачем");
        System.out.println("6. Фільтр за кредитами");
        System.out.print("Оберіть опцію: ");
        String choice = scanner.nextLine();
        
        switch (choice) {
            case "1" -> {
                System.out.print("Назва: "); String title = scanner.nextLine();
                System.out.print("Кредити: "); int credits = Integer.parseInt(scanner.nextLine());
                System.out.print("ID викладача: "); int tId = Integer.parseInt(scanner.nextLine());
                Teacher t = teacherService.getTeacherById(tId);
                if (t == null) throw new IllegalArgumentException("Викладача не знайдено");
                courseService.addCourse(title, credits, t);
                System.out.println("Додано.");
            }
            case "2" -> {
                for (Course c : courseService.getAllCourses()) System.out.println(c);
            }
            case "3" -> {
                System.out.print("ID курсу: "); int id = Integer.parseInt(scanner.nextLine());
                System.out.print("Нова назва: "); String title = scanner.nextLine();
                System.out.print("Нові кредити: "); int credits = Integer.parseInt(scanner.nextLine());
                System.out.print("Новий ID викладача: "); int tId = Integer.parseInt(scanner.nextLine());
                Teacher t = teacherService.getTeacherById(tId);
                if (t == null) throw new IllegalArgumentException("Викладача не знайдено");
                if (courseService.updateCourse(id, title, credits, t)) System.out.println("Оновлено.");
                else System.out.println("Курс не знайдено.");
            }
            case "4" -> {
                System.out.print("ID курсу: "); int id = Integer.parseInt(scanner.nextLine());
                if (courseService.deleteCourse(id)) System.out.println("Видалено.");
                else System.out.println("Не знайдено.");
            }
            case "5" -> {
                System.out.print("ID викладача: "); int tId = Integer.parseInt(scanner.nextLine());
                for (Course c : courseService.filterByTeacher(tId)) System.out.println(c);
            }
            case "6" -> {
                System.out.print("Кількість кредитів: "); int credits = Integer.parseInt(scanner.nextLine());
                for (Course c : courseService.filterByCredits(credits)) System.out.println(c);
            }
        }
    }

    // Меню керування зарахуваннями та оцінками
    private static void manageEnrollments() {
        System.out.println("\n--- Зарахування ---");
        System.out.println("1. Зарахувати студента на курс");
        System.out.println("2. Виставити оцінку");
        System.out.println("3. Оплатити");
        System.out.println("4. Транскрипт студента (GPA)");
        System.out.print("Оберіть опцію: ");
        String choice = scanner.nextLine();

        switch (choice) {
            case "1" -> {
                System.out.print("ID студента: ");
                int sId = Integer.parseInt(scanner.nextLine());
                System.out.print("ID курсу: ");
                int cId = Integer.parseInt(scanner.nextLine());
                System.out.print("Семестр (напр. Fall 2023): ");
                String sem = scanner.nextLine();
                Student s = studentService.getStudentById(sId);
                Course c = courseService.getCourseById(cId);
                if (s == null || c == null) throw new IllegalArgumentException("Студента або курс не знайдено");
                enrollmentService.addEnrollment(s, c, sem);
                System.out.println("Зараховано.");
            }
            case "2" -> {
                System.out.print("ID зарахування: ");
                int eId = Integer.parseInt(scanner.nextLine());
                System.out.print("Оцінка (A, B, C, D, F, NA): ");
                Grade g = Grade.valueOf(scanner.nextLine().toUpperCase());
                if (enrollmentService.setGrade(eId, g)) System.out.println("Оцінку виставлено.");
                else System.out.println("Зарахування не знайдено.");
            }
            case "3" -> {
                System.out.print("ID зарахування: ");
                int eId = Integer.parseInt(scanner.nextLine());
                if (enrollmentService.markAsPaid(eId)) System.out.println("Оплачено.");
                else System.out.println("Зарахування не знайдено.");
            }
            case "4" -> {
                System.out.print("ID студента: ");
                int sId = Integer.parseInt(scanner.nextLine());
                Enrollment[] enrollments = enrollmentService.getStudentEnrollments(sId);
                System.out.println("--- Транскрипт ---");
                for (Enrollment e : enrollments) System.out.println(e);
                double gpa = GPAUtils.calculateStudentGPA(enrollments, enrollments.length);
                System.out.println("Середній бал (GPA): " + gpa);
            }
        }
    }

    // Меню звітів та пошуку
    private static void manageReports() {
        System.out.println("\n--- Звіти/Пошук ---");
        System.out.println("1. Пошук студента (Ім'я / Email)");
        System.out.println("2. Неоплачені курси");
        System.out.println("3. Топ студентів за GPA");
        System.out.println("4. Всі студенти (Сортування за ПІБ)");
        System.out.println("5. Середній GPA по курсу");
        System.out.println("6. Середній GPA по семестру");
        System.out.print("Оберіть опцію: ");
        String choice = scanner.nextLine();

        switch (choice) {
            case "1" -> {
                System.out.print("Введіть запит: ");
                String q = scanner.nextLine();
                Student[] found = studentService.searchByNameOrEmail(q);
                for (Student s : found) System.out.println(s);
            }
            case "2" -> {
                Enrollment[] unpaid = enrollmentService.getUnpaidEnrollments();
                for (Enrollment e : unpaid) System.out.println(e);
            }
            case "3" -> {
                Student[] students = studentService.getAllStudents();
                StudentGPA[] studentGPA = new StudentGPA[students.length];
                for (int i = 0; i < students.length; i++) {
                    Enrollment[] enrollments = enrollmentService.getStudentEnrollments(students[i].getId());
                    double gpa = GPAUtils.calculateStudentGPA(enrollments, enrollments.length);
                    studentGPA[i] = new StudentGPA(students[i], gpa);
                }
                GPAUtils.sortStudentsByGPA(studentGPA, studentGPA.length);
                for (StudentGPA sg : studentGPA) {
                    System.out.printf("%s - GPA: %.2f\n", sg.student.getName(), sg.gpa);
                }
            }
            case "4" -> {
                Student[] sorted = studentService.getStudentsSortedByName();
                for (Student s : sorted) System.out.println(s);
            }
            case "5" -> {
                System.out.print("ID курсу: ");
                int cId = Integer.parseInt(scanner.nextLine());
                Enrollment[] courseEnrollments = enrollmentService.getEnrollmentsByCourse(cId);
                double gpa = GPAUtils.calculateStudentGPA(courseEnrollments, courseEnrollments.length);
                System.out.println("Середній GPA по курсу: " + gpa);
            }
            case "6" -> {
                System.out.print("Семестр (напр. Fall 2023): ");
                String sem = scanner.nextLine();
                Enrollment[] semEnrollments = enrollmentService.getEnrollmentsBySemester(sem);
                double gpa = GPAUtils.calculateStudentGPA(semEnrollments, semEnrollments.length);
                System.out.println("Середній GPA по семестру: " + gpa);
            }
        }
    }
}
