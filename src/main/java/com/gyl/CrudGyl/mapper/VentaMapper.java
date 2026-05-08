package com.gyl.CrudGyl.mapper;

import com.gyl.CrudGyl.dto.request.VentaRequestDto;
import com.gyl.CrudGyl.dto.response.VentaResponseDto;
import com.gyl.CrudGyl.entity.Cliente;
import com.gyl.CrudGyl.entity.Venta;

import java.time.LocalDate;

public class VentaMapper {

    private VentaMapper() {}

    public static Venta toEntity(VentaRequestDto dto, Cliente cliente) {
        Venta venta = new Venta();
        venta.setFecha_venta(LocalDate.now());
        venta.setCliente(cliente);
        venta.setTotal(0.0);
        return venta;
    }


    public static VentaResponseDto toResponseDto(Venta venta) {
        return new VentaResponseDto(
                venta.getId(),
                venta.getFecha_venta(),
                venta.getTotal(),
                venta.getCliente().getNombre() + " " + venta.getCliente().getApellido(),
                venta.getDetalleVentas()
                        .stream()
                        .map(DetalleVentaMapper::toResponseDto)
                        .toList()
        );
    }
}
