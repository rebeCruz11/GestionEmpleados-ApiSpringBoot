package com.example.lab1P3_2022CP602_2022HZ651.controlador;

import com.example.lab1P3_2022CP602_2022HZ651.modelo.Empleado;
import com.example.lab1P3_2022CP602_2022HZ651.services.EmpleadoService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/empleados")
@CrossOrigin("*")
public class EmpleadoController {

    private final EmpleadoService service;

    public EmpleadoController(EmpleadoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Empleado> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody Empleado empleado, BindingResult result) {
        if (result.hasErrors()) {
            String errores = result.getAllErrors()
                    .stream()
                    .map(e -> e.getDefaultMessage())
                    .reduce((m1, m2) -> m1 + "; " + m2)
                    .orElse("Error de validación");
            return ResponseEntity.badRequest().body(errores);
        }

        try {
            Empleado nuevo = service.guardar(empleado);
            return ResponseEntity.ok(nuevo);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @GetMapping("/{id}")
    public Empleado obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody Empleado empleado, BindingResult result) {
        if (result.hasErrors()) {
            String errores = result.getAllErrors()
                    .stream()
                    .map(e -> e.getDefaultMessage())
                    .reduce((m1, m2) -> m1 + "; " + m2)
                    .orElse("Error de validación");
            return ResponseEntity.badRequest().body(errores);
        }

        Empleado existente = service.obtenerPorId(id);
        if (existente == null) {
            return ResponseEntity.notFound().build();
        }

        // 🔹 Importante: actualizar campo por campo
        existente.setNombre(empleado.getNombre());
        existente.setApellido(empleado.getApellido());
        existente.setDui(empleado.getDui());
        existente.setTelefono(empleado.getTelefono());
        existente.setCorreo(empleado.getCorreo());
        existente.setDireccion(empleado.getDireccion());
        existente.setFechaContratacion(empleado.getFechaContratacion());
        existente.setPuesto(empleado.getPuesto());
        existente.setSalario(empleado.getSalario());
        existente.setEstado(empleado.getEstado());

        try {
            Empleado actualizado = service.guardarExistente(existente);
            return ResponseEntity.ok(actualizado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    // Filtros
    @GetMapping("/puesto/{puesto}")
    public List<Empleado> filtrarPorPuesto(@PathVariable String puesto) {
        return service.filtrarPorPuesto(puesto);
    }

    @GetMapping("/estado/{estado}")
    public List<Empleado> filtrarPorEstado(@PathVariable String estado) {
        return service.filtrarPorEstado(estado);
    }

    @GetMapping("/salario/mayor/{monto}")
    public List<Empleado> filtrarPorSalarioMayor(@PathVariable Double monto) {
        return service.filtrarPorSalarioMayor(monto);
    }

    @GetMapping("/salario/menor/{monto}")
    public List<Empleado> filtrarPorSalarioMenor(@PathVariable Double monto) {
        return service.filtrarPorSalarioMenor(monto);
    }
    @GetMapping("/buscar")
    public List<Empleado> buscar(@RequestParam("q") String termino) {
        return service.buscarPorTermino(termino);
    }
}
