package de.fairsource.taskmanagement.task.infrastructure.rest;

import de.fairsource.taskmanagement.task.application.TaskService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tasks")
@RequiredArgsConstructor
@Validated
public class TasksController {

  private final TaskService taskService;

  @GetMapping
  public List<TaskResponse> getAll() {
    return taskService.all().stream().map(TaskResponse::of).toList();
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public TaskResponse create(@RequestBody @Valid CreateTaskRequest request) {
    return TaskResponse.of(taskService.create(request.name(), request.priority()));
  }

  @PatchMapping("/{id}/done")
  public TaskResponse setDone(@PathVariable long id, @RequestBody SetDoneRequest request) {
    return TaskResponse.of(taskService.setDone(id, request.done()));
  }

  @PatchMapping("/{id}/rename")
  public TaskResponse rename(
      @PathVariable long id, @RequestBody @Valid RenameTaskRequest request) {
    return TaskResponse.of(taskService.rename(id, request.name()));
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable long id) {
    taskService.delete(id);
  }
}
