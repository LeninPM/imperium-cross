package com.mycompany.imperiumcross.controller;

import com.mycompany.imperiumcross.model.Membresia;
import com.mycompany.imperiumcross.service.MembresiaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class PlanesController {

    @Autowired
    private MembresiaService membresiaService;

    @GetMapping("/planes")
    public String mostrarPlanes(Model model) {

        List<Membresia> planes = membresiaService.listarTodos();
        model.addAttribute("planes", planes);

        return "user/planes";
    }
}
