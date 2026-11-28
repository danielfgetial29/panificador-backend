package com.planificador.planificador_backend.repository;

import com.planificador.planificador_backend.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
