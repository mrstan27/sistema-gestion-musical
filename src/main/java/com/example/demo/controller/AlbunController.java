package com.example.demo.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Albun;
import com.example.demo.service.AlbunService;
import com.example.demo.service.CantanteService;
import com.example.demo.service.GeneroService;
import com.example.demo.service.PaisService;

@Controller
@RequestMapping("/albun")
public class AlbunController {

    @Autowired private AlbunService albunService;
    @Autowired private GeneroService generoService;
    @Autowired private CantanteService cantanteService; // NUEVO
    @Autowired private PaisService paisService;         // NUEVO

    @GetMapping("/listado")
    public String listar_GET(Map map) {
        map.put("bAlbunes", albunService.findAll());
        return "Albun/Listado";
    }

    @GetMapping("/registrar")
    public String registrar_GET(Model model) {
        model.addAttribute("albun", new Albun());
        // Enviamos las listas correctas
        model.addAttribute("listaGeneros", generoService.findAll());
        model.addAttribute("listaCantantes", cantanteService.findAll());
        model.addAttribute("listaPaises", paisService.findAll());
        return "Albun/Registrar";
    }

    @PostMapping("/registrar")
    public String registrar_POST(Albun albun) {
        albunService.insert(albun);
        return "redirect:/albun/listado";
    }
    
    @GetMapping("/editar/{id}")
    public String editar_GET(@PathVariable Integer id, Model model) {
        model.addAttribute("albun", albunService.findById(id));
        // Estas listas son obligatorias para que los combos funcionen
        model.addAttribute("listaGeneros", generoService.findAll());
        model.addAttribute("listaCantantes", cantanteService.findAll());
        model.addAttribute("listaPaises", paisService.findAll());
        return "Albun/Editar";
    }

    @PostMapping("/editar/{id}")
    public String editar_POST(Albun albun) {
        albunService.update(albun);
        return "redirect:/albun/listado";
    }
}