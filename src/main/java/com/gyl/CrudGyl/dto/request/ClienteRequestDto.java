package com.gyl.CrudGyl.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ClienteRequestDto (

        @NotBlank(message = "El nombre no puede estar vacio.")
        String nombre,

        @NotBlank(message = "El apellido no puede estar vacio.")
        String apellido,

        @NotBlank(message = "El telefono no puede estar vacio.")
        String telefono,

        @Email(message = "Formato de correo invalido.")
        @NotBlank(message = "El correo no puede estar vacio.")
        String correo,

        @NotBlank
        String direccion



){
}

