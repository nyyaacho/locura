package com.gaming.productos.repository;

import com.gaming.productos.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository - VERSION SIMPLE.
 * Solo hereda de JpaRepository, Spring hace el resto.
 * Ya tienes: findAll, findById, save, delete
 *
 * Autor: Prof. Sting Parra Silva
 */
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // Spring genera automaticamente los metodos CRUD
}
