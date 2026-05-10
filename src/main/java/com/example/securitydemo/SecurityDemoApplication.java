package com.example.securitydemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SecurityDemoApplication {

    public static void main(String[] args) {

        SpringApplication.run(SecurityDemoApplication.class, args);
        System.out.println("\nSecurityDemoApplication started\nGo to http://localhost:8080/api\nYou can also use postman for other operations\n");
    }

}
