package com.example.controller;

import com.example.model.Producto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/productos")
public class ProductosController {

    @GetMapping
    public String listarProductos(Model model) {
        // Crear lista de productos
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto(1, "Lapiz", 2500.0, "Oficina"));
        productos.add(new Producto(2, "Borrador ", 1200.0, "Oficina"));
        productos.add(new Producto(3, "Pizarra", 750000.0, "Oficina"));
        productos.add(new Producto(4, "Archivador", 450000.0, "Oficina"));
        productos.add(new Producto(5, "Computador", 8000000.0, "Tecnología"));
        
        model.addAttribute("productos", productos);
        return "productos";
    }
}