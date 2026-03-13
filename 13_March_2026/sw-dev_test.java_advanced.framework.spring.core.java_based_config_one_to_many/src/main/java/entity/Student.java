package entity;

import java.util.Arrays;

public class Student {

    private int id;
    private String name;
    private Project[] projects;

    public Student() {
    }

    public Student(int id, String name, Project[] projects) {
        this.id = id;
        this.name = name;
        this.projects = projects;
    }

    @Override
    public String toString() {
        return "Student[id=" + id + ", name=" + name +
                ", projects=" + Arrays.toString(projects) + "]";
    }
}