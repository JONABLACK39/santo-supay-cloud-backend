package com.santosupay.cloud;

import java.util.List;
import java.util.Map;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
@RequestMapping("/api")
public class SantoSupayApplication {

    public static void main(String[] args) {
        SpringApplication.run(SantoSupayApplication.class, args);
    }

    @CrossOrigin(origins = "*")
    @GetMapping("/platos")
    public List> listarPlatos() {
        return List.of(
                Map.of("id", 1, "nombre", "Puka Picante Ayacuchano", "precio", 25.00),
                Map.of("id", 2, "nombre", "Mondongo Ayacuchano", "precio", 22.00)
        );
    }
}