package de.fairsource.taskmanagement.task.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import de.fairsource.taskmanagement.PostgresIT;
import de.fairsource.taskmanagement.task.domain.TaskNotFoundException;
import de.fairsource.taskmanagement.task.domain.TaskPriority;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

@Transactional
class TaskServiceIT extends PostgresIT {

  @Autowired TaskService taskService;

  @Test
  void create_persistsAndReturnsTaskWithId() {
    var task = taskService.create("Buy milk", TaskPriority.NORMAL);

    assertThat(task.getId()).isNotNull();
    assertThat(task.getName()).isEqualTo("Buy milk");
    assertThat(task.getPriority()).isEqualTo(TaskPriority.NORMAL);
    assertThat(task.isDone()).isFalse();
  }

  @Test
  void rename_persistsNewName() {
    var task = taskService.create("Old name", TaskPriority.LOW);

    var updated = taskService.rename(task.getId(), "New name");

    assertThat(updated.getName()).isEqualTo("New name");
  }

  @Test
  void rename_throwsWhenTaskNotFound() {
    assertThatExceptionOfType(TaskNotFoundException.class)
        .isThrownBy(() -> taskService.rename(999L, "New name"));
  }

  @Test
  void setDone_persistsDoneState() {
    var task = taskService.create("Buy milk", TaskPriority.NORMAL);

    var updated = taskService.setDone(task.getId(), true);

    assertThat(updated.isDone()).isTrue();
  }

  @Test
  void setDone_throwsWhenTaskNotFound() {
    assertThatExceptionOfType(TaskNotFoundException.class)
        .isThrownBy(() -> taskService.setDone(999L, true));
  }

  @Test
  void delete_removesTask() {
    var task = taskService.create("Buy milk", TaskPriority.NORMAL);

    taskService.delete(task.getId());

    assertThatExceptionOfType(TaskNotFoundException.class)
        .isThrownBy(() -> taskService.rename(task.getId(), "anything"));
  }

  @Test
  void all_returnsAllTasksNewestFirst() {
    var first = taskService.create("First", TaskPriority.LOW);
    var second = taskService.create("Second", TaskPriority.LOW);

    var all = taskService.all();

    assertThat(all).extracting("id").containsSubsequence(second.getId(), first.getId());
  }
}
