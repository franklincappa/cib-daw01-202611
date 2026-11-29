package pe.edu.demo.clientes.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// CORS: permite que el front Angular (localhost:4200) llame a la API (localhost:8080).
// Sin esto, el navegador bloquea las peticiones por venir de otro origen.
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Value("${app.cors.origen}")
    private String origenPermitido;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins(origenPermitido)
                .allowedMethods("GET", "POST", "PUT", "DELETE");
    }
}
