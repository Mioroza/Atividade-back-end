package com.example.tarefas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TarefasApplication {
    public static void main(String[] args) {
        SpringApplication.run(TarefasApplication.class, args);
        System.out.println("API de Tarefas está rodando na porta 8080!");
        System.out.println("URL: http://localhost:8080/api/tarefas");
    }
}

