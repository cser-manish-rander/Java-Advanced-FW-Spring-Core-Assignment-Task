package com.capgemini.software_development_testing.java_advanced.framework_spring.core.execution;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.capgemini.software_development_testing.java_advanced.framework_spring.core.entity.Student;

public class JavaApp {

    public static void execution() {

        ConfigurableApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        Student student = context.getBean("student", Student.class);

        System.out.println(student);

        context.close();
    }
}