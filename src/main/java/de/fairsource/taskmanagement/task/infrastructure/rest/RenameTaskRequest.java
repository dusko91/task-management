package de.fairsource.taskmanagement.task.infrastructure.rest;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

record RenameTaskRequest(@NotBlank @Size(max = 255) String name) {}
