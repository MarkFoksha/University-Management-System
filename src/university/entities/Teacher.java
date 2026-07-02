package university.entities;

import university.enums.TeacherPosition;

public class Teacher extends Person {
    private static int counter = 1;

    private TeacherPosition position;

    public Teacher(String name, String email, TeacherPosition position) {
        super(counter++, name, email);
        this.position = position;
    }


    public void setPosition(TeacherPosition position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return String.format("Teacher[ID=%d, Name='%s', Email='%s', Position=%s]", 
                             id, name, email, position);
    }
}
