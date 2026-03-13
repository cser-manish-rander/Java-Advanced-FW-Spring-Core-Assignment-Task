package entity;

import java.io.Serializable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student implements Serializable {

    @Value("1")
    private Integer id;

    @Value("Raja")
    private String name;

    @Value("raja@gmail.com")
    private String email;

    @Value("9876543210")
    private Long contactNumber;

    @Autowired
    private Project project;

    public Student() {
    }

    public Project getProject() {
        return project;
    }

    @Override
    public String toString() {
        return "Student[id=" + id + ", name=" + name +
                ", email=" + email + ", contactNumber=" + contactNumber + "]";
    }
}