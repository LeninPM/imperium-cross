package com.mycompany.imperiumcross.controller;

import com.mycompany.imperiumcross.model.HorarioMembresia;
import com.mycompany.imperiumcross.service.HorarioMembresiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/horarios")
public class HorarioMembresiaAdminController {

    @Autowired
    private HorarioMembresiaService service;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("horarios", service.listarTodos());
        return "admin/horarios";
    }

    @GetMapping("/nuevo")
    public String nuevoForm(Model model) {
        model.addAttribute("horario", new HorarioMembresia());
        return "admin/formHorario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute HorarioMembresia horario) {
        service.guardar(horario);
        return "redirect:/admin/horarios";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("horario", service.buscarPorId(id).orElse(null));
        return "admin/formHorario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return "redirect:/admin/horarios";
    }
}
