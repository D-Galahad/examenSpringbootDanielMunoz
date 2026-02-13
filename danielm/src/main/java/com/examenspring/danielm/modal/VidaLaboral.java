package com.examenspring.danielm.modal;

import com.examenspring.danielm.modal.enums.Tipo_Contrato;

import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class VidaLaboral {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "persona_id", nullable = false)
    private String persona_id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trabajo_id", nullable = false)
    private Long trabajo_id;
    
    @Column(name = "anho_fiscal")
    private Long anho_fiscal;

    @Column(name = "tipo_contrato")
    private Tipo_Contrato tipo_contrato;

     @Column(name = "salario_bruto_anual")
    private Double salario_bruto_anual;

     public Long getId() {
         return id;
     }

     public void setId(Long id) {
         this.id = id;
     }

     public String getPersona_id() {
         return persona_id;
     }

     public void setPersona_id(String persona_id) {
         this.persona_id = persona_id;
     }

     public Long getTrabajo_id() {
         return trabajo_id;
     }

     public void setTrabajo_id(Long trabajo_id) {
         this.trabajo_id = trabajo_id;
     }

     public Long getAnho_fiscal() {
         return anho_fiscal;
     }

     public void setAnho_fiscal(Long anho_fiscal) {
         this.anho_fiscal = anho_fiscal;
     }

     public Tipo_Contrato getTipo_contrato() {
         return tipo_contrato;
     }

     public void setTipo_contrato(Tipo_Contrato tipo_contrato) {
         this.tipo_contrato = tipo_contrato;
     }

     public Double getSalario_bruto_anual() {
         return salario_bruto_anual;
     }

     public void setSalario_bruto_anual(Double salario_bruto_anual) {
         this.salario_bruto_anual = salario_bruto_anual;
     }

     public VidaLaboral() {
     }

     public VidaLaboral(Long id, String persona_id, Long trabajo_id, Long anho_fiscal, Tipo_Contrato tipo_contrato,
            Double salario_bruto_anual) {
        this.id = id;
        this.persona_id = persona_id;
        this.trabajo_id = trabajo_id;
        this.anho_fiscal = anho_fiscal;
        this.tipo_contrato = tipo_contrato;
        this.salario_bruto_anual = salario_bruto_anual;
     }

     @Override
     public String toString() {
        return "Vida_Laboral [id=" + id + ", persona_id=" + persona_id + ", trabajo_id=" + trabajo_id + ", anho_fiscal="
                + anho_fiscal + ", tipo_contrato=" + tipo_contrato + ", salario_bruto_anual=" + salario_bruto_anual
                + "]";
     }

    



    
}
