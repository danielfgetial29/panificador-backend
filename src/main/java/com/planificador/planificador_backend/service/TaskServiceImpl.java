package com.planificador.planificador_backend.service;

import com.planificador.planificador_backend.dtos.request.TaskRequest;
import com.planificador.planificador_backend.dtos.response.TaskResponse;
import com.planificador.planificador_backend.exception.TaskNotFoundException;
import com.planificador.planificador_backend.model.Task;
import com.planificador.planificador_backend.repository.TaskRepository;
import com.planificador.planificador_backend.utils.enums.TaskPriority;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponse> findAll() {
        return taskRepository.findAll(Sort.by("id")).stream()
                .map(TaskResponse::from)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TaskResponse findById(Long id) {
        return TaskResponse.from(getTaskOrThrow(id));
    }

    @Override
    public TaskResponse create(TaskRequest request) {
        Task task = new Task();
        copyData(request, task);
        return TaskResponse.from(taskRepository.save(task));
    }

    @Override
    public TaskResponse update(Long id, TaskRequest request) {
        Task task = getTaskOrThrow(id);
        copyData(request, task);
        return TaskResponse.from(taskRepository.save(task));
    }

    @Override
    public void delete(Long id) {
        Task task = getTaskOrThrow(id);
        taskRepository.delete(task);
    }

    // Metodos privados
    private Task getTaskOrThrow(Long id) {
        return taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }

    // Copia los datos del request a la entidad
    private void copyData(TaskRequest request, Task task) {
        task.setName(request.name());
        task.setDescription(request.description());
        task.setAssignedTo(request.assignedTo());
        task.setDueDate(request.dueDate());
        task.setStatus(request.status());
        task.setPriority(request.priority() != null ? request.priority() : TaskPriority.MEDIA);
    }

}
