package entity;

import java.io.Serializable;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Project implements Serializable {

    @Value("101")
    private Integer id;

    @Value("Bus Reservation System")
    private String name;

    @Value("Java AI Based App")
    private String description;

    public Project() {
    }

    @Override
    public String toString() {
        return "Project[id=" + id + ", name=" + name +
                ", description=" + description + "]";
    }
}