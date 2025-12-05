package com.tecsup.inventoryservice.service;

import com.tecsup.inventoryservice.model.Insumo;
import com.tecsup.inventoryservice.repository.InsumoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class InsumoService {
    
    @Autowired
    private InsumoRepository insumoRepository;
    
    public List<Insumo> findAll() {
        return insumoRepository.findAll();
    }
    
    public Optional<Insumo> findById(Long id) {
        return insumoRepository.findById(id);
    }
    
    public Insumo save(Insumo insumo) {
        return insumoRepository.save(insumo);
    }
    
    public Insumo update(Long id, Insumo insumoActualizado) {
        Insumo insumo = insumoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Insumo no encontrado con id: " + id));
        
        insumo.setNombre(insumoActualizado.getNombre());
        insumo.setUnidadMedida(insumoActualizado.getUnidadMedida());
        insumo.setStock(insumoActualizado.getStock());
        insumo.setStockMinimo(insumoActualizado.getStockMinimo());
        insumo.setPrecioCompra(insumoActualizado.getPrecioCompra());
        insumo.setEstado(insumoActualizado.getEstado());
        
        return insumoRepository.save(insumo);
    }
    
    public void deleteById(Long id) {
        if (!insumoRepository.existsById(id)) {
            throw new RuntimeException("Insumo no encontrado con id: " + id);
        }
        insumoRepository.deleteById(id);
    }
    
    public List<Insumo> findInsumosConStockBajo() {
        return insumoRepository.findInsumosConStockBajo();
    }
    
    public List<Insumo> findByEstado(String estado) {
        return insumoRepository.findByEstado(estado);
    }
    
    public List<Insumo> buscarPorNombre(String nombre) {
        return insumoRepository.findByNombreContainingIgnoreCase(nombre);
    }
    
    /**
     * Actualiza el stock de un insumo
     */
    public Insumo actualizarStock(Long id, Integer cantidad) {
        Insumo insumo = insumoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Insumo no encontrado con id: " + id));
        
        int nuevoStock = insumo.getStock() + cantidad;
        if (nuevoStock < 0) {
            throw new RuntimeException("No se puede reducir el stock por debajo de 0");
        }
        
        insumo.setStock(nuevoStock);
        return insumoRepository.save(insumo);
    }
}

