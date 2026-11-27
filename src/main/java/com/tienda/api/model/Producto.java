package com.tienda.api.model;

import jakarta.persistence.*;

// @Entity indica que esta clase es una tabla en la base de datos (tabla PRODUCTO)
@Entity
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id autoincremental
    private Long id;

    private String nombre;     // Ej: ThinkPad T16
    private String marca;      // Ej: Lenovo, HP, Dell, Kingston, Intel, AMD
    private String categoria;  // LAPTOP, RAM o CPU
    private Double precio;     // Precio en soles
    private Integer stock;     // Unidades disponibles

    public Producto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}
