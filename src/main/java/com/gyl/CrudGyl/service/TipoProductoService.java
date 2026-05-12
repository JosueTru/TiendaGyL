package com.gyl.CrudGyl.service;

import com.gyl.CrudGyl.dto.request.TipoProductoRequestDto;
import com.gyl.CrudGyl.dto.response.TipoProductoResponseDto;

import java.util.List;

public interface TipoProductoService {

    TipoProductoResponseDto crear(TipoProductoRequestDto dto);

    List<TipoProductoResponseDto> listar();

    TipoProductoResponseDto buscarPorId(Long id);

    List<TipoProductoResponseDto> buscarPorNombre(String nombre);

    TipoProductoResponseDto actualizar(Long id, TipoProductoRequestDto dto);

    void darDeBaja(Long id);

    void darDeAlta(Long id);


}
