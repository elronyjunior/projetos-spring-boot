package com.elronyjunior.commander.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.elronyjunior.commander.repository.CartaRepository;
import  com.elronyjunior.commander.domain.Carta;

@Service
public class CartaService {
    private final CartaRepository cartaRepository;

    public CartaService(CartaRepository cartaRepository){
        this.cartaRepository = cartaRepository;
    }

    public List<Carta>
    ListarTodas(){
        return
        cartaRepository.findAll();
    }

    public Carta buscarPorId(Long Id){
        return cartaRepository.findById(Id).orElseThrow(() -> new RuntimeException("Carta não encontrada"));
    }
}
