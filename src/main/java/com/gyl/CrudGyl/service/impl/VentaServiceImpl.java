package com.gyl.CrudGyl.service.impl;

import com.gyl.CrudGyl.dto.request.DetalleVentaRequestDto;
import com.gyl.CrudGyl.dto.request.VentaRequestDto;
import com.gyl.CrudGyl.dto.response.VentaResponseDto;
import com.gyl.CrudGyl.entity.Cliente;
import com.gyl.CrudGyl.entity.DetalleVentas;
import com.gyl.CrudGyl.entity.Producto;
import com.gyl.CrudGyl.entity.Venta;
import com.gyl.CrudGyl.exception.RecursosNoEncontradoException;
import com.gyl.CrudGyl.mapper.DetalleVentaMapper;
import com.gyl.CrudGyl.mapper.VentaMapper;
import com.gyl.CrudGyl.repository.ClienteRepository;
import com.gyl.CrudGyl.repository.DetalleVentaRepository;
import com.gyl.CrudGyl.repository.ProductoRepository;
import com.gyl.CrudGyl.repository.VentaRepository;
import com.gyl.CrudGyl.service.ProductoService;
import com.gyl.CrudGyl.service.VentaService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VentaServiceImpl implements VentaService {

    private VentaRepository ventaRepository;
    private ProductoRepository productoRepository;
    private ClienteRepository clienteRepository;
    private DetalleVentaRepository detalleVentaRepository;

    public VentaServiceImpl(VentaRepository ventaRepository, ProductoRepository productoRepository, ClienteRepository clienteRepository, DetalleVentaRepository detalleVentaRepository) {
        this.ventaRepository = ventaRepository;
        this.productoRepository = productoRepository;
        this.clienteRepository = clienteRepository;
        this.detalleVentaRepository = detalleVentaRepository;
    }




    @Override
    public VentaResponseDto crear(VentaRequestDto dto) {
        Cliente cliente = clienteRepository.findById(dto.idCliente())
                .orElseThrow(() -> new RecursosNoEncontradoException(
                        "No se encontro el cliente con id " + dto.idCliente()
                ));

        Venta venta = VentaMapper.toEntity(dto, cliente);
        venta = ventaRepository.save(venta);

        List<DetalleVentas> detalles = new ArrayList<>();
        double total = 0.0;

        for (DetalleVentaRequestDto detalleDto : dto.detalles()) {
            Producto producto = productoRepository.findById(detalleDto.idProducto())
                    .orElseThrow(() -> new RecursosNoEncontradoException(
                            "No se encontro el producto con id " + detalleDto.idProducto()
                    ));


            if (producto.getStock() < detalleDto.cantidad()) {
                throw new RecursosNoEncontradoException(
                        "Stock insuficiente para " + producto.getNombre() +
                                ". Stock disponible: " + producto.getStock()
                );
            }

            DetalleVentas detalle = DetalleVentaMapper.toEntity(detalleDto, producto, venta);
            detalleVentaRepository.save(detalle);
            detalles.add(detalle);
            total += detalle.getSubtotal();


            producto.setStock(producto.getStock() - detalleDto.cantidad());
            productoRepository.save(producto);
        }

        // actualiza el total
        venta.setTotal(total);
        venta.setDetalleVentas(detalles);
        venta = ventaRepository.save(venta);

        return VentaMapper.toResponseDto(venta);


    }



    @Override
    public List<VentaResponseDto> listar() {
        return ventaRepository.findAll()
                .stream()
                .map(VentaMapper::toResponseDto)
                .toList();
    }


    @Override
    public List<VentaResponseDto> listarPorId(Long idCliente) {
        clienteRepository.findById(idCliente)
                .orElseThrow(() -> new RecursosNoEncontradoException(
                        "No se encontro el cliente con id " + idCliente
                ));

        return ventaRepository.findByClienteId(idCliente)
                .stream()
                .map(VentaMapper::toResponseDto)
                .toList();
    }

    @Override
    public VentaResponseDto buscarPorId(Long id) {
        return ventaRepository.findById(id)
                .map(VentaMapper::toResponseDto)
                .orElseThrow(() -> new RecursosNoEncontradoException(
                        "No se encontro la venta con id " + id
                ));
    }




}
