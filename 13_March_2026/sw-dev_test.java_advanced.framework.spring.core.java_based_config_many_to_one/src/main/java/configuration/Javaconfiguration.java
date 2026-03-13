package configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import entity.Project;
import entity.Student;

@Configuration
public class Javaconfiguration {

    @Bean
    public Project project() {
        return new Project(301, "Spring Boot Project");
    }

    @Bean
    public Student student1() {
        return new Student(1, "Raja", project());
    }

    @Bean
    public Student student2() {
        return new Student(2, "Aman", project());
    }

    @Bean
    public Student student3() {
        return new Student(3, "Ravi", project());
    }
}