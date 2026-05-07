package com.gyl.CrudGyl.dto.response;

import com.gyl.CrudGyl.entity.Venta;

import java.util.List;

public record ClienteReponseDto (
        Long id,
        String nombre,
        String apellido,
        String telofono,
        String email,
        String direccion
){
}
