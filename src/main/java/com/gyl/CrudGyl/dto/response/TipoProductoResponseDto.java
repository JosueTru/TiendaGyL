package com.gyl.CrudGyl.dto.response;

import jakarta.validation.constraints.NotNull;

public record TipoProductoResponseDto (

        Long id,

        String nombre,

        String descripcion

){
}
