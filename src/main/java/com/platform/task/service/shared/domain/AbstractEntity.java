package com.platform.task.service.shared.domain;

import lombok.Getter;

import java.util.Objects;

@Getter
public class AbstractEntity<T> {
  protected T id;

  protected AbstractEntity(T id) {
    this.id = id;
  }

  @Override
  public boolean equals(Object o) {
    if(this == o) return true;
    if(o == null || getClass() != o.getClass()) return false;
    AbstractEntity<?> that = (AbstractEntity<?>) o;
    return id != null && Objects.equals(id, that.id);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id);
  }

}
