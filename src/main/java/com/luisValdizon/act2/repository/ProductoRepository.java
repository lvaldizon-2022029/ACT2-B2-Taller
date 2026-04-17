package com.luisValdizon.act2.repository;

import com.luisValdizon.act2.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
}