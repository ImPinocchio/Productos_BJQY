package com.istlc.backend.productos_bjqy.categoria.repository;

import com.istlc.backend.productos_bjqy.categoria.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    Optional<Categoria> findByNombre(String nombre);
}
