package com.example.lab1P3_2022CP602_2022HZ651.services;

import com.example.lab1P3_2022CP602_2022HZ651.interfaces.IEmpleadoRepository;
import com.example.lab1P3_2022CP602_2022HZ651.modelo.Empleado;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.util.List;
@Service
public class EmpleadoServiceImpl implements EmpleadoService {
     private final IEmpleadoRepository empleadoRepo;

     public EmpleadoServiceImpl(IEmpleadoRepository empleadoRepo) {
         this.empleadoRepo = empleadoRepo;
     }

    @Override
    public List<Empleado> listarTodos() {
        return empleadoRepo.findAll();
    }

    @Override
    public Empleado guardar(Empleado empleado) {
        boolean correoExiste = empleadoRepo.existsByCorreo(empleado.getCorreo());
        boolean duiExiste = empleadoRepo.existsByDui(empleado.getDui());

        if (correoExiste) {
            throw new IllegalArgumentException("El correo ya está registrado");
        }

        if (duiExiste) {
            throw new IllegalArgumentException("El DUI ya está registrado");
        }
        if (empleado.getFechaContratacion() != null && empleado.getFechaContratacion().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de contratación no puede ser en el futuro");
        }

        return empleadoRepo.save(empleado);
    }

    @Override
    public Empleado obtenerPorId(Long id) {
         return empleadoRepo.findById(id).orElse(null);
     }
     @Override
    public void eliminar(Long id) {
         empleadoRepo.deleteById(id);
     }

    @Override
    public Empleado guardarExistente(Empleado empleado) {
        // Guarda sin validar correo o DUI, ya que es el mismo registro
        return empleadoRepo.save(empleado);
    }


    @Override
    public List<Empleado> filtrarPorPuesto(String puesto) {
        return empleadoRepo.findByPuesto(puesto);
    }

    @Override
    public List<Empleado> filtrarPorEstado(String estado) {
        return empleadoRepo.findByEstado(estado);
    }

    @Override
    public List<Empleado> filtrarPorSalarioMayor(Double salario) {
        return empleadoRepo.findBySalarioGreaterThan(salario);
    }

    @Override
    public List<Empleado> filtrarPorSalarioMenor(Double salario) {
        return empleadoRepo.findBySalarioLessThan(salario);
    }

    @Override
    public List<Empleado> buscarPorTermino(String termino) {
        return empleadoRepo.findByNombreContainingIgnoreCaseOrApellidoContainingIgnoreCaseOrDuiContainingIgnoreCase(
                termino, termino, termino);
    }

}
