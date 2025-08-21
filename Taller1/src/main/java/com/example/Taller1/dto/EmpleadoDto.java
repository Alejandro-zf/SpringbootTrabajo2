package com.example.Taller1.dto;

import java.util.List;

import com.example.Taller1.models.Proyecto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EmpleadoDto {

    private byte id_emple;
    private String nom_emple;
    private String ape_emple;
    private String direcc;
    private Long tel;
    private List <Proyecto> proyectos; 
}
