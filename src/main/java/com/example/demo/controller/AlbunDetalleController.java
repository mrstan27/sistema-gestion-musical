package com.example.demo.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.demo.entity.Albun;
import com.example.demo.entity.AlbunDetalle;
import com.example.demo.service.AlbunDetalleService;
import com.example.demo.service.AlbunService;

@Controller
@RequestMapping("/detalle")
public class AlbunDetalleController {

    @Autowired private AlbunDetalleService detalleService;
    @Autowired private AlbunService albunService; // Necesario para saber de qué álbum estamos hablando

    @GetMapping("/listar/{idAlbun}")
    public String listar(@PathVariable Integer idAlbun, Map map, Model model) {
        Albun albun = albunService.findById(idAlbun);
        model.addAttribute("albun", albun); // Enviamos el objeto álbum para mostrar el título en la vista
        map.put("bDetalles", detalleService.listarPorAlbun(idAlbun));
        return "AlbunDetalle/Listado";
    }

    @GetMapping("/registrar/{idAlbun}")
    public String registrar(@PathVariable Integer idAlbun, Model model) {
        Albun albun = albunService.findById(idAlbun);
        
        // Preparamos el detalle asignándole ya el álbum padre
        AlbunDetalle detalle = new AlbunDetalle();
        detalle.setAlbun(albun);
        
        model.addAttribute("albunDetalle", detalle);
        return "AlbunDetalle/Registrar";
    }

    @PostMapping("/guardar")
    public String guardar(AlbunDetalle albunDetalle) {
        detalleService.insert(albunDetalle);
        // Redirigimos nuevamente a la lista de canciones de ese álbum
        return "redirect:/detalle/listar/" + albunDetalle.getAlbun().getAlbun_id();
    }
    
    @GetMapping("/borrar/{idDetalle}")
    public String borrar(@PathVariable Integer idDetalle) {
        // Nota: Para redirigir correctamente necesitaríamos buscar primero el detalle
        // y sacar el ID del álbum, pero por simplicidad redirigimos al listado general de álbumes
        // o podrías implementar la búsqueda previa.
        detalleService.delete(idDetalle);
        return "redirect:/albun/listado"; 
    }
}