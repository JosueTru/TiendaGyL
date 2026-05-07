package com.gyl.CrudGyl.dto.response;

public record DetalleVentaResponseDto(
        Long id,
        Integer cantidad,
        Double precioUnitario,
        Double subtotal,
        String nombreProducto
) {}