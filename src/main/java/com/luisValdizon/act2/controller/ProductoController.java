package com.luisValdizon.act2.controller;

import com.luisValdizon.act2.model.Producto;
import com.luisValdizon.act2.repository.ProductoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    @PostMapping("/registrar")
    public ResponseEntity<String> registrarProducto(@Valid @RequestBody Producto producto) {


        productoRepository.save(producto);

        System.out.println("====== GUARDADO EN BD ======");
        System.out.println("Nombre: " + producto.getNombre_producto());

        return ResponseEntity.ok("Producto '" + producto.getNombre_producto() + "' guardado exitosamente.");
    }
}
