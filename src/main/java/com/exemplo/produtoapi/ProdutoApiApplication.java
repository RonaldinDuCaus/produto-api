package com.exemplo.produtoapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProdutoApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProdutoApiApplication.class, args);
        System.out.println("🚀 Sistema de Produtos rodando em: http://localhost:8080/api/produtos");
    }
}