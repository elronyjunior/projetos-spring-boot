package com.elronyjunior.commander.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity @Getter @Setter
public class CartaDeck {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
 private long Id;   
 @ManyToOne @JoinColumn(name="deck_id")
 private Deck deck_id;
 @ManyToOne @JoinColumn(name="carta_id")
 private Carta carta_id;
 private int quantidade;
}
