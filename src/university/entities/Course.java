package university.entities;

public class Course {
    private static int counter = 1;
    
    private final int id;
    private String title;
    private int credits;
    private Teacher teacher;

    public Course(String title, int credits, Teacher teacher) {
        this.id = counter++;
        this.title = title;
        this.credits = credits;
        this.teacher = teacher;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    @Override
    public String toString() {
        return String.format("Course[ID=%d, Title='%s', Credits=%d, Teacher='%s']", 
                             id, title, credits, teacher != null ? teacher.getName() : "None");
    }
}
