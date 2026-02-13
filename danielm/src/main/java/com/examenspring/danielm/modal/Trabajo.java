package com.examenspring.danielm.modal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "trabajo")
public class Trabajo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

     @Column(name = "nombre")
    private String nombre_puesto;

     @Column(name = "sector")
    private String sector;

     public Trabajo() {
     }

     public Trabajo(Long id, String nombre_puesto, String sector) {
        this.id = id;
        this.nombre_puesto = nombre_puesto;
        this.sector = sector;
     }

     public Long getId() {
        return id;
    }

     public void setId(Long id) {
         this.id = id;
     }

     public String getNombre_puesto() {
         return nombre_puesto;
     }

     public void setNombre_puesto(String nombre_puesto) {
         this.nombre_puesto = nombre_puesto;
     }

     public String getSector() {
         return sector;
     }

     public void setSector(String sector) {
         this.sector = sector;
     }

     @Override
     public String toString() {
        return "Trabajo [id=" + id + ", nombre_puesto=" + nombre_puesto + ", sector=" + sector + "]";
     }

    
}
