package com.example.shlyapa_jpa;

import com.example.shlyapa_jpa.service.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ShlyapaJpaApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShlyapaJpaApplication.class, args);

        UserService userService = context.getBean(UserService.class);

        userService.demonstrateCRUD();

        context.close();
    }
}