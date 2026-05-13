package com.platform.task.service.task;

import com.platform.task.service.enums.TaskStatus;
import com.platform.task.service.shared.infra.AbstractPersistenceEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("task")
@Getter
@Setter
@NoArgsConstructor
public class Task extends AbstractPersistenceEntity {
  @Column("name")
  private String name;

  @Column("status")
  private TaskStatus status;

  @Column("description")
  private String description;

  @Column("priority")
  private String priority;
}
