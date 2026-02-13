package com.examenspring.danielm.modal.vo;

import jakarta.persistence.Embeddable;

@Embeddable
public final class DniVO{


private Long numero;

private String letra;

public DniVO() {
}
public DniVO(Long numero, String letra) {
    this.numero = numero;
    this.letra = letra;
}

public Long getNumero() {
    return numero;
}
public void setNumero(Long numero) {
    this.numero = numero;
}
public String getLetra() {
    return letra;
}
public void setLetra(String letra) {
    this.letra = letra;
}
@Override
public String toString() {
    return "DniVO [numero=" + numero + ", letra=" + letra + "]";
}



    
}
