package com.Auto_Part.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "vendedor")
// lombok crea los constuctores y getter y setter para ahorar lines de codigo
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Vendedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre_tienda;
    private String descripcion;
    private double reputacion;
    private LocalDate fecha_registro;

}
