package com.gyl.CrudGyl.mapper;

import com.gyl.CrudGyl.dto.request.ProductoRequestDto;
import com.gyl.CrudGyl.dto.request.TipoProductoRequestDto;
import com.gyl.CrudGyl.dto.response.ProductResponseDto;
import com.gyl.CrudGyl.dto.response.TipoProductoResponseDto;
import com.gyl.CrudGyl.entity.Producto;
import com.gyl.CrudGyl.entity.TipoProducto;

public class TipoProductoMapper {
    private TipoProductoMapper (){}

    public static TipoProducto toEntity(TipoProductoRequestDto dto) {
        TipoProducto tipo = new TipoProducto();
        tipo.setNombre(dto.nombre());
        tipo.setDescripcion(dto.descripcion());
        return tipo;
    }

    public static TipoProductoResponseDto toResponseDto(TipoProducto tipoProducto){


        return new TipoProductoResponseDto(
                tipoProducto.getId(),
                tipoProducto.getNombre(),
                tipoProducto.getDescripcion()
        );
    }

    public static void updateEntity(TipoProducto tipoProducto, TipoProductoRequestDto dto) {
        tipoProducto.setNombre(dto.nombre());
        tipoProducto.setDescripcion(dto.descripcion());

    }

}
