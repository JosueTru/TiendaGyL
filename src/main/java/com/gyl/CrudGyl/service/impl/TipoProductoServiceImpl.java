package com.gyl.CrudGyl.service.impl;

import com.gyl.CrudGyl.dto.request.TipoProductoRequestDto;
import com.gyl.CrudGyl.dto.response.TipoProductoResponseDto;
import com.gyl.CrudGyl.entity.TipoProducto;
import com.gyl.CrudGyl.exception.RecursosNoEncontradoException;
import com.gyl.CrudGyl.mapper.ClienteMapper;
import com.gyl.CrudGyl.mapper.TipoProductoMapper;
import com.gyl.CrudGyl.repository.TipoProductoRepository;
import com.gyl.CrudGyl.service.TipoProductoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoProductoServiceImpl implements TipoProductoService {

    private TipoProductoRepository tipoProductoRepository;

    public TipoProductoServiceImpl(TipoProductoRepository tipoProductoRepository) {
        this.tipoProductoRepository = tipoProductoRepository;
    }

    public TipoProductoResponseDto crear(TipoProductoRequestDto dto){
        TipoProducto tipo = TipoProductoMapper.toEntity(dto);
        TipoProducto guardado = tipoProductoRepository.save(tipo);
        return TipoProductoMapper.toResponseDto(guardado);
    }

    public List<TipoProductoResponseDto> listar(){
        return   tipoProductoRepository.findAll()
                .stream()
                .map(TipoProductoMapper::toResponseDto)
                .toList();
    }

    public TipoProductoResponseDto buscarPorId(Long id){
        TipoProducto tipo = tipoProductoRepository.findById(id)
                .orElseThrow(()-> new RecursosNoEncontradoException("Tipo no encontrado"));
        return TipoProductoMapper.toResponseDto(tipo);
    }

    public TipoProductoResponseDto actualizar(Long id, TipoProductoRequestDto dto){
        TipoProducto tipo = tipoProductoRepository.findById(id)
                        .orElseThrow(()-> new RecursosNoEncontradoException("Tipo no encontrado"));

        TipoProductoMapper.updateEntity(tipo, dto);
        TipoProducto guardado = tipoProductoRepository.save(tipo);
        return TipoProductoMapper.toResponseDto(guardado);
    }

    public List<TipoProductoResponseDto> buscarPorNombre(String nombre){
        return tipoProductoRepository.findByNombreContaining(nombre)
                .stream()
                .map(TipoProductoMapper::toResponseDto)
                .toList();

    }
}
