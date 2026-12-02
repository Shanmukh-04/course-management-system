package springboot_rest_mysql_app.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI courseManagementAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Course Management REST API")
                        .description("REST API for managing courses using Spring Boot and MySQL")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Course Management API")
                                .email("support@example.com")));
    }
}