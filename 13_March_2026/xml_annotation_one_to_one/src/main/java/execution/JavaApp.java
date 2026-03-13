package execution;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import entity.Student;
import entity.Project;

public class JavaApp {

    public static void execution() {

        String xmlConfigurationFile = "applicationContext.xml";

        ConfigurableApplicationContext context =
                new ClassPathXmlApplicationContext(xmlConfigurationFile);

        Student student = context.getBean(Student.class);

        System.out.println(student);

        Project project = student.getProject();

        System.out.println(project);

        context.close();
    }
}