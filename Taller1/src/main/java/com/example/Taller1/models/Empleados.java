package com.example.Taller1.models;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Empleados {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Byte id;
    @Column(nullable = false,length = 50)
    private String nom; 
    @Column(nullable = false,length = 50)
    private String ape;
    @Column(length = 50)
    private String dr;
    private Long tel;

    @ManyToOne(optional = false)
    @JoinColumn(name = "cargoId", nullable=false, foreignKey = @ForeignKey(name="FK_empleado_car"))
    private Cargo cargo;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "empleado_proyecto",
        joinColumns=@JoinColumn(name="empleado_id"),
        inverseJoinColumns = @JoinColumn(name="proyecto_id"))
    private List <Proyecto> proyectos = new ArrayList<Proyecto>();       
    
}
