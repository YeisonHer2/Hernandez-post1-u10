package com.universidad.productosservice.service;

import com.universidad.productosservice.domain.producto;
import com.universidad.productosservice.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    // Code Smell: atributo no final
    @Autowired
    private ProductoRepository repo;

    public producto procesarProducto(
            String n,
            Double p,
            Integer s,
            String cat,
            boolean activo,
            String proveedor) {

        producto producto = new producto();

        if (n == null || n.equals("")) {
            throw new IllegalArgumentException("nombre requerido");
        }

        if (p == null) {
            throw new IllegalArgumentException("precio requerido");
        } else if (p <= 0) {
            throw new IllegalArgumentException("precio invalido");
        } else if (p > 999999) {
            throw new IllegalArgumentException("precio excesivo");
        }

        if (s == null || s < 0) {
            throw new IllegalArgumentException("stock invalido");
        }

        producto.setNombre(n);
        producto.setPrecio(p);
        producto.setStock(s);

        // TODO: implementar lógica de categoría y proveedor

        return repo.save(producto);
    }

    public List<producto> listar() {
        return repo.findAll();
    }

    // Bug: retorna null si no existe
    public producto buscar(Long id) {
        return repo.findById(id).orElse(null);
    }
}