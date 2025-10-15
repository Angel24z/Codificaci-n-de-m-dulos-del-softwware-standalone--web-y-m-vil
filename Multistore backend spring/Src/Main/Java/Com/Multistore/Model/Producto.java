package com.multistore.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "producto")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable=false, length=150)
    private String nombre;

    @Column(columnDefinition="TEXT")
    private String descripcion;

    @Column(nullable=false)
    private Double precio = 0.0;

    @Column(nullable=false)
    private Integer stock = 0;

    private String categoria;

    @Column(name="creado_at")
    private LocalDateTime creadoAt = LocalDateTime.now();

    // Getters y setters (omito aquí para brevedad)...
}
