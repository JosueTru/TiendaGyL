package com.gyl.CrudGyl.repository;

import com.gyl.CrudGyl.entity.TipoProducto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TipoProductoRepository extends JpaRepository<TipoProducto, Long> {
    List<TipoProducto> findByNombreContaining(String nombre);

    List<TipoProducto> findByDeleteFechaIsNull();

}
