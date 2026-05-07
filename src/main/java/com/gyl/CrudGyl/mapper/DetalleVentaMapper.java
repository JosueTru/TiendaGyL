package com.gyl.CrudGyl.mapper;

import com.gyl.CrudGyl.dto.request.DetalleVentaRequestDto;
import com.gyl.CrudGyl.dto.response.DetalleVentaResponseDto;
import com.gyl.CrudGyl.entity.DetalleVentas;
import com.gyl.CrudGyl.entity.Producto;
import com.gyl.CrudGyl.entity.Venta;

public class DetalleVentaMapper {

    private DetalleVentaMapper() {}


    public static DetalleVentas toEntity(DetalleVentaRequestDto dto, Producto producto, Venta venta) {
        DetalleVentas detalle = new DetalleVentas();
        detalle.setCantidad(dto.cantidad());
        detalle.setPrecioUnitario(producto.getPrecio());
        detalle.setSubtotal(dto.cantidad() * producto.getPrecio());
        detalle.setProducto(producto);
        detalle.setVenta(venta);
        return detalle;
    }

    public static DetalleVentaResponseDto toResponseDto(DetalleVentas detalle) {
        return new DetalleVentaResponseDto(
                detalle.getId(),
                detalle.getCantidad(),
                detalle.getPrecioUnitario(),
                detalle.getSubtotal(),
                detalle.getProducto().getNombre()
        );
    }
}
