package com.examenspring.danielm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examenspring.danielm.modal.VidaLaboral;
import com.examenspring.danielm.modal.enums.Tipo_Contrato;


@Repository
public interface IVidaLaboralRepository extends JpaRepository<VidaLaboral, Long> {
    public List<VidaLaboral> findById();
    List<VidaLaboral> findByTipoContrato(Tipo_Contrato tipo_contrato);
    List<VidaLaboral> findByPersona_id(String persona_id);

    // Búsqueda 2: Encontrar registros de Vida_Laboral por su tipo_contrato. 
    @Query("SELECT v FROM Vida_Laboral v WHERE v.tipo_contrato = :tipoContrato")    
    public VidaLaboral findByTipoContrato(@Param("tipoContrato") String tipoContrato);
}
