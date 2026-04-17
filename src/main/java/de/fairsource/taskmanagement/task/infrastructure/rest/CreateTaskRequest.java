package de.fairsource.taskmanagement.task.infrastructure.rest;

import de.fairsource.taskmanagement.task.domain.TaskPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

record CreateTaskRequest(@NotBlank @Size(max = 255) String name, @NotNull TaskPriority priority) {}
