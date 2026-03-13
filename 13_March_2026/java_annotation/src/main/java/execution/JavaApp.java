package execution;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import configuration.JavaConfiguration;
import entity.Product;

public class JavaApp {

    public static void execution() {

        ConfigurableApplicationContext context =
                new AnnotationConfigApplicationContext(JavaConfiguration.class);

        Product product = context.getBean(Product.class);

        System.out.println(product);

        context.close();

    }

}