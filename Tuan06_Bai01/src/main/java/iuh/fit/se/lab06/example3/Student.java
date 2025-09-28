package iuh.fit.se.lab06.example3;

public class Student {
    private long id;
    private String name;
    private Class_ class_;

    public Student(long id, String name, Class_ class_) {
        this.id = id;
        this.name = name;
        this.class_ = class_;
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", class=" + class_ + "]";
    }
}
