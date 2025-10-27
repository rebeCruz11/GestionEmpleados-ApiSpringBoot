package com.example.lab1P3_2022CP602_2022HZ651.services;


import com.example.lab1P3_2022CP602_2022HZ651.interfaces.IEmpleadoRepository;
import com.example.lab1P3_2022CP602_2022HZ651.modelo.Empleado;
import com.example.lab1P3_2022CP602_2022HZ651.services.EstadisticasService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class EstadisticasServiceImpl implements EstadisticasService {

    private final IEmpleadoRepository empleadoRepo;

    public EstadisticasServiceImpl(IEmpleadoRepository empleadoRepo) {
        this.empleadoRepo = empleadoRepo;
    }

    @Override
    public Map<String, Object> obtenerEstadisticas() {
        List<Empleado> empleados = empleadoRepo.findAll();
        Map<String, Object> stats = new HashMap<>();

        if (empleados.isEmpty()) {
            stats.put("mensaje", "No hay empleados registrados");
            return stats;
        }

        // Cantidad total de empleados
        long totalEmpleados = empleados.size();

        // Empleados por puesto
        Map<String, Long> empleadosPorPuesto = empleados.stream()
                .collect(Collectors.groupingBy(Empleado::getPuesto, Collectors.counting()));

        // Activos e inactivos
        long activos = empleados.stream().filter(e -> e.getEstado().equalsIgnoreCase("Activo")).count();
        long inactivos = totalEmpleados - activos;

        // Promedio de salario
        double promedioSalario = empleados.stream()
                .mapToDouble(Empleado::getSalario)
                .average()
                .orElse(0.0);

        // Antigüedad promedio (en años)
        double antiguedadPromedio = empleados.stream()
                .mapToLong(e -> ChronoUnit.YEARS.between(e.getFechaContratacion(), LocalDate.now()))
                .average()
                .orElse(0.0);

        // Agregar todo al mapa
        stats.put("totalEmpleados", totalEmpleados);
        stats.put("empleadosPorPuesto", empleadosPorPuesto);
        stats.put("empleadosActivos", activos);
        stats.put("empleadosInactivos", inactivos);
        stats.put("promedioSalario", promedioSalario);
        stats.put("antiguedadPromedio", antiguedadPromedio);

        return stats;
    }
}

