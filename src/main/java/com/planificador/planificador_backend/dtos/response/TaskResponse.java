package com.planificador.planificador_backend.dtos.response;

import com.planificador.planificador_backend.model.Task;
import com.planificador.planificador_backend.utils.enums.TaskPriority;
import com.planificador.planificador_backend.utils.enums.TaskStatus;

import java.time.LocalDate;

public record TaskResponse(
        Long id,
        String name,
        String description,
        String assignedTo,
        LocalDate dueDate,
        TaskStatus status,
        TaskPriority priority

) {
    public static TaskResponse from(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getName(),
                task.getDescription(),
                task.getAssignedTo(),
                task.getDueDate(),
                task.getStatus(),
                task.getPriority());
    }
}
