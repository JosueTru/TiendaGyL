package com.gyl.CrudGyl.entity;




import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name="tipo_producto")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor


public class TipoProducto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String descripcion;

    @OneToMany(mappedBy = "tipoProducto")
    private List<Producto> productos;


    @Column(name = "delete_fecha")
    private LocalDateTime deleteFecha;
}
