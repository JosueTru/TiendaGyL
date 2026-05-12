package com.gyl.CrudGyl.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ClienteRequestDto (

        @NotBlank(message = "El nombre no puede ser vacío")
        @Size(max = 100, message = "El nombre no puede superar los 30 caracteres")
        String nombre,

        @NotBlank(message = "El apellido no puede ser vacío")
        @Size(max = 100, message = "El apellido no puede superar los 30 caracteres")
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

