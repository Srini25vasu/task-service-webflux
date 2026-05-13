package com.platform.task.service.task.impl;

import com.platform.task.service.task.TaskRepository;
import com.platform.task.service.task.TaskService;
import com.platform.task.service.task.dto.TaskDto;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@Slf4j
@AllArgsConstructor
public class TaskServiceImpl implements TaskService {

  private final TaskRepository taskRepository;

  @Override
  public Mono<TaskDto> createTask(TaskDto taskDto) {
    return taskRepository.save(taskDto.toEntity()).map(TaskDto::fromEntity);
  }

  @Override
  public Mono<TaskDto> updateTask(TaskDto taskDto) {
    return null;
  }

  @Override
  public Mono<Void> deleteTask(TaskDto taskDto) {
    return null;
  }

  @Override
  public Mono<TaskDto> getTaskById(Long id) {
    return null;
  }

  @Override
  public Flux<TaskDto> getAllTasks() {
    return taskRepository.findAll().map(TaskDto::fromEntity);
  }
}
