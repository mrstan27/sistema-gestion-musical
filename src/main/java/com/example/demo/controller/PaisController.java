package com.example.demo.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.demo.entity.Pais;
import com.example.demo.service.PaisService;

@Controller
@RequestMapping("/pais")
public class PaisController {

    @Autowired
    private PaisService service;

    @GetMapping("/listado")
    public String listar(Map map) {
        map.put("bPaises", service.findAll());
        return "Pais/Listado";
    }

    @GetMapping("/registrar")
    public String registrar(Model model) {
        model.addAttribute("pais", new Pais());
        return "Pais/Registrar";
    }

    @PostMapping("/registrar")
    public String guardar(Pais pais) {
        service.insert(pais);
        return "redirect:/pais/listado";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("pais", service.findById(id));
        return "Pais/Editar";
    }

    @PostMapping("/editar/{id}")
    public String actualizar(Pais pais) {
        service.update(pais);
        return "redirect:/pais/listado";
    }

    @GetMapping("/borrar/{id}")
    public String borrar(@PathVariable Integer id, Model model) {
        model.addAttribute("pais", service.findById(id));
        return "Pais/Borrar";
    }

    @PostMapping("/borrar/{id}")
    public String eliminar(Pais pais) {
        service.delete(pais.getPais_id());
        return "redirect:/pais/listado";
    }
}