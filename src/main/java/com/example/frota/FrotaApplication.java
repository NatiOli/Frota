package com.example.frota;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

// TOPICO 4: @EnableAsync habilita eventos assincronos
@SpringBootApplication
@EnableAsync
public class FrotaApplication {
    public static void main(String[] args) {
        SpringApplication.run(FrotaApplication.class, args);
    }
}
