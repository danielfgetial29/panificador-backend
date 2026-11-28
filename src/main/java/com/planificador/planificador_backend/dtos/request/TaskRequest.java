package com.planificador.planificador_backend.dtos.request;

import com.planificador.planificador_backend.utils.enums.TaskPriority;
import com.planificador.planificador_backend.utils.enums.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Datos que el cliente envía para crear o actualizar una tarea.
 */
public record TaskRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 9, max = 80, message = "El nombre debe tener entre 9 y 80 caracteres")
        String name,

        @NotBlank(message = "La descripción es obligatoria")
        @Size(min = 16, max = 300, message = "La descripción debe tener entre 16 y 300 caracteres")
        String description,

        @NotBlank(message = "El responsable es obligatorio")
        @Size(min = 9, max = 80, message = "El responsable debe tener entre 9 y 80 caracteres")
        String assignedTo,

        @NotNull(message = "La fecha de entrega es obligatoria")
        LocalDate dueDate,

        @NotNull(message = "El estado es obligatorio")
        TaskStatus status,

        // Opcional: si no se envía, la tarea queda con prioridad MEDIUM.
        TaskPriority priority) {

    // Quita espacios al inicio y al final antes de validar
    public TaskRequest {
        name = trim(name);
        description = trim(description);
        assignedTo = trim(assignedTo);
    }

    private static String trim(String value) {
        return value == null ? null : value.trim();
    }
}

