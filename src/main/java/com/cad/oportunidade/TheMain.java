package com.cad.oportunidade;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories
public class TheMain{
    public static void main(String[] args) {
        SpringApplication.run(TheMain.class, args);
    }
}
