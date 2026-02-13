package com.examenspring.danielm.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examenspring.danielm.modal.Persona;

@Repository
public interface IPersonaRepository extends JpaRepository<Persona, Long> {
    
public List<Persona> findByDni(String dni);

    Optional<Persona> findById(Long id);



}
