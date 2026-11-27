package com.tienda.api.repository;

import com.tienda.api.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository ya trae findAll, findById, save, deleteById, etc.
// No hace falta escribir SQL.
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
