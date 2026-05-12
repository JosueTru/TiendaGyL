package com.gyl.CrudGyl.controller;


import com.gyl.CrudGyl.dto.request.ClienteRequestDto;
import com.gyl.CrudGyl.dto.response.ClienteReponseDto;
import com.gyl.CrudGyl.entity.Cliente;
import com.gyl.CrudGyl.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private ClienteService clienteService;

    public ClienteController(ClienteService clienteService) { this.clienteService = clienteService; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClienteReponseDto crear (@Valid @RequestBody ClienteRequestDto dto){
        return clienteService.crear(dto);
    }

    @GetMapping
    public List<ClienteReponseDto> listar (){
        return clienteService.listar();
    }

    @GetMapping("/{id}")
    public ClienteReponseDto buscarPorId (@PathVariable Long id){
        return clienteService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ClienteReponseDto actualizar(@PathVariable Long id, @Valid @RequestBody ClienteRequestDto dto){
        return clienteService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id){
         clienteService.darDeBaja(id);
    }



    @PatchMapping("/alta/{id}")
    public void darDeAlta(@PathVariable Long id) {
    clienteService.darDeAlta(id);

    }
}


