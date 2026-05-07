package com.gyl.CrudGyl.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record VentaResponseDto(
        Long id,
        LocalDate fecha_venta,
        Double total,
        String nombreCliente,
        List<DetalleVentaResponseDto> detalles
) {}