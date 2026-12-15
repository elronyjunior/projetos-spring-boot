package com.elronyjunior.commander.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.elronyjunior.commander.domain.Carta;

public interface CartaRepository extends JpaRepository<Carta,Long>{

    
} 
