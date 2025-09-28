package iuh.fit.se.lab06.example2;

public class Class_ {
    private String classId;
    private String className;

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    @Override
    public String toString() {
        return "Class [classId=" + classId + ", className=" + className + "]";
    }
}
