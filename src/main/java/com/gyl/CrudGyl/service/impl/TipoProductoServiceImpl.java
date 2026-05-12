package com.gyl.CrudGyl.service.impl;

import com.gyl.CrudGyl.dto.request.TipoProductoRequestDto;
import com.gyl.CrudGyl.dto.response.TipoProductoResponseDto;
import com.gyl.CrudGyl.entity.Producto;
import com.gyl.CrudGyl.entity.TipoProducto;
import com.gyl.CrudGyl.exception.RecursosNoEncontradoException;
import com.gyl.CrudGyl.mapper.ClienteMapper;
import com.gyl.CrudGyl.mapper.ProductoMapper;
import com.gyl.CrudGyl.mapper.TipoProductoMapper;
import com.gyl.CrudGyl.repository.TipoProductoRepository;
import com.gyl.CrudGyl.service.TipoProductoService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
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
        return   tipoProductoRepository.findByDeleteFechaIsNull()
                .stream()
                .map(TipoProductoMapper::toResponseDto)
                .toList();
    }

    public TipoProductoResponseDto buscarPorId(Long id){
        return tipoProductoRepository.findById(id)
                .filter(t -> t.getDeleteFecha() == null)
                .map(TipoProductoMapper::toResponseDto)
                .orElseThrow(()-> new RecursosNoEncontradoException(
                        "Este Tipo de producto esta dado de baja" + id
                ));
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

    @Override
    public void darDeBaja(Long id) {
        TipoProducto tipo = tipoProductoRepository.findById(id)
                .orElseThrow(() -> new RecursosNoEncontradoException(
                        "No se encontro el producto con id " + id
                ));
        tipo.setDeleteFecha(LocalDateTime.now());
        tipoProductoRepository.save(tipo);
    }


    @Override
    public void darDeAlta(Long id) {
        TipoProducto tipo = tipoProductoRepository.findById(id)
                .orElseThrow(() -> new RecursosNoEncontradoException(
                        "No se encontro el producto con id " + id
                ));

        if (tipo.getDeleteFecha() == null) {
            throw new RecursosNoEncontradoException(
                    "El producto con id " + id + " ya está activo"
            );
        }

        tipo.setDeleteFecha(null);
        tipoProductoRepository.save(tipo);
    }
}
