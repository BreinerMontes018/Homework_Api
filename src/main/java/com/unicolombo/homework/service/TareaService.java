package com.unicolombo.homework.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.unicolombo.homework.entity.EstadoTarea;
import com.unicolombo.homework.entity.Tarea;
import com.unicolombo.homework.repository.TareaRepository;

@Service
public class TareaService {

    private final TareaRepository tareaRepository;

    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    // LISTAR
    public List<Tarea> listarTodas() {
        return tareaRepository.findAll();
    }

    // OBTENER POR ID
    public Tarea obtenerPorId(Long id) {
        return tareaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));
    }

    // CREAR
    public Tarea crear(Tarea tarea) {

        if (tarea.getTitulo() == null || tarea.getTitulo().trim().isEmpty()) {
            throw new RuntimeException("No se puede crear una tarea sin titulo");
        }

        if (tarea.getEstado() == null) {
            tarea.setEstado(EstadoTarea.PENDIENTE);
        }

        return tareaRepository.save(tarea);
    }

    // ACTUALIZAR
    public Tarea actualizar(Long id, Tarea datos) {

        Tarea tarea = obtenerPorId(id);

        // REGLA DE NEGOCIO
        if (tarea.getEstado() == EstadoTarea.PENDIENTE
                && datos.getEstado() == EstadoTarea.COMPLETADA) {

            throw new RuntimeException(
                    "La tarea debe pasar primero por EN_PROCESO");
        }

        tarea.setTitulo(datos.getTitulo());
        tarea.setDescripcion(datos.getDescripcion());
        tarea.setEstado(datos.getEstado());

        return tareaRepository.save(tarea);
    }

    // ELIMINAR
    public void eliminar(Long id) {

        Tarea tarea = obtenerPorId(id);

        tareaRepository.delete(tarea);
    }

    public List<Tarea> buscarPorEstado(EstadoTarea estado) {
    return tareaRepository.findByEstado(estado);
}
}