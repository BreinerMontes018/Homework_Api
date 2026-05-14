package com.unicolombo.homework.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.unicolombo.homework.entity.EstadoTarea;
import com.unicolombo.homework.entity.Tarea;

public interface TareaRepository extends JpaRepository<Tarea, Long> {
    List<Tarea> findByEstado(EstadoTarea estado);
}