package com.Auto_Part.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
//estas dos crean la entidad y la tbla en la base de datos ahorrando el crear las tablas
@Entity
@Table(name = "orden_pedido")

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrdenPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate fecha;
    private String estado;
    private Double total;
}
