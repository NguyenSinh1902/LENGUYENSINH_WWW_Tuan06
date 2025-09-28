package iuh.fit.se.lab06.example3;

public class Class_ {
    private String classId;
    private String className;

    public Class_() {}

    public Class_(String classId, String className) {
        this.classId = classId;
        this.className = className;
    }

    @Override
    public String toString() {
        return "Class_ [classId=" + classId + ", className=" + className + "]";
    }
}
