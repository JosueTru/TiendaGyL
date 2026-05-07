package com.gyl.CrudGyl.mapper;

import com.gyl.CrudGyl.dto.request.ClienteRequestDto;
import com.gyl.CrudGyl.dto.request.ProductoRequestDto;
import com.gyl.CrudGyl.dto.response.ClienteReponseDto;
import com.gyl.CrudGyl.dto.response.ProductResponseDto;
import com.gyl.CrudGyl.entity.Cliente;
import com.gyl.CrudGyl.entity.Producto;
import com.gyl.CrudGyl.entity.TipoProducto;

public class ClienteMapper {
    private ClienteMapper() {

    }

    public static Cliente toEntity(ClienteRequestDto dto){
        Cliente cliente = new Cliente();

        cliente.setNombre(dto.nombre());
        cliente.setApellido(dto.apellido());
        cliente.setTelefono(dto.telefono());
        cliente.setCorreo(dto.correo());
        cliente.setDireccion(dto.direccion());

        return cliente;
    }



    public static ClienteReponseDto toResponseDto(Cliente cliente){
            return new ClienteReponseDto(
                    cliente.getId(),
                    cliente.getNombre(),
                    cliente.getApellido(),
                    cliente.getTelefono(),
                    cliente.getCorreo(),
                    cliente.getDireccion()
            );
    }


    public static void updateEntity(Cliente cliente, ClienteRequestDto dto) {
            cliente.setNombre(dto.nombre());
            cliente.setApellido(dto.apellido());
            cliente.setTelefono(dto.telefono());
            cliente.setCorreo(dto.correo());
            cliente.setDireccion(dto.direccion());


    }
}
