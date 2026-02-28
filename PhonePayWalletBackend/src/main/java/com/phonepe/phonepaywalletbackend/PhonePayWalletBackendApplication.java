package com.phonepe.phonepaywalletbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

//@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
@SpringBootApplication
@EntityScan("com.phonepe.phonepaywalletbackend.entity")
@EnableJpaRepositories("com.phonepe.phonepaywalletbackend.repository")
public class PhonePayWalletBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(PhonePayWalletBackendApplication.class, args);

        System.out.println("\n========================================");
        System.out.println("PhonePe Wallet Backend Started!");
        System.out.println("API Base URL: http://localhost:8080/api");
        System.out.println("Swagger UI: http://localhost:8080/swagger-ui.html");
        System.out.println("API Docs: http://localhost:8080/v3/api-docs");
        System.out.println("Database: NOT CONFIGURED (disabled for now)");
        System.out.println("========================================\n");
    }
}
