package configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import entity.Product;

@Configuration
public class JavaConfiguration {

    @Bean
    public Product product() {

        return new Product();

    }

}