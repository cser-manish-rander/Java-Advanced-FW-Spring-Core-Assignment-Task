package entity;

import java.util.Arrays;

public class Student {

    private int id;
    private String name;
    private Project[] projects;

    public Student() {}

    public Student(int id, String name, Project[] projects) {
        this.id = id;
        this.name = name;
        this.projects = projects;
    }

    public Project[] getProjects() {
        return projects;
    }

    public String toString() {
        return "Student[id=" + id + ", name=" + name + "]";
    }
}