package com.proyectoreserva.reservacanchas.controller;

import com.proyectoreserva.reservacanchas.model.Cancha;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/canchas")
public class CanchaController {

    private List<Cancha> listaCanchas = new ArrayList<>();

    @GetMapping
    public List<Cancha> obtenerCanchas(){
        return listaCanchas;
    }

    @GetMapping("/{id}")
    public Cancha obtenerCanchaPorId(@PathVariable Long id){
        for (Cancha cancha : listaCanchas) {
            if (cancha.getId().equals(id)) {
                return cancha;
            }
        }
        return null;
    }

    @PostMapping
    public Cancha agregarCancha(@RequestBody Cancha cancha){
        listaCanchas.add(cancha);
        return cancha;
    }
}