package configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import entity.Project;
import entity.Student;

@Configuration
public class Javaconfiguration {

    @Bean
    public Project project() {
        return new Project(201,"Spring Project");
    }

    @Bean
    public Student student() {
        return new Student(1,"Raja",project());
    }

}