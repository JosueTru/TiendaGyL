package com.gyl.CrudGyl.dto.request;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record VentaRequestDto(

        @NotNull(message = "La fecha es obligatoria")
        LocalDate fecha_venta,

        @NotNull(message = "El cliente es obligatorio")
        Long idCliente,

        @NotNull(message = "Los detalles son obligatorios")
        List<DetalleVentaRequestDto> detalles
) {}