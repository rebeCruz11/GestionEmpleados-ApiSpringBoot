package com.example.lab1P3_2022CP602_2022HZ651.interfaces;

import com.example.lab1P3_2022CP602_2022HZ651.modelo.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface IEmpleadoRepository extends JpaRepository<Empleado, Long> {
    List<Empleado> findByPuesto(String puesto);
    List<Empleado> findByEstado(String estado);
    List<Empleado> findBySalarioGreaterThan(Double salario);
    List<Empleado> findBySalarioLessThan(Double salario);
    boolean existsByCorreo(String correo);
    boolean existsByDui(String dui);
    List<Empleado> findByNombreContainingIgnoreCaseOrApellidoContainingIgnoreCaseOrDuiContainingIgnoreCase(
            String nombre, String apellido, String dui);

}
