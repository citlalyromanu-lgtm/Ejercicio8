package com.UPIIZ.E8.services;

import com.UPIIZ.E8.models.Producto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {
    private List<Producto> productos = new ArrayList<>();
    private Long idCounter = 1L;

    // Constructor con los datos iniciales de tu mockup
    public ProductoService() {
        productos.add(new Producto(idCounter++, "Raqueta", 450.00, "Deportes"));
        productos.add(new Producto(idCounter++, "Caminadora", 7500.00, "Deportes"));
        productos.add(new Producto(idCounter++, "Coca-Cola", 25.00, "Bebidas"));
        productos.add(new Producto(idCounter++, "Cien Años de Soledad", 250.00, "Cultura"));
    }

    public List<Producto> obtenerTodos() {
        return productos;
    }

    public Producto obtenerPorId(Long id) {
        return productos.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }

    public void guardar(Producto producto) {
        producto.setId(idCounter++);
        productos.add(producto);
    }

    public void actualizar(Producto producto) {
        Producto existente = obtenerPorId(producto.getId());
        if (existente != null) {
            existente.setNombre(producto.getNombre());
            existente.setPrecio(producto.getPrecio());
            existente.setCategoria(producto.getCategoria());
        }
    }

    public void eliminar(Long id) {
        productos.removeIf(p -> p.getId().equals(id));
    }
}