package com.mycompany.imperiumcross.controller;

import com.mycompany.imperiumcross.model.Horario;
import com.mycompany.imperiumcross.repository.HorarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/horario")
public class HorarioController {

    @Autowired
    private HorarioRepository horarioRepository;

    @GetMapping
    public List<Map<String, Object>> listarHorarios() {
        return horarioRepository.findAll().stream().map(h -> {
            Map<String, Object> map = new HashMap<>();

            map.put("idHorario", h.getIdHorario());

            map.put("diaSemana", h.getDiaSemana());

            map.put("horaIngreso", h.getHoraIngreso() != null ? h.getHoraIngreso().toString() : null);
            map.put("horaSalida", h.getHoraSalida() != null ? h.getHoraSalida().toString() : null);

            map.put("estado", Boolean.TRUE.equals(h.getEstado()));

            String nombreEmpleado = null;
            if (h.getEmpleado() != null && h.getEmpleado().getPersona() != null) {
                var persona = h.getEmpleado().getPersona();
                nombreEmpleado = persona.getNombre() + " "
                        + persona.getApellidoP() + " "
                        + persona.getApellidoM();
            }

            map.put("nombreEmpleado", nombreEmpleado);

            return map;
        }).collect(Collectors.toList());
    }

}
