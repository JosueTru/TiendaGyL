package com.gyl.CrudGyl.service.impl;

import com.gyl.CrudGyl.dto.response.ClienteReponseDto;
import com.gyl.CrudGyl.dto.response.ProductResponseDto;
import com.gyl.CrudGyl.dto.request.ProductoRequestDto;
import com.gyl.CrudGyl.entity.Producto;
import com.gyl.CrudGyl.entity.TipoProducto;
import com.gyl.CrudGyl.exception.RecursosNoEncontradoException;
import com.gyl.CrudGyl.mapper.ClienteMapper;
import com.gyl.CrudGyl.mapper.ProductoMapper;
import com.gyl.CrudGyl.repository.ProductoRepository;
import com.gyl.CrudGyl.repository.TipoProductoRepository;
import com.gyl.CrudGyl.service.ProductoService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {


    private ProductoRepository productoRepository;
    private TipoProductoRepository tipoProductoRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository,
                               TipoProductoRepository tipoProductoRepository) {
        this.productoRepository = productoRepository;
        this.tipoProductoRepository = tipoProductoRepository;
    }

    @Override
    public List<ProductResponseDto> busquedaNombre(String nombre){
        return productoRepository.findByNombre(nombre)
                .stream()
                .map(ProductoMapper::toResponseDto)
                .toList();
    }

    @Override
    public ProductResponseDto crear(ProductoRequestDto dto) {
        TipoProducto tipo = tipoProductoRepository.findById(dto.idTipoProducto())
                .orElseThrow(() -> new RecursosNoEncontradoException("Tipo no encontrado"));

        Producto producto = ProductoMapper.toEntity(dto, tipo);
        Producto guardado = productoRepository.save(producto);
        return ProductoMapper.toResponseDto(guardado);
    }

    @Override
    public List<ProductResponseDto> listar() {
        return productoRepository.findByDeleteFechaIsNull()
                .stream()
                .map(ProductoMapper::toResponseDto)
                .toList();
    }






    @Override
    public ProductResponseDto buscarPorId(Long id) {

        return productoRepository.findById(id)
                .filter(p -> p.getDeleteFecha() == null)
                .map(ProductoMapper::toResponseDto)
                .orElseThrow(()-> new RecursosNoEncontradoException(
                        "El producto esta dado de baja" + id
                ));
    }

    @Override
    public ProductResponseDto actualizar(Long id, ProductoRequestDto dto) {
        Producto producto  = productoRepository.findById(id)
                        .orElseThrow(()-> new RecursosNoEncontradoException(
                                "No se encontro el id " + id
                        ));

        TipoProducto tipo = tipoProductoRepository.findById(dto.idTipoProducto())
                .orElseThrow(() -> new RecursosNoEncontradoException("Tipo no encontrado"));


        ProductoMapper.updateEntity(producto, dto, tipo);
        Producto guardado = productoRepository.save(producto);
        return ProductoMapper.toResponseDto(guardado);
    }

    @Override
    public void eliminar(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RecursosNoEncontradoException(
                        "No se encontro el producto con id " + id
                ));
        producto.setDeleteFecha(LocalDateTime.now());
        productoRepository.save(producto);
    }

    @Override
    public void darDeAlta(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RecursosNoEncontradoException(
                        "No se encontro el producto con id " + id
                ));

        if (producto.getDeleteFecha() == null) {
            throw new RecursosNoEncontradoException(
                    "El producto con id " + id + " ya está activo"
            );
        }

        producto.setDeleteFecha(null);
        productoRepository.save(producto);
    }


}
