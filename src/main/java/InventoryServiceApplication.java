package com.tecsup.inventoryservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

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
@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }
}

