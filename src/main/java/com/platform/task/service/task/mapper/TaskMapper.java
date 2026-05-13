package com.platform.task.service.task.mapper;

import com.platform.task.service.task.Task;
import com.platform.task.service.task.dto.TaskDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TaskMapper {

    TaskDto toDto(Task task);

    Task toEntity(TaskDto taskDto);
}

