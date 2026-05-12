package com.gyl.CrudGyl.controller;

import com.gyl.CrudGyl.dto.response.ProductResponseDto;
import com.gyl.CrudGyl.dto.request.ProductoRequestDto;
import com.gyl.CrudGyl.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponseDto crear(@Valid @RequestBody ProductoRequestDto dto) {
        return productoService.crear(dto);
    }

    @GetMapping
    public List<ProductResponseDto> listar(){
        return productoService.listar();
    }

    @GetMapping("/{id}")
    public ProductResponseDto buscarPorId(@PathVariable Long id){
        return productoService.buscarPorId(id);
    }

    @GetMapping("/nombre")
    public List<ProductResponseDto> buscarPorNombre(@RequestParam String nombre){
        return productoService.busquedaNombre(nombre);
    }

    @PutMapping("/{id}")
    public ProductResponseDto actualizar(@PathVariable Long id,@Valid @RequestBody ProductoRequestDto dto) {
        return productoService.actualizar(id,dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        productoService.eliminar(id);
    }


    @PatchMapping("/alta/{id}")
    public void darDeAlta(@PathVariable Long id) {
        productoService.darDeAlta(id);
    }
}
