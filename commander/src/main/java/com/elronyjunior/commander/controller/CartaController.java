package com.elronyjunior.commander.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elronyjunior.commander.service.CartaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import com.elronyjunior.commander.domain.Carta;


@RestController @RequestMapping("/cartas")
public class CartaController {
 
    private CartaService cartaService;
    
    public  CartaController(CartaService cartaService){
        this.cartaService = cartaService;
    }

    @GetMapping("/{id}")
    public Carta buscarPorId(@PathVariable Long Id){
        return cartaService.buscarPorId(Id);
    }
    @GetMapping("")
    public List<Carta> Cartas(){
        return cartaService.ListarTodas();
    }
}
