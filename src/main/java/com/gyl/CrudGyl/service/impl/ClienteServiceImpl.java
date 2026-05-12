package com.gyl.CrudGyl.service.impl;

import com.gyl.CrudGyl.dto.request.ClienteRequestDto;
import com.gyl.CrudGyl.dto.response.ClienteReponseDto;
import com.gyl.CrudGyl.exception.RecursosNoEncontradoException;
import com.gyl.CrudGyl.mapper.ClienteMapper;
import com.gyl.CrudGyl.entity.Cliente;
import com.gyl.CrudGyl.mapper.ProductoMapper;
import com.gyl.CrudGyl.repository.ClienteRepository;
import com.gyl.CrudGyl.service.ClienteService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {

    private ClienteRepository clienteRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public ClienteReponseDto crear(ClienteRequestDto dto) {
        if (clienteRepository.existsByCorreo(dto.correo())) {
            throw new RecursosNoEncontradoException(
                    "Ya existe un cliente con el correo " + dto.correo()
            );
        }

        Cliente cliente = ClienteMapper.toEntity(dto);
        Cliente guardado = clienteRepository.save(cliente);

        return ClienteMapper.toResponseDto(guardado);
    }

    @Override
    public ClienteReponseDto actualizar(Long id,ClienteRequestDto dto) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(()-> new RecursosNoEncontradoException("Cliente no encontrado"));

        ClienteMapper.updateEntity(cliente, dto);
        Cliente guardado = clienteRepository.save(cliente);
        return ClienteMapper.toResponseDto(guardado);
    }

    @Override
    public List<ClienteReponseDto> listar(){
        return clienteRepository.findByDeleteFechaIsNull()
                .stream()
                .map(ClienteMapper::toResponseDto)
                .toList();
    }

    @Override
    public ClienteReponseDto buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .filter(c -> c.getDeleteFecha() == null)
                .map(ClienteMapper::toResponseDto)
                .orElseThrow(()-> new RecursosNoEncontradoException("Este cliente esta dado de baja"));

    }

    @Override
    public void darDeBaja(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RecursosNoEncontradoException(
                        "No se encontro el cliente con id " + id
                ));
        cliente.setDeleteFecha(LocalDateTime.now());
        clienteRepository.save(cliente);
    }

    @Override
    public void darDeAlta(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RecursosNoEncontradoException(
                        "No se encontro el cliente con id " + id
                ));

        if (cliente.getDeleteFecha() == null) {
            throw new RecursosNoEncontradoException(
                    "El cliente con id " + id + " ya está activo"
            );
        }

        cliente.setDeleteFecha(null);
        clienteRepository.save(cliente);
    }

}
