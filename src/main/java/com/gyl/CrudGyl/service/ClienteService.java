package com.gyl.CrudGyl.service;

import com.gyl.CrudGyl.dto.request.ClienteRequestDto;
import com.gyl.CrudGyl.dto.response.ClienteReponseDto;

import java.util.List;

public interface ClienteService {

    ClienteReponseDto crear(ClienteRequestDto dto);

    List<ClienteReponseDto> listar();

    ClienteReponseDto buscarPorId(Long id);

    ClienteReponseDto actualizar(Long id, ClienteRequestDto dto);

    void darDeBaja(Long id);


    void darDeAlta(Long id);
}
