package com.example.demo.ingredients;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/ingredients")
public class IngredientController {

    private final Map<Long, Ingrediente> lista = new HashMap<>();
    private long siguienteId = 1;

    @PostMapping
    public Ingrediente crear(@RequestBody Ingrediente nuevo) {
        Ingrediente guardado = new Ingrediente(siguienteId++, nuevo.nombre(), nuevo.descripcion());
        lista.put(guardado.id(), guardado);
        return guardado;
    }

    @GetMapping
    public Collection<Ingrediente> listarTodos() {
        return lista.values();
    }

    @GetMapping("/{id}")
    public Ingrediente obtenerUno(@PathVariable Long id) {
        return lista.get(id);
    }

    @PutMapping("/{id}")
    public Ingrediente actualizar(@PathVariable Long id, @RequestBody Ingrediente datos) {
        Ingrediente actualizado = new Ingrediente(id, datos.nombre(), datos.descripcion());
        lista.put(id, actualizado);
        return actualizado;
    }

    @DeleteMapping("/{id}")
    public void borrar(@PathVariable Long id) {
        lista.remove(id);
    }

    public record Ingrediente(Long id, String nombre, String descripcion) {}
}