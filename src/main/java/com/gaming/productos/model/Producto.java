package com.gaming.productos.model;

import jakarta.persistence.*;
import lombok.Data;

/**
 * Entidad Producto - VERSION SIMPLE.
 * Solo los campos basicos sin validaciones complejas.
 *
 * Autor: Prof. Sting Parra Silva
 */
@Entity
@Data
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String descripcion;
    private Double precio;
    private Integer stock;
}
