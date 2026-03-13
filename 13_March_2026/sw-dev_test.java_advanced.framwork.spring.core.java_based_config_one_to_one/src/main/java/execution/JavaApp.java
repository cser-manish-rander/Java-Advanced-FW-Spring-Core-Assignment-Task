package execution;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import configuration.Javaconfiguration;
import entity.Student;

public class JavaApp {

    public static void execution() {

        ConfigurableApplicationContext context =
                new AnnotationConfigApplicationContext(Javaconfiguration.class);

        Student student = context.getBean(Student.class);

        System.out.println(student);

        context.close();

    }

}