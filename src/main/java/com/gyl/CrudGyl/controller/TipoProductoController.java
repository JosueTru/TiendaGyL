package com.gyl.CrudGyl.controller;

import com.gyl.CrudGyl.dto.request.ClienteRequestDto;
import com.gyl.CrudGyl.dto.request.TipoProductoRequestDto;
import com.gyl.CrudGyl.dto.response.ClienteReponseDto;
import com.gyl.CrudGyl.dto.response.TipoProductoResponseDto;
import com.gyl.CrudGyl.service.TipoProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipo-producto")
public class TipoProductoController {

    private TipoProductoService tipoProductoService;


    public TipoProductoController(TipoProductoService tipoProductoService) {
        this.tipoProductoService = tipoProductoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TipoProductoResponseDto crear (@Valid @RequestBody TipoProductoRequestDto dto){
        return tipoProductoService.crear(dto);
    }

    @GetMapping
    public List<TipoProductoResponseDto> listar(){
        return tipoProductoService.listar();
    }

    @GetMapping("/{id}")
    public TipoProductoResponseDto buscarPorId(@PathVariable Long id){
        return tipoProductoService.buscarPorId(id);
    }

    @GetMapping("/nombre")
    public List<TipoProductoResponseDto> buscarPorNombre(@RequestParam String nombre){
        return tipoProductoService.buscarPorNombre(nombre);
    }

    @PutMapping("/{id}")
    public TipoProductoResponseDto actualizar(@PathVariable Long id, @Valid @RequestBody TipoProductoRequestDto dto){
        return tipoProductoService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void darDeBaja(@PathVariable Long id) {
        tipoProductoService.eliminar(id);
    }


    @PatchMapping("/alta/{id}")
    public void darDeAlta(@PathVariable Long id) {
        tipoProductoService.darDeAlta(id);

    }
}
