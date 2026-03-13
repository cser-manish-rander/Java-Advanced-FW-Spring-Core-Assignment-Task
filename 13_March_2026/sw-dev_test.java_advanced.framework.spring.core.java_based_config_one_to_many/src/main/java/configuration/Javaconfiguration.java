package configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import entity.Project;
import entity.Student;

@Configuration
public class Javaconfiguration {

    @Bean
    public Project project1() {
        return new Project(201, "Spring Project");
    }

    @Bean
    public Project project2() {
        return new Project(202, "AI Project");
    }

    @Bean
    public Student student() {

        Project[] projects = { project1(), project2() };

        return new Student(1, "Raja", projects);
    }
}