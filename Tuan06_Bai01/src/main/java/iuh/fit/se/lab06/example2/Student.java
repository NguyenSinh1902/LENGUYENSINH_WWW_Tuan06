package iuh.fit.se.lab06.example2;

public class Student {
    private long id;
    private String name;
    private Class_ class_;

    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setClass_(Class_ class_) {
        this.class_ = class_;
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", class=" + class_ + "]";
    }
}
