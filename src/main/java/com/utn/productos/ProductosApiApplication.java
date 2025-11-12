package com.utn.productos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación Spring Boot.
 * YA NO implementa CommandLineRunner porque ahora es una API REST.
 */
@SpringBootApplication
public class ProductosApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductosApiApplication.class, args);
        System.out.println("""
                
                ╔═══════════════════════════════════════════════════════════╗
                ║                                                           ║
                ║   🚀 API REST DE PRODUCTOS INICIADA EXITOSAMENTE 🚀      ║
                ║                                                           ║
                ║   📚 Swagger UI:                                         ║
                ║      http://localhost:8080/swagger-ui.html               ║
                ║                                                           ║
                ║   🗄️  Consola H2:                                        ║
                ║      http://localhost:8080/h2-console                    ║
                ║      JDBC URL: jdbc:h2:mem:productosdb                   ║
                ║      User: sa                                            ║
                ║      Password: (dejar vacío)                             ║
                ║                                                           ║
                ╚═══════════════════════════════════════════════════════════╝
                """);
    }
}
