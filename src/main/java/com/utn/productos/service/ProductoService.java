package com.utn.productos.service;

import com.utn.productos.dto.ActualizarStockDTO;
import com.utn.productos.dto.ProductoDTO;
import com.utn.productos.dto.ProductoResponseDTO;
import com.utn.productos.exception.ProductoNotFoundException;
import com.utn.productos.model.Categoria;
import com.utn.productos.model.Producto;
import com.utn.productos.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio que contiene la lógica de negocio para productos.
 * @Transactional: Asegura que las operaciones de BD se ejecuten en transacciones.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    /**
     * Crea un nuevo producto.
     */
    @Transactional
    public ProductoResponseDTO crearProducto(ProductoDTO dto) {
        log.info("Creando nuevo producto: {}", dto.getNombre());

        Producto producto = convertirDtoAEntidad(dto);
        Producto productoGuardado = productoRepository.save(producto);

        log.info("Producto creado con ID: {}", productoGuardado.getId());
        return convertirEntidadAResponse(productoGuardado);
    }

    /**
     * Obtiene todos los productos.
     */
    @Transactional(readOnly = true)
    public List<ProductoResponseDTO> obtenerTodos() {
        log.debug("Obteniendo todos los productos");
        return productoRepository.findAll()
                .stream()
                .map(this::convertirEntidadAResponse)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene un producto por su ID.
     */
    @Transactional(readOnly = true)
    public ProductoResponseDTO obtenerPorId(Long id) {
        log.debug("Buscando producto con ID: {}", id);
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));

        return convertirEntidadAResponse(producto);
    }

    /**
     * Obtiene productos por categoría.
     */
    @Transactional(readOnly = true)
    public List<ProductoResponseDTO> obtenerPorCategoria(Categoria categoria) {
        log.debug("Buscando productos de categoría: {}", categoria);
        return productoRepository.findByCategoria(categoria)
                .stream()
                .map(this::convertirEntidadAResponse)
                .collect(Collectors.toList());
    }

    /**
     * Actualiza un producto completo.
     */
    @Transactional
    public ProductoResponseDTO actualizarProducto(Long id, ProductoDTO dto) {
        log.info("Actualizando producto con ID: {}", id);

        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));

        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        producto.setCategoria(dto.getCategoria());

        Producto productoActualizado = productoRepository.save(producto);
        log.info("Producto actualizado: {}", id);

        return convertirEntidadAResponse(productoActualizado);
    }

    /**
     * Actualiza solo el stock de un producto.
     */
    @Transactional
    public ProductoResponseDTO actualizarStock(Long id, ActualizarStockDTO dto) {
        log.info("Actualizando stock del producto {}: nuevo stock = {}", id, dto.getStock());

        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));

        producto.setStock(dto.getStock());
        Producto productoActualizado = productoRepository.save(producto);

        log.info("Stock actualizado para producto: {}", id);
        return convertirEntidadAResponse(productoActualizado);
    }

    /**
     * Elimina un producto.
     */
    @Transactional
    public void eliminarProducto(Long id) {
        log.info("Eliminando producto con ID: {}", id);

        if (!productoRepository.existsById(id)) {
            throw new ProductoNotFoundException(id);
        }

        productoRepository.deleteById(id);
        log.info("Producto eliminado: {}", id);
    }

    // ========== MÉTODOS AUXILIARES DE CONVERSIÓN ==========

    private Producto convertirDtoAEntidad(ProductoDTO dto) {
        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        producto.setCategoria(dto.getCategoria());
        return producto;
    }

    private ProductoResponseDTO convertirEntidadAResponse(Producto producto) {
        return new ProductoResponseDTO(
                producto.getId(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getStock(),
                producto.getCategoria()
        );
    }
}
