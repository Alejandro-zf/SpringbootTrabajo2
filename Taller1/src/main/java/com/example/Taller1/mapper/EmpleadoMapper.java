package com.example.Taller1.mapper;

import java.util.List;

import com.example.Taller1.dto.EmpleadoDto;
import com.example.Taller1.models.Empleados;

public interface EmpleadoMapper {

    Empleados toEmpleados(EmpleadoDto empleadoDto);
    
    EmpleadoDto toEmpleadoDto (Empleados empleados);

    List <EmpleadoDto> toEmpleadoList(List<Empleados>empleados);
}
//or