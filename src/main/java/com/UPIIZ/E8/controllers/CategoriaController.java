package com.UPIIZ.E8.controllers;

import com.UPIIZ.E8.models.Categoria;
import com.UPIIZ.E8.services.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public String listado(Model model) {
        model.addAttribute("categorias", categoriaService.obtenerTodas());
        return "Listado_Categoria";
    }

    @GetMapping("/agregar")
    public String mostrarFormularioAgregar(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "Agregar_Categoria";
    }

    @PostMapping("/guardar")
    public String guardarCategoria(@ModelAttribute Categoria categoria) {
        categoriaService.guardar(categoria);
        return "redirect:/categorias";
    }

    @GetMapping("/actualizar/{id}")
    public String mostrarFormularioActualizar(@PathVariable Long id, Model model) {
        model.addAttribute("categoria", categoriaService.obtenerPorId(id));
        return "Actualizar_Categoria";
    }

    @PostMapping("/actualizar")
    public String actualizarCategoria(@ModelAttribute Categoria categoria) {
        categoriaService.actualizar(categoria);
        return "redirect:/categorias";
    }

    @GetMapping("/eliminar/{id}")
    public String mostrarFormularioEliminar(@PathVariable Long id, Model model) {
        model.addAttribute("categoria", categoriaService.obtenerPorId(id));
        return "Eliminar_Categoria";
    }

    @PostMapping("/eliminar")
    public String eliminarCategoria(@RequestParam Long id) {
        categoriaService.eliminar(id);
        return "redirect:/categorias";
    }
}