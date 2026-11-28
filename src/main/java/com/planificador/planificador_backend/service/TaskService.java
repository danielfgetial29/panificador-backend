package com.planificador.planificador_backend.service;

import com.planificador.planificador_backend.dtos.request.TaskRequest;
import com.planificador.planificador_backend.dtos.response.TaskResponse;

import java.util.List;

public interface TaskService {

    List<TaskResponse> findAll();
    TaskResponse findById(Long id);
    TaskResponse create(TaskRequest request);
    TaskResponse update(Long id, TaskRequest request);
    void delete(Long id);
}
