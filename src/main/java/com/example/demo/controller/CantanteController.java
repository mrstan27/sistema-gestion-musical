package com.example.demo.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.entity.Cantante;
import com.example.demo.service.CantanteService;
import com.example.demo.service.CasaDiscoService;
import com.example.demo.service.PaisService;

@Controller
@RequestMapping("/cantante")
public class CantanteController {

    @Autowired
    private CantanteService cantanteService;
    
    @Autowired
    private PaisService paisService;
    
    @Autowired
    private CasaDiscoService casaDiscoService;

    @GetMapping("/listado")
    public String listar_GET(Map map) {
        map.put("bCantantes", cantanteService.findAll());
        return "Cantante/Listado";
    }

    @GetMapping("/registrar")
    public String registrar_GET(Model model) {
        model.addAttribute("cantante", new Cantante());
        // Llenamos los combos
        model.addAttribute("bPaises", paisService.findAll());
        model.addAttribute("bCasas", casaDiscoService.findAll());
        return "Cantante/Registrar";
    }

    @PostMapping("/registrar")
    public String registrar_POST(Cantante cantante) {
        cantanteService.insert(cantante);
        return "redirect:/cantante/listado";
    }
}