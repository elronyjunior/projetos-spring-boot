package com.elronyjunior.commander.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity @Getter @Setter
public class Carta {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)    
private Long Id;

@Column(nullable = false, unique=true)
private String Nome;
private String Custo;
private String Cores;
private Boolean Legendary;
private Boolean Basic;
private String tipo;

}
