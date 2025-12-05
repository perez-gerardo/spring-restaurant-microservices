package com.tecsup.inventoryservice.repository;

import com.tecsup.inventoryservice.model.Insumo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InsumoRepository extends JpaRepository<Insumo, Long> {
    
    /**
     * Busca insumos que tienen stock por debajo del mínimo
     */
    @Query("SELECT i FROM Insumo i WHERE i.stock <= i.stockMinimo AND i.estado = 'activo'")
    List<Insumo> findInsumosConStockBajo();
    
    /**
     * Busca insumos por estado
     */
    List<Insumo> findByEstado(String estado);
    
    /**
     * Busca insumos por nombre (búsqueda parcial)
     */
    List<Insumo> findByNombreContainingIgnoreCase(String nombre);
}

