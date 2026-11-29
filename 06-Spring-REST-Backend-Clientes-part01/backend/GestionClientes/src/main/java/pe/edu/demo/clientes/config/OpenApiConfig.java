package pe.edu.demo.clientes.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Datos generales que aparecen en la cabecera de Swagger UI
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI gestionClientesOpenApi() {
        return new OpenAPI().info(new Info()
                .title("API Gestión de Clientes")
                .version("3.0.0")
                .description("API REST del curso Desarrollo de Aplicaciones Web I: "
                        + "clientes, contactos y catálogos sobre SQL Server.")
                .contact(new Contact().name("Franklin Cappa Ticona")));
    }
}
