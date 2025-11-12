package com.utn.productos.repository;

import com.utn.productos.model.Categoria;
import com.utn.productos.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio JPA para la entidad Producto.
 * JpaRepository proporciona métodos CRUD automáticamente.
 * No necesitas implementar nada, Spring lo hace por ti.
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    /**
     * Metodo personalizado para buscar productos por categoría.
     * Spring genera la query automáticamente basándose en el nombre del metodo.
     */
    List<Producto> findByCategoria(Categoria categoria);
}
