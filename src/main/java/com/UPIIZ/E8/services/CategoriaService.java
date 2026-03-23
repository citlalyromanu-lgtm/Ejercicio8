package com.UPIIZ.E8.services;

import com.UPIIZ.E8.models.Categoria;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoriaService {
    private List<Categoria> categorias = new ArrayList<>();
    private Long idCounter = 1L;

    // Constructor con los datos iniciales de tu mockup
    public CategoriaService() {
        categorias.add(new Categoria(idCounter++, "Bebidas", "Aquí se agrupan todas las bebidas"));
        categorias.add(new Categoria(idCounter++, "Deportes", "Artículos y ropa deportiva"));
        categorias.add(new Categoria(idCounter++, "Cultura", "Libros, música y arte"));
        categorias.add(new Categoria(idCounter++, "Videojuegos", "Consolas y títulos físicos"));
    }

    public List<Categoria> obtenerTodas() {
        return categorias;
    }

    public Categoria obtenerPorId(Long id) {
        return categorias.stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }

    public void guardar(Categoria categoria) {
        categoria.setId(idCounter++);
        categorias.add(categoria);
    }

    public void actualizar(Categoria categoria) {
        Categoria existente = obtenerPorId(categoria.getId());
        if (existente != null) {
            existente.setNombre(categoria.getNombre());
            existente.setDescripcion(categoria.getDescripcion());
        }
    }

    public void eliminar(Long id) {
        categorias.removeIf(c -> c.getId().equals(id));
    }
}