package com.utn.productos.exception;

/**
 * Excepción lanzada cuando no se encuentra un producto por su ID.
 */
public class ProductoNotFoundException extends RuntimeException {

    public ProductoNotFoundException(Long id) {
        super("No se encontró el producto con ID: " + id);
    }
}
