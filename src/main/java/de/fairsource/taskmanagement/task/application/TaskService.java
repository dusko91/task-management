package de.fairsource.taskmanagement.task.application;

import de.fairsource.taskmanagement.task.domain.Task;
import de.fairsource.taskmanagement.task.domain.TaskNotFoundException;
import de.fairsource.taskmanagement.task.domain.TaskPriority;
import de.fairsource.taskmanagement.task.domain.TaskRepository;
import java.util.Comparator;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class TaskService {

  private final TaskRepository repository;

  public Task create(String name, TaskPriority priority) {
    var task = repository.save(Task.create(name, priority));
    log.info("Created task id={} name={}", task.getId(), name);
    return task;
  }

  public Task rename(long id, String name) {
    var task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    task.rename(name);
    var saved = repository.save(task);
    log.info("Renamed task id={} to name={}", id, name);
    return saved;
  }

  public Task setDone(long id, boolean done) {
    var task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    if (done) task.complete();
    else task.reopen();
    var saved = repository.save(task);
    log.info("Set task id={} done={}", id, done);
    return saved;
  }

  public void delete(long id) {
    repository.deleteById(id);
    log.info("Deleted task id={}", id);
  }

  @Transactional(readOnly = true)
  public List<Task> all() {
    return repository.findAll().stream()
        .sorted(Comparator.comparing(Task::getCreated).reversed())
        .toList();
  }
}