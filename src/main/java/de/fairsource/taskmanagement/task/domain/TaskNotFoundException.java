package de.fairsource.taskmanagement.task.domain;

public class TaskNotFoundException extends RuntimeException {
  public TaskNotFoundException(long id) {
    super("Task not found: " + id);
  }
}
