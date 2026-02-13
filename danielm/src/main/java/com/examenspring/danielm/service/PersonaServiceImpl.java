package com.examenspring.danielm.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.examenspring.danielm.modal.Persona;
import com.examenspring.danielm.repository.IPersonaRepository;



@Service
public class PersonaServiceImpl extends IPersonaService {

    @Autowired
    private IPersonaRepository personaRepository;

    @Transactional(readOnly = true)
    public List<Persona> findAll() {
        return personaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Persona> findById(Long id) {
        return personaRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Persona> findByDni(String dni) {
        return personaRepository.findByDni(dni);
    }


    

}