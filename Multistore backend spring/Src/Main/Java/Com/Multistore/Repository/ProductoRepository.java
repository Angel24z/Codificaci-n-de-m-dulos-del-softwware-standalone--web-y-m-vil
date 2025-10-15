package com.multistore.repository;

import com.multistore.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    // Si necesitas búsquedas específicas agrégalas aquí.
}
