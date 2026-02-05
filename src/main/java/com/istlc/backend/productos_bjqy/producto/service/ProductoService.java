package com.istlc.backend.productos_bjqy.producto.service;

import com.istlc.backend.productos_bjqy.categoria.entity.Categoria;
import com.istlc.backend.productos_bjqy.categoria.repository.CategoriaRepository;
import com.istlc.backend.productos_bjqy.common.exception.ResourceNotFoundException;
import com.istlc.backend.productos_bjqy.producto.dto.ProductoCreateDto;
import com.istlc.backend.productos_bjqy.producto.dto.ProductoDto;
import com.istlc.backend.productos_bjqy.producto.entity.Producto;
import com.istlc.backend.productos_bjqy.producto.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoService(ProductoRepository productoRepository, CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional
    public ProductoDto crear(ProductoCreateDto dto) {
        Set<Categoria> categoriasEntidad = new HashSet<>();

        if (dto.getCategorias() != null) {
            for (String nombreCat : dto.getCategorias()) {
                Categoria categoria = categoriaRepository.findByNombre(nombreCat)
                        .orElseGet(() -> categoriaRepository.save(new Categoria(nombreCat)));
                categoriasEntidad.add(categoria);
            }
        }

        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setActivo(dto.getActivo());
        producto.setCategorias(categoriasEntidad);

        Producto productoGuardado = productoRepository.save(producto);
        return mapearADto(productoGuardado);
    }

    @Transactional(readOnly = true)
    public List<ProductoDto> listar() {
        return productoRepository.findAll().stream()
                .map(this::mapearADto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ProductoDto obtenerPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto con id " + id + " no existe"));
        return mapearADto(producto);
    }

    private ProductoDto mapearADto(Producto producto) {
        Set<String> nombresCategorias = producto.getCategorias().stream()
                .map(Categoria::getNombre)
                .collect(Collectors.toSet());

        return new ProductoDto(
                producto.getId(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getActivo(),
                nombresCategorias
        );
    }
}
