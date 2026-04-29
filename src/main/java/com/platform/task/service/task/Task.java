package com.platform.task.service.task;

import com.platform.task.service.enums.TaskStatus;
import com.platform.task.service.shared.infra.AbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity(name = "task")
@Getter
@Setter
@NoArgsConstructor
public class Task extends AbstractPersistenceEntity {
  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "status", nullable = false)
  @Enumerated(EnumType.STRING)
  private TaskStatus status;

  @Column(name = "description", nullable = false)
  private String description;

  @Column(name = "priority", nullable = false)
  private String priority;
}
