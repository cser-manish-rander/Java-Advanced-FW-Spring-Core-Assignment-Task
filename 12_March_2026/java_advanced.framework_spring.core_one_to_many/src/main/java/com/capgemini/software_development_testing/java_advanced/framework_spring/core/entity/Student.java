package com.capgemini.software_development_testing.java_advanced.framework_spring.core.entity;

import java.io.Serializable;
import java.util.List;

public class Student implements Serializable {

    private Integer id;
    private String name;
    private String mailId;
    private Long contactNumber;
    private List<Project> projects;

    public Student() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getMailId() { return mailId; }
    public void setMailId(String mailId) { this.mailId = mailId; }

    public Long getContactNumber() { return contactNumber; }
    public void setContactNumber(Long contactNumber) { this.contactNumber = contactNumber; }

    public List<Project> getProjects() { return projects; }
    public void setProjects(List<Project> projects) { this.projects = projects; }

    @Override
    public String toString() {

        String result = "Student(id=" + id +
                ", name=" + name +
                ", mailId=" + mailId +
                ", contactNumber=" + contactNumber +
                ", projects=" + projects + ")";

        for(Project p : projects) {
            result += "\n" + p;
        }

        return result;
    }
}