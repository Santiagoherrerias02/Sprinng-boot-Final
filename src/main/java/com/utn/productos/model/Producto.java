package com.utn.productos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad JPA que representa un Producto en la base de datos.
 * Entity: Marca esta clase como entidad JPA (tabla en BD)
 * Data: Genera getters, setters, toString, equals, hashCode
 * NoArgsConstructor: Constructor sin parámetros (requerido por JPA)
 * AllArgsConstructor: Constructor con todos los parámetros
 */
@Entity
@Table(name = "producto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 500)
    private String descripcion;

    @Column(nullable = false)
    private Double precio;

    @Column(nullable = false)
    private Integer stock;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Categoria categoria;
}