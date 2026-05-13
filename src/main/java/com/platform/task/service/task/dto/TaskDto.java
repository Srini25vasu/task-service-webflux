package com.platform.task.service.task.dto;

import com.platform.task.service.enums.TaskStatus;
import com.platform.task.service.task.Task;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record TaskDto(
    Long id,
    @NotBlank(message = "Name is required")
    String name,
    String description,
    @NotBlank(message = "Priority is required")
    String priority,
    @NotNull(message = "Status is required")
    TaskStatus status
) {
    public Task toEntity() {
        Task task = new Task();
        task.setName(this.name);
        task.setDescription(this.description);
        task.setPriority(this.priority);
        task.setStatus(this.status);
        return task;
    }

    public static TaskDto fromEntity(Task task) {
        return TaskDto.builder()
            .id(task.getId())
            .name(task.getName())
            .description(task.getDescription())
            .priority(task.getPriority())
            .status(task.getStatus())
            .build();
    }
}
