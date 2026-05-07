package com.gyl.CrudGyl.dto.request;

import com.gyl.CrudGyl.entity.Producto;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record TipoProductoRequestDto (

        @NotNull(message = "El nombre no puede estar vacio.")
        String nombre,

        @NotNull(message = "La descripcion no puede estar vacia.")
        String descripcion

){
}
