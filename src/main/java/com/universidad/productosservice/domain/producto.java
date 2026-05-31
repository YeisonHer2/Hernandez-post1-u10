package com.universidad.productosservice.domain;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Bug: sin @Column(nullable = false)
    private String nombre;

    private Double precio;

    private Integer stock;

    // Code Smell: lógica de negocio dentro de la entidad
    public String getEstado() {

        if (stock == null)
            return "DESCONOCIDO";

        if (stock == 0)
            return "AGOTADO";

        if (stock > 0 && stock <= 5)
            return "BAJO";

        if (stock > 5 && stock <= 20)
            return "NORMAL";

        if (stock > 20 && stock <= 50)
            return "ALTO";

        if (stock > 50 && stock <= 100)
            return "MUY_ALTO";

        if (stock > 100)
            return "EXCEDENTE";

        return "DESCONOCIDO";
    }
}