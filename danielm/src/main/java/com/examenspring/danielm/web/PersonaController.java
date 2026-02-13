package com.examenspring.danielm.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/persona")
public class PersonaController {


    @GetMapping("/{dni}")
    public String findByDni(@PathVariable String dni) {
        return "Found persona with dni: " + dni;
    }
    

    
   
}
