package com.platform.task.service.task;

import com.platform.task.service.task.dto.TaskDto;
import org.jspecify.annotations.NonNull;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


public interface TaskService {
  Mono<@NonNull TaskDto> createTask(TaskDto taskDto);
  Mono<@NonNull TaskDto> updateTask(TaskDto taskDto);
  Mono<@NonNull Void> deleteTask(TaskDto taskDto);
  Mono<@NonNull TaskDto> getTaskById(Long id);
  Flux<@NonNull TaskDto> getAllTasks();
}
