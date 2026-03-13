package configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import entity.Project;
import entity.Student;

@Configuration
public class Javaconfiguration {

    @Bean
    public Project project1() {
        return new Project(101,"Spring Project");
    }

    @Bean
    public Project project2() {
        return new Project(102,"AI Project");
    }

    @Bean
    public Student student1() {
        Project[] p = {project1(),project2()};
        return new Student(1,"Raja",p);
    }

    @Bean
    public Student student2() {
        Project[] p = {project1()};
        return new Student(2,"Aman",p);
    }

}