package com.example.lab1P3_2022CP602_2022HZ651.services;

import com.example.lab1P3_2022CP602_2022HZ651.modelo.Empleado;

import java.util.List;

public interface EmpleadoService {
    List<Empleado> listarTodos();
    Empleado guardar(Empleado empleado);
    Empleado obtenerPorId(Long id);
    void eliminar(Long id);
    Empleado guardarExistente(Empleado empleado);



    List<Empleado> filtrarPorPuesto(String puesto);
    List<Empleado> filtrarPorEstado(String estado);
    List<Empleado> filtrarPorSalarioMayor(Double salario);
    List<Empleado> filtrarPorSalarioMenor(Double salario);
    List<Empleado> buscarPorTermino(String termino);

}
