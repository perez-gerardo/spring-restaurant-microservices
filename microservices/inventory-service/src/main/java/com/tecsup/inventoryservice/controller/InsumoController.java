package com.tecsup.inventoryservice.controller;

import com.tecsup.inventoryservice.model.Insumo;
import com.tecsup.inventoryservice.service.InsumoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/inventory")
@CrossOrigin(origins = "http://localhost:4321", allowCredentials = "true")
public class InsumoController {
    
    @Autowired
    private InsumoService insumoService;
    
    /**
     * Obtener todos los insumos
     */
    @GetMapping("/insumos")
    public ResponseEntity<List<Insumo>> getAllInsumos() {
        List<Insumo> insumos = insumoService.findAll();
        return ResponseEntity.ok(insumos);
    }
    
    /**
     * Obtener un insumo por ID
     */
    @GetMapping("/insumos/{id}")
    public ResponseEntity<Insumo> getInsumoById(@PathVariable Long id) {
        return insumoService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * Obtener insumos con stock bajo
     */
    @GetMapping("/insumos/stock-bajo")
    public ResponseEntity<List<Insumo>> getInsumosStockBajo() {
        List<Insumo> insumos = insumoService.findInsumosConStockBajo();
        return ResponseEntity.ok(insumos);
    }
    
    /**
     * Buscar insumos por nombre
     */
    @GetMapping("/insumos/buscar")
    public ResponseEntity<List<Insumo>> buscarInsumos(@RequestParam String nombre) {
        List<Insumo> insumos = insumoService.buscarPorNombre(nombre);
        return ResponseEntity.ok(insumos);
    }
    
    /**
     * Obtener insumos por estado
     */
    @GetMapping("/insumos/estado/{estado}")
    public ResponseEntity<List<Insumo>> getInsumosByEstado(@PathVariable String estado) {
        List<Insumo> insumos = insumoService.findByEstado(estado);
        return ResponseEntity.ok(insumos);
    }
    
    /**
     * Crear un nuevo insumo
     */
    @PostMapping("/insumos")
    public ResponseEntity<Insumo> createInsumo(@Valid @RequestBody Insumo insumo) {
        Insumo savedInsumo = insumoService.save(insumo);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedInsumo);
    }
    
    /**
     * Actualizar un insumo
     */
    @PutMapping("/insumos/{id}")
    public ResponseEntity<Insumo> updateInsumo(@PathVariable Long id, @Valid @RequestBody Insumo insumo) {
        try {
            Insumo updatedInsumo = insumoService.update(id, insumo);
            return ResponseEntity.ok(updatedInsumo);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Actualizar stock de un insumo
     */
    @PatchMapping("/insumos/{id}/stock")
    public ResponseEntity<Insumo> actualizarStock(
            @PathVariable Long id, 
            @RequestBody Map<String, Integer> request) {
        try {
            Integer cantidad = request.get("cantidad");
            if (cantidad == null) {
                return ResponseEntity.badRequest().build();
            }
            Insumo insumo = insumoService.actualizarStock(id, cantidad);
            return ResponseEntity.ok(insumo);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    /**
     * Eliminar un insumo
     */
    @DeleteMapping("/insumos/{id}")
    public ResponseEntity<Void> deleteInsumo(@PathVariable Long id) {
        try {
            insumoService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Endpoint de salud del microservicio
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP", "service", "inventory-service"));
    }
}

