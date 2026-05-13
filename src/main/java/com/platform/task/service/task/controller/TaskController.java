package com.platform.task.service.task.controller;

import com.platform.task.service.task.TaskService;
import com.platform.task.service.task.dto.TaskDto;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/tasks")
@AllArgsConstructor
public class TaskController {
  private final TaskService taskService;

  @GetMapping
  public Flux<TaskDto> getAllTasks() {
    return taskService.getAllTasks();
  }

  @PostMapping
  public Mono<TaskDto> saveTask(@Valid @RequestBody TaskDto taskDto) {
    return taskService.createTask(taskDto);
  }
}
