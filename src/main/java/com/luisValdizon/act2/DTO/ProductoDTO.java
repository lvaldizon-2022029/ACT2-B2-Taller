package com.luisValdizon.act2.DTO;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class ProductoDTO {

    @NotBlank(message = "El nombre del producto es obligatorio.")
    @Size(max = 60, message = "El nombre no puede exceder los 60 caracteres.")
    private String nombre_producto;

    @NotNull(message = "El precio es obligatorio.")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0.")
    private BigDecimal precio;

    @NotNull(message = "El stock es obligatorio.")
    @Min(value = 0, message = "El stock no puede ser negativo.")
    private Integer stock;

    private Integer estado = 1; // 1 = Activo, según el estándar de BD

    public String getNombre_producto() { return nombre_producto; }
    public void setNombre_producto(String nombre_producto) { this.nombre_producto = nombre_producto; }
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
    public Integer getEstado() { return estado; }
    public void setEstado(Integer estado) { this.estado = estado; }
}