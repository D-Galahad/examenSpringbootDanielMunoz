package com.examenspring.danielm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examenspring.danielm.modal.Trabajo;

@Repository
public interface ITrabajoRepository extends JpaRepository<Trabajo, Long> {
    
    // Búsqueda 3: Encontrar registros de Trabajo por su tipo_contrato.
    
    
}
