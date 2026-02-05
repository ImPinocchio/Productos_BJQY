package com.istlc.backend.productos_bjqy.producto.repository;

import com.istlc.backend.productos_bjqy.producto.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
