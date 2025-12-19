package com.example.demo.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.demo.entity.CasaDisco;
import com.example.demo.service.CasaDiscoService;

@Controller
@RequestMapping("/casadisco")
public class CasaDiscoController {

    @Autowired
    private CasaDiscoService service;

    @GetMapping("/listado")
    public String listar(Map map) {
        map.put("bCasas", service.findAll());
        return "CasaDisco/Listado";
    }

    @GetMapping("/registrar")
    public String registrar(Model model) {
        model.addAttribute("casaDisco", new CasaDisco());
        return "CasaDisco/Registrar";
    }

    @PostMapping("/registrar")
    public String guardar(CasaDisco casaDisco) {
        service.insert(casaDisco);
        return "redirect:/casadisco/listado";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("casaDisco", service.findById(id));
        return "CasaDisco/Editar";
    }

    @PostMapping("/editar/{id}")
    public String actualizar(CasaDisco casaDisco) {
        service.update(casaDisco);
        return "redirect:/casadisco/listado";
    }

    @GetMapping("/borrar/{id}")
    public String borrar(@PathVariable Integer id, Model model) {
        model.addAttribute("casaDisco", service.findById(id));
        return "CasaDisco/Borrar";
    }

    @PostMapping("/borrar/{id}")
    public String eliminar(CasaDisco casaDisco) {
        service.delete(casaDisco.getCasa_id());
        return "redirect:/casadisco/listado";
    }
}