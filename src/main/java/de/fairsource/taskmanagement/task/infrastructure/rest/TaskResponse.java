package de.fairsource.taskmanagement.task.infrastructure.rest;

import de.fairsource.taskmanagement.task.domain.Task;
import de.fairsource.taskmanagement.task.domain.TaskPriority;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

record TaskResponse(
        Long id, String name, boolean done, Instant created, TaskPriority priority) {

  static TaskResponse of(Task task) {
    return new TaskResponse(
        task.getId(),
        task.getName(),
        task.isDone(),
        task.getCreated(),
        task.getPriority());
  }
}
