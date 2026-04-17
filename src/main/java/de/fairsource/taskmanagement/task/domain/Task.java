package de.fairsource.taskmanagement.task.domain;

import java.time.Instant;
import java.util.Objects;
import lombok.Getter;

@Getter
public class Task {

  private final Long id;
  private String name;
  private boolean done;
  private final Instant created;
  private TaskPriority priority;

  private Task(Long id, String name, boolean done, Instant created, TaskPriority priority) {
    this.id = id;
    this.name = name;
    this.done = done;
    this.created = created;
    this.priority = priority;
  }

  public static Task create(String name, TaskPriority priority) {
    return new Task(
        null,
        Objects.requireNonNull(name, "name must not be null"),
        false,
        Instant.now(),
        Objects.requireNonNull(priority, "priority must not be null"));
  }

  public static Task reconstitute(
      Long id, String name, boolean done, Instant created, TaskPriority priority) {
    return new Task(id, name, done, created, priority);
  }

  public void complete() {
    this.done = true;
  }

  public void reopen() {
    this.done = false;
  }

  public void rename(String name) {
    this.name = Objects.requireNonNull(name, "name must not be null");
  }

  public void changePriority(TaskPriority priority) {
    this.priority = Objects.requireNonNull(priority, "priority must not be null");
  }
}
