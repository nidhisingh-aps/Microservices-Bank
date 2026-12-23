package com.banking.loans;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(
        info = @Info(
                title = "LOANS MICROSERVICE REST API DOCUMENTATION",
                description = "Loans Microservice REST API Documentation",
                version = "v1",
                contact = @Contact(
                        name = "Nidhi Singh",
                        email = "nidhi.202001@gmail.com",
                        url = "https://github.com/nidhisingh-aps"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://github.com/nidhisingh-aps"
                )
        ),
        externalDocs = @ExternalDocumentation(
                description = "Loans Microservice REST API Documentation",
                url = "https://github.com/nidhisingh-aps"
        )
)
public class LoansApplication {

    public static void main(String[] args) {
        SpringApplication.run(LoansApplication.class, args);
        System.out.println("Loans Application Started Successfully...Port 8090");
    }
}
