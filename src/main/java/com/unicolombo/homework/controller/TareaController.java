package com.unicolombo.homework.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unicolombo.homework.entity.EstadoTarea;
import com.unicolombo.homework.entity.Tarea;
import com.unicolombo.homework.service.TareaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tareas")
public class TareaController {

    private final TareaService tareaService;

    public TareaController(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    // GET TODAS
    @GetMapping
    public List<Tarea> listarTodas() {
        return tareaService.listarTodas();
    }

    // GET POR ID
    @GetMapping("/{id}")
    public Tarea obtenerPorId(@PathVariable Long id) {
        return tareaService.obtenerPorId(id);
    }

    // POST
    @PostMapping
    public Tarea crear(@Valid @RequestBody Tarea tarea) {
        return tareaService.crear(tarea);
    }

    // PUT
    @PutMapping("/{id}")
    public Tarea actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Tarea tarea) {

        return tareaService.actualizar(id, tarea);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {

        tareaService.eliminar(id);

        return "Tarea eliminada correctamente";
    }

    //GET POR ESTADO
    @GetMapping("/estado/{estado}")
public List<Tarea> buscarPorEstado(
        @PathVariable EstadoTarea estado) {

    return tareaService.buscarPorEstado(estado);
}
}