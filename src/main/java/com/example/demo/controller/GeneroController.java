package com.example.demo.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.demo.entity.Genero;
import com.example.demo.service.GeneroService;

@Controller
@RequestMapping("/genero")
public class GeneroController {

    @Autowired
    private GeneroService service;

    @GetMapping("/listado")
    public String listar(Map map) {
        map.put("bGeneros", service.findAll());
        return "Genero/Listado";
    }

    @GetMapping("/registrar")
    public String registrar(Model model) {
        model.addAttribute("genero", new Genero());
        return "Genero/Registrar";
    }

    @PostMapping("/registrar")
    public String guardar(Genero genero) {
        service.insert(genero);
        return "redirect:/genero/listado";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("genero", service.findById(id));
        return "Genero/Editar";
    }

    @PostMapping("/editar/{id}")
    public String actualizar(Genero genero) {
        service.update(genero);
        return "redirect:/genero/listado";
    }

    @GetMapping("/borrar/{id}")
    public String borrar(@PathVariable Integer id, Model model) {
        model.addAttribute("genero", service.findById(id));
        return "Genero/Borrar";
    }

    @PostMapping("/borrar/{id}")
    public String eliminar(Genero genero) {
        service.delete(genero.getGenero_id());
        return "redirect:/genero/listado";
    }
}