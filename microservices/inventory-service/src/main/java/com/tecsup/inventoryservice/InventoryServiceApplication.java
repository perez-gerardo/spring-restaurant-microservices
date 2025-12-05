package com.tecsup.inventoryservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Inventory Service - Microservicio de Gestión de Inventario
 * 
 * Este microservicio maneja toda la lógica relacionada con:
 * - Gestión de insumos (CRUD)
 * - Control de stock
 * - Alertas de stock bajo
 * - Reportes de inventario
 * 
 * Puerto: 8083
 */
@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
@EntityScan(basePackages = "com.tecsup.inventoryservice.model")
@EnableJpaRepositories(basePackages = "com.tecsup.inventoryservice.repository")
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }
}
