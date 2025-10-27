package com.example.lab1P3_2022CP602_2022HZ651.controlador;

import com.example.lab1P3_2022CP602_2022HZ651.services.EstadisticasService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/estadisticas")
@CrossOrigin("*")
public class EstadisticasController {

    private final EstadisticasService estadisticasService;

    public EstadisticasController(EstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }

    @GetMapping
    public Map<String, Object> obtenerEstadisticas() {
        return estadisticasService.obtenerEstadisticas();
    }
}
