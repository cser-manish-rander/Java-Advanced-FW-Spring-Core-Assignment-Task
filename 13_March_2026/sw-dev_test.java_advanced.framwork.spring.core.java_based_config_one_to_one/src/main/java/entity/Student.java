package entity;

public class Student {

    private int id;
    private String name;
    private Project project;

    public Student() {
    }

    public Student(int id, String name, Project project) {
        this.id = id;
        this.name = name;
        this.project = project;
    }

    public String toString() {
        return "Student[id=" + id + ", name=" + name + ", project=" + project + "]";
    }
}